package dengandi.MassageSender;

class MessageSender {
    private Messenger messenger; // Tidak create sendiri!

    public MessageSender(Messenger messenger) {
        this.messenger = messenger;
    }
    public void sendMessage(String message){
            messenger.send(message);
    }
}