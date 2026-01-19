package dengandi.Notifier;

class SmsNotifier implements Notifier {
    public void notify(String name) {
        System.out.println("Sending SMS to " + name);
    }
}