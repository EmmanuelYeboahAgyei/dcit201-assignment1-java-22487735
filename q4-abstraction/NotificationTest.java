// Name: EMMANUEL YEBOAH AGYEI / Student ID: 22487735 / Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "This is a long SMS notification that contains more than 160 characters. "
                + "It is used to test that the SMS cost is calculated for every 160 characters or part of 160 "
                + "and that the message preview is limited in the send result.";

        service.add(new SmsNotification("0241234567", longMessage));
        service.add(new EmailNotification("student@ug.edu.gh", "Exam schedule attached."));
        service.add(new PushNotification("tok_device12345", "New grade available."));
        service.add(new SmsNotification("12345", "Invalid phone number."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        System.out.println("Scheduling:");
        service.scheduleAll("2026-01-10 09:00");
    }
}
