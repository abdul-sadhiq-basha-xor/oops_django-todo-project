package oops;

class EmailSender {
    public void send(String message) {
        System.out.println("Email Sent: " + message);
    }
}


class SMSSender {
    public void send(String message) {
        System.out.println("SMS Sent: " + message);
    }
}


class PushSender {
    public void send(String message) {
        System.out.println("Push Notification Sent: " + message);
    }
}


public class Polymorphism {
    public static void main(String[] args) {

        EmailSender email = new EmailSender();
        SMSSender sms = new SMSSender();
        PushSender push = new PushSender();

        email.send("Welcome to our service!");
        sms.send("Your OTP is 1234.");
        push.send("You have a new alert.");
    }
}
