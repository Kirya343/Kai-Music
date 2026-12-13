package org.kirya343.playlist.internal.datasource;

import java.util.ArrayList;
import java.util.List;

import org.kirya343.playlist.api.enums.PlaylistType;
import org.kirya343.playlist.internal.datasource.model.PlaylistModel;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

public class PlaylistSpecification {

    public static Specification<PlaylistModel> search(String query) {
        return (root, criteriaQuery, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.isTrue(root.get("isPublic")));
            predicates.add(cb.equal(root.get("type"), PlaylistType.STANDARD));

            if (query != null && !query.isBlank()) {
                String pattern = "%" + query.toLowerCase() + "%";

                predicates.add(
                    cb.like(cb.lower(root.get("title")), pattern)
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}