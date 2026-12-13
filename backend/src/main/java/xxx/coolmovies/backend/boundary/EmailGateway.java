package xxx.coolmovies.backend.boundary;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

/** «boundary» „El. pašto sąsaja" in the analysis diagrams: the only place that talks to the e-mail server. */
@Component
public class EmailGateway {

    private final JavaMailSender mailSender;
    private final String from;

    public EmailGateway(JavaMailSender mailSender, @Value("${app.mail.from}") String from) {
        this.mailSender = mailSender;
        this.from = from;
    }

    /** Throws MailException if the e-mail server does not accept the message. */
    public void sendRegistrationConfirmation(String email, String username) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(email);
        message.setSubject("CoolMovies.xxx registracija");
        message.setText("Sveiki, " + username + "!\n\n"
                + "Jūsų paskyra CoolMovies.xxx sistemoje sėkmingai sukurta.");
        mailSender.send(message);
    }

    /** Throws MailException if the e-mail server does not accept the message. */
    public void sendFriendRecommendation(String email, String senderName, String title, int year, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(email);
        message.setSubject("CoolMovies.xxx: rekomenduojamas filmas „" + title + "“");
        message.setText("Sveiki!\n\n"
                + senderName + " rekomenduoja jums filmą „" + title + "“ (" + year + ")."
                + (text.isEmpty() ? "" : "\n\nŽinutė:\n" + text));
        mailSender.send(message);
    }
}
