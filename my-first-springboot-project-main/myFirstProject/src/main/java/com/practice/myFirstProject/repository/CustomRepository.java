package com.practice.myFirstProject.repository;

import com.practice.myFirstProject.entities.UserEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // Using TypedQuery (runtime JPQL)
    public List<UserEntity> findUsersOlderThan(int age) {
        TypedQuery<UserEntity> query = entityManager.createQuery("SELECT u FROM UserEntity u WHERE u.age > :age", UserEntity.class);
        query.setParameter("age", age);
        return query.getResultList();
    }

    // Using NamedQuery (predefined in entity)
    public UserEntity findByEmail(String email) {
        TypedQuery<UserEntity> query = entityManager.createNamedQuery("UserEntity.findByEmail", UserEntity.class);
        query.setParameter("email", email);
        return query.getSingleResult();
    }

    // Dynamic Criteria API query
    public List<UserEntity> findUsersByCriteria(String name, Integer age) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<UserEntity> cq = cb.createQuery(UserEntity.class);
        Root<UserEntity> user = cq.from(UserEntity.class);
        List<Predicate> predicates = new ArrayList<>();

        if (name != null && !name.isEmpty()) {
            predicates.add(cb.equal(user.get("name"), name));
        }

        if (age != null) {
            predicates.add(cb.equal(user.get("age"), age));
        }

        if (!predicates.isEmpty()) {
            cq.where(cb.and(predicates.toArray(new Predicate[0])));
        }

        TypedQuery<UserEntity> query = entityManager.createQuery(cq);
        return query.getResultList();
    }
}
