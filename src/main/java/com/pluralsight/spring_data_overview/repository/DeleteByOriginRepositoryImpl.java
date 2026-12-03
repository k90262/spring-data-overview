package com.pluralsight.spring_data_overview.repository;

import jakarta.persistence.EntityManager;

public class DeleteByOriginRepositoryImpl implements DeleteByOriginRepository {

  private EntityManager entityManager;

  public DeleteByOriginRepositoryImpl(EntityManager entityManager) {
    this.entityManager = entityManager;
  }

  @Override
  public void deleteByOrigin(String origin) {
    entityManager
        .createNativeQuery("DELETE FROM flight WHERE origin = ?")
        .setParameter(1, origin)
        .executeUpdate();
  }
}
