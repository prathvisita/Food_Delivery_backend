package com.pksita.foodDelivery.Repository;

import com.pksita.foodDelivery.Model.Restaurents;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.beans.JavaBean;

@Repository
public interface RestaurentsRepository extends JpaRepository<Restaurents, Long> {
   // boolean existsByRestaurentsId(Long id);
    boolean existsByName(String name);
     // Restaurents findByNameAndNumber(String name,String number);
      boolean existsByNameAndAddress_AddressNumber(String name,String addressNumber);
}

