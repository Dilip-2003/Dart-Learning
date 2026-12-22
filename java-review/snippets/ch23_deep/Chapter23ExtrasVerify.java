// JDK 21 verification of Singleton Clone attack/defense + true GoF Factory Method
public class Chapter23ExtrasVerify {

    // 1. Singleton Cloning Attack (Before) vs Defense (After)
    static class BaseCloneable implements Cloneable {
        @Override protected Object clone() throws CloneNotSupportedException {
            return super.clone();
        }
    }
    static final class FragileCloneSingleton extends BaseCloneable {
        private static final FragileCloneSingleton INSTANCE = new FragileCloneSingleton();
        private FragileCloneSingleton() {}
        public static FragileCloneSingleton getInstance() { return INSTANCE; }
    }
    static final class SafeCloneSingleton extends BaseCloneable {
        private static final SafeCloneSingleton INSTANCE = new SafeCloneSingleton();
        private SafeCloneSingleton() {}
        public static SafeCloneSingleton getInstance() { return INSTANCE; }
        @Override protected Object clone() throws CloneNotSupportedException {
            throw new CloneNotSupportedException("Singleton cannot be cloned");
        }
    }

    // 2. True GoF Factory Method (delegates creation to creator subclasses — OCP friendly!)
    interface Notification { String send(String to, String msg); }
    static class EmailNotification implements Notification {
        @Override public String send(String to, String msg) { return "EMAIL->" + to + ": " + msg; }
    }
    static class SmsNotification implements Notification {
        @Override public String send(String to, String msg) { return "SMS->" + to + ": " + msg; }
    }
    abstract static class NotificationCreator {
        protected abstract Notification createNotification(); // Factory Method
        String notifyUser(String to, String msg) {
            return createNotification().send(to, msg);
        }
    }
    static class EmailCreator extends NotificationCreator {
        @Override protected Notification createNotification() { return new EmailNotification(); }
    }
    static class SmsCreator extends NotificationCreator {
        @Override protected Notification createNotification() { return new SmsNotification(); }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. Singleton Cloning Attack vs Defense ===");
        FragileCloneSingleton c1 = FragileCloneSingleton.getInstance();
        FragileCloneSingleton c2 = (FragileCloneSingleton) c1.clone();
        System.out.println("Fragile cloned same? " + (c1 == c2));
        try {
            SafeCloneSingleton.getInstance().clone();
        } catch (CloneNotSupportedException ex) {
            System.out.println("Safe clone blocked: " + ex.getMessage());
        }

        System.out.println("=== 2. True GoF Factory Method ===");
        NotificationCreator emailFlow = new EmailCreator();
        NotificationCreator smsFlow = new SmsCreator();
        System.out.println(emailFlow.notifyUser("a@b.com", "Welcome"));
        System.out.println(smsFlow.notifyUser("+91-99999", "OTP 7312"));
    }
}
