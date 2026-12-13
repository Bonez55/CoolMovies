package xxx.coolmovies.backend.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    //Boundary sasaja, skirianti mus nuo isorinio el. pasto serverio
    public void sendRoleChangeConfirmation(String email, String newRole, String comment) {
        System.out.println("=== [EMAIL BOUNDARY] ===");
        System.out.println("Siunčiamas laiškas į išorinį serverį...");
        System.out.println("Gavėjas: " + email);
        System.out.println("Naujas vaidmuo: " + newRole);

        //Pridėti komentarą prie el. laiško
        if (comment != null && !comment.isBlank()) {
            System.out.println("Administratoriaus komentaras: " + comment);
        }

        System.out.println("========================");
    }
}