public class Main {

    public static void main(String[] args) {
        MessageSender sender = new MessageSender();
        sender.sendMessage("Hello!");
    }
}

// Class untuk mengirim pesan
class MessageSender {

    public void sendMessage(String message) {
        // Simulasi kirim via WhatsApp
        System.out.println("[WhatsApp] Sending: " + message);
    }
}
