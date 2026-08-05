package com.college.bustracking.repository;

import com.college.bustracking.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Integer> {

    // JPQL query to get all active trips
    @Query("SELECT t FROM Trip t WHERE t.status = 'ACTIVE'")
    List<Trip> findAllActiveTrips();
}

