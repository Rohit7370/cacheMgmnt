package com.animalFeatures.repository;

import com.animalFeatures.entity.AnimalFeatures;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeatureRepository extends JpaRepository<AnimalFeatures,String> {

}
