package org.kirya343.playlist.datasource;

import org.kirya343.playlist.datasource.model.Playlist;
import org.springframework.data.jpa.domain.Specification;

public class PlaylistSpecification {

    public static Specification<Playlist> search(String query) {
        return (root, criteriaQuery, cb) -> {
            if (query == null || query.isBlank()) {
                return cb.conjunction();
            }

            String pattern = "%" + query.toLowerCase() + "%";

            return cb.or(
                cb.like(cb.lower(root.get("title")), pattern)
            );
        };
    }
}
