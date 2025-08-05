package com.animalFeatures.service;

import com.animalFeatures.entity.AnimalFeatures;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.animalFeatures.repository.FeatureRepository;

import java.util.List;

@Service
public class AFService {

    @Autowired
    private FeatureRepository repository;

   public AnimalFeatures saveFeature(AnimalFeatures features){
       repository.save(features);
       return features;
   }

    public void deleteFeature(String id){
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Animal Feature with ID " + id + " not found.");
        }
    }

    public List<AnimalFeatures> getAllFeatures() {
        List<AnimalFeatures>allFeatures=repository.findAll();
        return allFeatures;
    }
}
