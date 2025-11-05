public class App {
    public static void main(String[] args) throws Exception {
        BussinessNewPublisher publisher = new BussinessNewPublisher();

        SMSSubscriber smsVirginSubscriber = new SMSSubscriber();
        SMSSubscriber smsTelcerSubscriber = new SMSSubscriber();
        SMSSubscriber smsMovistarSubscriber = new SMSSubscriber();

        EmailSubscriber emailGmailSubscriber = new EmailSubscriber();
        EmailSubscriber emailOutLookSubscriber = new EmailSubscriber();
        EmailSubscriber emailYahooSubscriber = new EmailSubscriber();

        publisher.adjuntar(smsMovistarSubscriber);
        publisher.adjuntar(smsVirginSubscriber);
        publisher.adjuntar(smsTelcerSubscriber);

        publisher.adjuntar(emailGmailSubscriber);
        publisher.adjuntar(emailOutLookSubscriber);
        publisher.adjuntar(emailYahooSubscriber);

        publisher.agregarNoticia("El tio Richie debe pagar impuestos");
    }
}
