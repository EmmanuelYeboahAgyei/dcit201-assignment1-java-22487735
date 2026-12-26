// Name: EMMANUEL YEBOAH AGYEI / Student ID: 22487735 / Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }
        int at = getRecipient().indexOf('@');
        int dot = getRecipient().indexOf('.', at + 1);
        return at > 0 && dot > at + 1 && dot < getRecipient().length() - 1;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled Email to " + getRecipient() + " at " + dateTime;
    }
}
