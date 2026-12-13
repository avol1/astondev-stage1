package builder;

import java.util.List;

public class Mail {

    private String subject;
    private String body;
    private String sender;
    private final List<String> recipients;

    private Mail(MailBuilder builder) {
        this.subject = builder.subject;
        this.body = builder.body;
        this.sender= builder.sender;
        this.recipients= builder.recipients;
    }

    public static class MailBuilder {
        private String subject;
        private String body;
        private final String sender;
        private final List<String> recipients;

        public MailBuilder(String sender, List<String> recipients) {
            this.sender = sender;
            this.recipients = List.copyOf(recipients);
        }

        public MailBuilder setSubject(String subject) {
            this.subject = subject;
            return this;
        }

        public MailBuilder setBody(String body) {
            this.body = body;
            return this;
        }

        public Mail build() {
            return new Mail(this);
        }

    }
}
