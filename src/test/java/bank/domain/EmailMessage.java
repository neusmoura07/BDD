package test.java.bank.domain;

public class EmailMessage {

    private String subject;
    private String body;

    // Construtor
    public EmailMessage(String subject, String body) {
        this.subject = subject;
        this.body = body;
    }

    // Getters que o AccountSteps precisa
    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }
}