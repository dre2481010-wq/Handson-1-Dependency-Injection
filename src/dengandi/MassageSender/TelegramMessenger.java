package dengandi.MassageSender;

class TelegramMessenger implements Messenger {
    public void send(String message) {
        System.out.println("[Telegram] Sending: " + message);
    }
}

