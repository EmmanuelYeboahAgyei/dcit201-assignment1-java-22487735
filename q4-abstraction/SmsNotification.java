// Name: EMMANUEL YEBOAH AGYEI / Student ID: 22487735 / Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        if (!isValidRecipient()) {
            return 0;
        }
        int length = getMessage() == null ? 0 : getMessage().length();
        int parts = (length + 159) / 160;
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " at " + dateTime;
    }
}
