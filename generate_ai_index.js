#!/usr/bin/env node
/**
 * Generates AI- and crawler-friendly static entry points from subjects.js:
 *   - llms.txt (root) & <subject>/llms.txt
 *   - <subject>/index.html (static HTML directory with real <a href> links)
 *   - <noscript> static directory block inside index.html
 *   - sitemap.xml & robots.txt
 *
 * Usage:
 *   node generate_ai_index.js
 *   node generate_ai_index.js --base-url https://username.github.io/repo/
 */

const fs = require("fs");
const path = require("path");

const ROOT = __dirname;
const args = process.argv.slice(2);
let baseUrl = "";

for (let i = 0; i < args.length; i++) {
  if (args[i] === "--base-url" && args[i + 1]) {
    baseUrl = args[i + 1].trim();
    if (!baseUrl.endsWith("/")) baseUrl += "/";
    i++;
  }
}

// Load subjects.js in a minimal browser-like global
global.window = {};
require(path.join(ROOT, "subjects.js"));
const SUBJECTS = global.window.LEARNING_HUB_SUBJECTS || [];

if (!SUBJECTS.length) {
  console.error("No subjects found in subjects.js");
  process.exit(1);
}

function escapeHtml(str) {
  return String(str || "")
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}

function urlFor(relPath) {
  const clean = relPath.replace(/^\/+/, "");
  return baseUrl ? `${baseUrl}${clean}` : clean;
}

// 1. Generate root llms.txt
const rootLlmsLines = [
  "# DevNotes Hub — Multi-Language Textbook & Reference",
  "",
  "> Static directory of all subjects and chapters for AI agents (Claude, ChatGPT, Gemini) and crawlers.",
  "",
  "## Subjects",
  "",
];

const allUrls = [urlFor("index.html")];

for (const sub of SUBJECTS) {
  const subDir = sub.id;
  const subIndexRel = `${subDir}/index.html`;
  const subLlmsRel = `${subDir}/llms.txt`;
  allUrls.push(urlFor(subIndexRel));

  rootLlmsLines.push(`### ${sub.name} (${sub.badge || sub.shortName})`);
  if (sub.tagline) rootLlmsLines.push(`${sub.tagline}`);
  rootLlmsLines.push(`- Subject Index (HTML): [${sub.shortName} Index](${urlFor(subIndexRel)})`);
  rootLlmsLines.push(`- Subject Index (Markdown): [${sub.shortName} llms.txt](${urlFor(subLlmsRel)})`);
  if (sub.megabookUrl) {
    rootLlmsLines.push(`- All-In-One Megabook: [${sub.shortName} Megabook](${urlFor(sub.megabookUrl)})`);
    allUrls.push(urlFor(sub.megabookUrl));
  }
  rootLlmsLines.push("");

  // Per-subject llms.txt
  const subLlmsLines = [
    `# ${sub.name} (${sub.badge || sub.shortName})`,
    "",
    sub.tagline ? `> ${sub.tagline}` : "",
    "",
    `Hub Home: ${baseUrl ? `${baseUrl}index.html` : "../index.html"}`,
    sub.megabookUrl ? `All-In-One Megabook: ${urlFor(sub.megabookUrl)}` : "",
    "",
  ].filter((line, idx, arr) => !(line === "" && arr[idx - 1] === ""));

  // Per-subject static HTML index
  const subHtmlGroups = [];

  for (const group of sub.groups || []) {
    rootLlmsLines.push(`#### ${group.title}`);
    subLlmsLines.push(`## ${group.title}`);

    const chHtmlItems = [];
    for (const ch of group.chapters || []) {
      const chUrl = urlFor(ch.file);
      allUrls.push(chUrl);

      const desc = ch.subtitle ? `: ${ch.subtitle}` : "";
      rootLlmsLines.push(`- [${ch.title}](${chUrl})${desc}`);

      const relFromSub = ch.file.startsWith(`${subDir}/`)
        ? ch.file.slice(subDir.length + 1)
        : `../${ch.file}`;
      const subChUrl = baseUrl ? `${baseUrl}${ch.file}` : relFromSub;
      subLlmsLines.push(`- [${ch.title}](${subChUrl})${desc}`);

      chHtmlItems.push(
        `      <li><a href="${escapeHtml(relFromSub)}">${escapeHtml(ch.title)}</a>` +
          (ch.subtitle ? ` <span class="sub">— ${escapeHtml(ch.subtitle)}</span>` : "") +
          `</li>`
      );
    }

    rootLlmsLines.push("");
    subLlmsLines.push("");

    subHtmlGroups.push(
      `  <section>\n    <h2>${escapeHtml(group.title)}</h2>\n    <ul>\n${chHtmlItems.join("\n")}\n    </ul>\n  </section>`
    );
  }

  fs.mkdirSync(path.join(ROOT, subDir), { recursive: true });
  fs.writeFileSync(path.join(ROOT, subLlmsRel), subLlmsLines.join("\n") + "\n", "utf8");

  const subHtml = `<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>${escapeHtml(sub.name)} — DevNotes Hub Index</title>
  <style>
    body { font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif; max-width: 900px; margin: 40px auto; padding: 0 20px; line-height: 1.6; color: #0f172a; background: #f8fafc; }
    header { border-bottom: 2px solid #e2e8f0; padding-bottom: 16px; margin-bottom: 28px; }
    h1 { margin: 0 0 8px; font-size: 1.8rem; }
    .meta { color: #475569; margin: 0 0 12px; }
    .nav-links a { display: inline-block; margin-right: 12px; color: #2563eb; text-decoration: none; font-weight: 600; }
    .nav-links a:hover { text-decoration: underline; }
    section { background: #fff; border: 1px solid #e2e8f0; border-radius: 10px; padding: 18px 22px; margin-bottom: 18px; }
    h2 { margin: 0 0 12px; font-size: 1.15rem; color: #1e293b; }
    ul { margin: 0; padding-left: 20px; }
    li { margin: 8px 0; }
    li a { color: #1d4ed8; font-weight: 600; text-decoration: none; }
    li a:hover { text-decoration: underline; }
    .sub { color: #64748b; font-size: 0.92rem; }
  </style>
</head>
<body>
  <header>
    <h1>${escapeHtml(sub.icon || "")} ${escapeHtml(sub.name)}</h1>
    <p class="meta">${escapeHtml(sub.tagline || "")}</p>
    <div class="nav-links">
      <a href="../index.html?subject=${escapeHtml(sub.id)}">Open Interactive Hub</a>
      <a href="llms.txt">AI Index (llms.txt)</a>
      ${sub.megabookUrl ? `<a href="${escapeHtml(sub.megabookUrl.startsWith(subDir + "/") ? sub.megabookUrl.slice(subDir.length + 1) : "../" + sub.megabookUrl)}">All-In-One Megabook</a>` : ""}
    </div>
  </header>
${subHtmlGroups.join("\n")}
</body>
</html>
`;
  fs.writeFileSync(path.join(ROOT, subIndexRel), subHtml, "utf8");
}

