package xxx.coolmovies.backend.entity;

import jakarta.persistence.AttributeConverter;

/** Values match the ids in the PaskyrosBusena lookup table (schema.sql). */
public enum AccountStatus {
    AKTYVI(1),
    UZBLOKUOTA(2);

    private final long id;

    AccountStatus(long id) {
        this.id = id;
    }

    @jakarta.persistence.Converter
    public static class Converter implements AttributeConverter<AccountStatus, Long> {

        @Override
        public Long convertToDatabaseColumn(AccountStatus status) {
            return status == null ? null : status.id;
        }

        @Override
        public AccountStatus convertToEntityAttribute(Long id) {
            if (id == null) {
                return null;
            }
            for (AccountStatus status : values()) {
                if (status.id == id) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown status id: " + id);
        }
    }
}
