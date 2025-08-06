package com.fiap.user_service;

import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {

    private UserSpecification() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static Specification<User> create(final String name, final String emaail) {
        return (root, query, criteriaBuilder) -> {
            var predicates = criteriaBuilder.conjunction();

            if (name != null && !name.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                    criteriaBuilder.like(root.get("name"), "%" + name + "%"));
            }

            if (emaail != null && !emaail.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                    criteriaBuilder.like(root.get("email"), "%" + emaail + "%"));
            }

            return predicates;
        };
    }
}
