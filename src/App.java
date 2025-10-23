public class App {
    public static void main(String[] args) throws Exception {
        //Creo un editor
    BusinessNewPublisher publicador = new BusinessNewPublisher();

    EMAILSuscriber emailGmailSubscriber = new EMAILSuscriber();
    EMAILSuscriber emailOutlookSubscriber = new EMAILSuscriber();
    EMAILSuscriber emailYahooSubscriber = new EMAILSuscriber();


    SMSSuscriber smsMovistarSubscriber = new SMSSuscriber();
    SMSSuscriber smsTelcelSubscriber = new SMSSuscriber();
    SMSSuscriber smsATTSuscriber = new SMSSuscriber();

    publicador.adjuntar(smsATTSuscriber);
    publicador.adjuntar(emailGmailSubscriber);
    publicador.adjuntar(emailOutlookSubscriber);
    publicador.adjuntar(emailYahooSubscriber);
    publicador.adjuntar(smsMovistarSubscriber);
    publicador.adjuntar(smsTelcelSubscriber);
    publicador.adjuntar(smsATTSuscriber);

    publicador.agregarNoticia("Gano el america");
    publicador.notificar();

    }
}