fs.writeFileSync(path.join(ROOT, "llms.txt"), rootLlmsLines.join("\n") + "\n", "utf8");

// 2. Generate sitemap.xml & robots.txt
const uniqueUrls = [...new Set(allUrls)];
const sitemapXml = `<?xml version="1.0" encoding="UTF-8"?>
<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9">
${uniqueUrls.map((u) => `  <url><loc>${escapeHtml(u)}</loc></url>`).join("\n")}
</urlset>
`;
fs.writeFileSync(path.join(ROOT, "sitemap.xml"), sitemapXml, "utf8");

const robotsTxt = `User-agent: *
Allow: /
${baseUrl ? `Sitemap: ${baseUrl}sitemap.xml\n` : ""}`;
fs.writeFileSync(path.join(ROOT, "robots.txt"), robotsTxt, "utf8");

// 3. Inject/update <noscript> static directory inside index.html
const noscriptSections = SUBJECTS.map((sub) => {
  const groupsHtml = (sub.groups || [])
    .map((g) => {
      const items = (g.chapters || [])
        .map((ch) => `        <li><a href="${escapeHtml(ch.file)}">${escapeHtml(ch.title)}</a></li>`)
        .join("\n");
      return `      <h3>${escapeHtml(g.title)}</h3>\n      <ul>\n${items}\n      </ul>`;
    })
    .join("\n");
  return `    <section>\n      <h2>${escapeHtml(sub.name)} (<a href="${escapeHtml(sub.id)}/index.html">Subject Index</a> | <a href="${escapeHtml(sub.id)}/llms.txt">llms.txt</a>)</h2>\n${groupsHtml}\n    </section>`;
}).join("\n");

const noscriptBlock = `<!-- AI_INDEX_START -->
<noscript id="static-directory">
  <main style="max-width:900px;margin:2rem auto;padding:0 1rem;font-family:sans-serif;">
    <h1>DevNotes Hub — All Subjects &amp; Chapters</h1>
    <p><a href="llms.txt">llms.txt (AI-friendly index)</a> | <a href="sitemap.xml">sitemap.xml</a></p>
${noscriptSections}
  </main>
</noscript>
<!-- AI_INDEX_END -->`;

const indexPath = path.join(ROOT, "index.html");
let indexHtml = fs.readFileSync(indexPath, "utf8");
const markerRe = /<!-- AI_INDEX_START -->[\s\S]*?<!-- AI_INDEX_END -->/;

if (markerRe.test(indexHtml)) {
  indexHtml = indexHtml.replace(markerRe, noscriptBlock);
} else if (indexHtml.includes("</body>")) {
  indexHtml = indexHtml.replace("</body>", `${noscriptBlock}\n</body>`);
} else {
  console.error("Could not find </body> in index.html");
  process.exit(1);
}

fs.writeFileSync(indexPath, indexHtml, "utf8");

console.log(
  `Generated llms.txt, per-subject llms.txt & index.html (${SUBJECTS.length} subjects), sitemap.xml (${uniqueUrls.length} URLs), robots.txt, and updated index.html <noscript> directory.`
);
