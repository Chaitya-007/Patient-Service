package com.code.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.code.entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>{

//	@Query("SELECT o FROM Order o JOIN FETCH o.products WHERE o.orderNumber = :orderNumber")
//	Order findByOrderNumberWithProducts(@Param("orderNumber") String orderNumber);
//	
//	@Query("SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.products")
//    List<Order> findAllWithProducts();
	
	@Query("SELECT p FROM Patient p WHERE p.fullName = :name AND FUNCTION('YEAR', p.dob) = :year")
	List<Patient> findByNameAndDobYear(@Param("name") String name, @Param("year") int year);
	
	// for finding patients currently having give age
	List<Patient> findByFullNameAndDobBetween(String fullName, LocalDate dobFrom, LocalDate dobTo);
	
	
//	for finding patients of exact age
//	List<Patient> findByFullNameAndDob(String fullName, LocalDate dob);

}
