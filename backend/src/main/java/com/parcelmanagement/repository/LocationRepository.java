package com.parcelmanagement.repository;

import com.parcelmanagement.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    
    List<Location> findByCity(String city);
    
    List<Location> findByState(String state);
    
    List<Location> findByCountry(String country);
    
    @Query("SELECT l FROM Location l WHERE l.city LIKE %?1% OR l.state LIKE %?1% OR l.address LIKE %?1%")
    List<Location> findBySearchTerm(String searchTerm);
}