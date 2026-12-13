package xxx.coolmovies.backend.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

/**
 * Klaidos grąžinamos kaip paprastas tekstas, skirtas naudotojui (taip, kaip jau daro registracija ir prisijungimas),
 * kad frontend'as galėtų jį parodyti, o ne gautų 500 ir HTML puslapį.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<String> handleStatus(ResponseStatusException e) {
        String reason = e.getReason() != null ? e.getReason() : "Užklausos įvykdyti nepavyko";
        return text(HttpStatus.valueOf(e.getStatusCode().value()), reason);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleUnreadable(HttpMessageNotReadableException e) {
        return text(HttpStatus.BAD_REQUEST, "Neteisingi užklausos duomenys");
    }

    // Pvz. /api/movies/abc vietoj skaičiaus
    @ExceptionHandler(org.springframework.beans.TypeMismatchException.class)
    public ResponseEntity<String> handleTypeMismatch(org.springframework.beans.TypeMismatchException e) {
        return text(HttpStatus.BAD_REQUEST, "Neteisinga užklausa");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleConflict(DataIntegrityViolationException e) {
        log.warn("Duomenų vientisumo klaida", e);
        return text(HttpStatus.CONFLICT, "Duomenys prieštarauja esamiems įrašams");
    }

    // Servisai meta RuntimeException su lietuviška žinute (pvz. „Filmas nerastas")
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntime(RuntimeException e) {
        if (e instanceof ErrorResponse spring) {
            return handleSpring(spring);
        }
        log.warn("Užklausos klaida: {}", e.getMessage());
        String message = e.getMessage() != null ? e.getMessage() : "Užklausos įvykdyti nepavyko";
        return text(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleOther(Exception e) {
        if (e instanceof ErrorResponse spring) {
            return handleSpring(spring);
        }
        log.error("Netikėta serverio klaida", e);
        return text(HttpStatus.INTERNAL_SERVER_ERROR, "Serverio klaida. Bandykite dar kartą.");
    }

    // Kitos Spring klaidos (404, netinkamas metodas, trūkstamas parametras ir pan.) išlaiko savo būsenos kodą
    private static ResponseEntity<String> handleSpring(ErrorResponse e) {
        HttpStatus status = HttpStatus.valueOf(e.getStatusCode().value());
        return text(status, status.is4xxClientError() ? "Neteisinga užklausa" : "Serverio klaida. Bandykite dar kartą.");
    }

    private static ResponseEntity<String> text(HttpStatus status, String message) {
        return ResponseEntity.status(status)
                .contentType(new MediaType(MediaType.TEXT_PLAIN, java.nio.charset.StandardCharsets.UTF_8))
                .body(message);
    }
}
