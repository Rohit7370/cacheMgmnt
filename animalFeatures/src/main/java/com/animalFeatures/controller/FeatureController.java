package com.animalFeatures.controller;

import com.animalFeatures.service.AFService;
import com.animalFeatures.entity.AnimalFeatures;
import com.animalFeatures.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feature")
public class FeatureController {
    @Autowired
    AFService service;

    @Autowired
    KafkaService kafkaService;

    @PostMapping("/addFeatures")
    public ResponseEntity<String> save(@RequestBody AnimalFeatures features){
        service.saveFeature(features);
        System.out.println("request sent to service...!!");
        kafkaService.sendFeature(features);
        return new ResponseEntity<>("Feature added successfully",HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable String id){
        service.deleteFeature(id);
        return new ResponseEntity<>("Feature deleted successfully", HttpStatus.OK);
    }

    @GetMapping("/getFeatures")
    public ResponseEntity<List<AnimalFeatures>> getAllStudents() {
        List<AnimalFeatures> features = service.getAllFeatures();
        return new ResponseEntity<>(features, HttpStatus.OK);
    }
}
