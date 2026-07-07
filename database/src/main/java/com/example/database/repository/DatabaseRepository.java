package com.example.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.database.entity.DatabaseEntity;

@Repository
public interface DatabaseRepository extends  JpaRepository<DatabaseEntity,Integer>{

}
