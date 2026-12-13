package xxx.coolmovies.backend.entity;

import jakarta.persistence.AttributeConverter;

/** Values match the ids in the KomentaroBusena lookup table (schema.sql). */
public enum CommentStatus {
    LAUKIA(1),
    PATVIRTINTAS(2),
    PASLEPTAS(3);

    private final long id;

    CommentStatus(long id) {
        this.id = id;
    }

    @jakarta.persistence.Converter
    public static class Converter implements AttributeConverter<CommentStatus, Long> {

        @Override
        public Long convertToDatabaseColumn(CommentStatus status) {
            return status == null ? null : status.id;
        }

        @Override
        public CommentStatus convertToEntityAttribute(Long id) {
            if (id == null) {
                return null;
            }
            for (CommentStatus status : values()) {
                if (status.id == id) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown status id: " + id);
        }
    }
}
