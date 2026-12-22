import java.util.*;

public class Chapter14ResearchVerify {

    // 1. Mutable Date leak vs Defensive Copy (Baeldung classic!)
    static class LeakyEvent {
        private final Date eventDate;
        LeakyEvent(Date eventDate) { this.eventDate = eventDate; }
        Date getEventDate() { return eventDate; } // LEAK!
    }
    static class SafeEvent {
        private final Date eventDate;
        SafeEvent(Date eventDate) {
            this.eventDate = new Date(Objects.requireNonNull(eventDate).getTime()); // Copy #1 (on write)
        }
        Date getEventDate() {
            return new Date(eventDate.getTime()); // Copy #2 (on read)
        }
    }

    // 2. Collections.unmodifiableList (VIEW - leaks!) vs List.copyOf (COPY - safe!)
    record ViewTeam(String name, List<String> members) {
        ViewTeam {
            members = Collections.unmodifiableList(members); // VIEW ONLY!
        }
    }
    record CopyTeam(String name, List<String> members) {
        CopyTeam {
            members = List.copyOf(members); // EAGER SNAPSHOT COPY!
        }
    }

    public static void main(String[] args) {
        Date d1 = new Date(1_700_000_000_000L);
        LeakyEvent le = new LeakyEvent(d1);
        le.getEventDate().setTime(0L);
        System.out.println("LeakyEvent time after caller edit: " + le.getEventDate().getTime());

        Date d2 = new Date(1_700_000_000_000L);
        SafeEvent se = new SafeEvent(d2);
        d2.setTime(0L);
        se.getEventDate().setTime(999L);
        System.out.println("SafeEvent  time after BOTH edits:  " + se.getEventDate().getTime());

        List<String> roster1 = new ArrayList<>(List.of("Alice"));
        ViewTeam vt = new ViewTeam("Eng", roster1);
        roster1.add("Bob"); // mutates backing list -> leaks into ViewTeam!
        System.out.println("ViewTeam (unmodifiableList leak): " + vt.members());

        List<String> roster2 = new ArrayList<>(List.of("Alice"));
        CopyTeam ct = new CopyTeam("Eng", roster2);
        roster2.add("Bob"); // backing list changes -> CopyTeam stays untouched!
        System.out.println("CopyTeam (List.copyOf safe):      " + ct.members());

        try {
            ct.members().add("Eve");
        } catch (UnsupportedOperationException e) {
            System.out.println("CopyTeam blocked direct add(): UnsupportedOperationException");
        }
    }
}
