package com.dispatch.repository;

import com.dispatch.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, String> {
    
    /**
     * Find all vehicles with remaining capacity greater than the specified weight
     */
    @Query("SELECT v FROM Vehicle v WHERE (v.capacity - v.currentLoad) >= :weight ORDER BY v.currentLoad ASC")
    List<Vehicle> findVehiclesWithAvailableCapacity(@Param("weight") Integer weight);
    
    /**
     * Find vehicles ordered by current load (ascending)
     */
    List<Vehicle> findAllByOrderByCurrentLoadAsc();
    
    /**
     * Reset all vehicle loads and distances
     */
    @Modifying
    @Query("UPDATE Vehicle v SET v.currentLoad = 0, v.totalDistance = 0.0")
    void resetAllVehicles();
    
    /**
     * Update vehicle load and distance
     */
    @Modifying
    @Query("UPDATE Vehicle v SET v.currentLoad = :load, v.totalDistance = :distance WHERE v.vehicleId = :vehicleId")
    void updateVehicleLoadAndDistance(@Param("vehicleId") String vehicleId, 
                                    @Param("load") Integer load, 
                                    @Param("distance") Double distance);
}
