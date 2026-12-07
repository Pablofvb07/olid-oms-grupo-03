public class EmailNotification implements EmailSender {
    @Override
    public void sendEmail(String message) { System.out.println("EMAIL: " + message); }
}