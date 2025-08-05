package com.animalFeatures.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name="AnimalFeatures")
public class AnimalFeatures {
    @Id
    private String featureId= UUID.randomUUID().toString().substring(0,5);;
    private String type;
    private String sound;
    private String habitat;
    private String foodType;

    public AnimalFeatures() {
    }

    public AnimalFeatures(String foodType, String habitat, String sound, String type, String name, String featureId) {
        this.foodType = foodType;
        this.habitat = habitat;
        this.sound = sound;
        this.type = type;
        this.featureId = featureId;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String getSound() {
        return sound;
    }

    public void setSound(String sound) {
        this.sound = sound;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "AnmalFeatures{" +
                "featureId='" + featureId + '\'' +
                ", type='" + type + '\'' +
                ", sound='" + sound + '\'' +
                ", habitat='" + habitat + '\'' +
                ", foodType='" + foodType + '\'' +
                '}';
    }
}
