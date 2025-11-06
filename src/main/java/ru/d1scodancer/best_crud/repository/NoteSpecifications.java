package ru.d1scodancer.best_crud.repository;

import org.springframework.data.jpa.domain.Specification;
import ru.d1scodancer.best_crud.entity.Note;
import ru.d1scodancer.best_crud.entity.dto.NoteFilterDto;

public class NoteSpecifications {

    public static Specification<Note> withFilter(NoteFilterDto f) {
        Specification<Note> spec = (r, q, cb) -> cb.conjunction();

        if (f.getTitle() != null && !f.getTitle().isBlank()) {
            String p = "%" + f.getTitle().trim().toLowerCase() + "%";
            spec = spec.and((r, q, cb) -> cb.like(cb.lower(r.get("title")), p));
        }

        if (f.getContent() != null && !f.getContent().isBlank()) {
            String p = "%" + f.getContent().trim().toLowerCase() + "%";
            spec = spec.and((r, q, cb) -> cb.like(cb.lower(r.get("content")), p));
        }

        if (f.getStatus() != null)
            spec = spec.and((r, q, cb) -> cb.equal(r.get("status"), f.getStatus()));

        if (f.getMinPriority() != null)
            spec = spec.and((r, q, cb) -> cb.greaterThanOrEqualTo(r.get("priority"), f.getMinPriority()));

        if (f.getMaxPriority() != null)
            spec = spec.and((r, q, cb) -> cb.lessThanOrEqualTo(r.get("priority"), f.getMaxPriority()));

        if (f.getCreatedFrom() != null)
            spec = spec.and((r, q, cb) -> cb.greaterThanOrEqualTo(r.get("createdAt"), f.getCreatedFrom()));

        if (f.getCreatedTo() != null)
            spec = spec.and((r, q, cb) -> cb.lessThanOrEqualTo(r.get("createdAt"), f.getCreatedTo()));

        return spec;
    }
}
