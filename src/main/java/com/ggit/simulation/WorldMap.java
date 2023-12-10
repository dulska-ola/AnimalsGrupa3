package com.ggit.simulation;

import java.util.*;

public class WorldMap extends AbstractWorldMap {

    private int dayNumber = 1;
    private Map<Vector2D, Plant> plants;
    private AnimalsMapping animals;
    private final static int noOfPlants = 5;

    private final static int noOfAnimals = 15;
    private static final int animalEnergy = 50;
    private static final int plantEnergy = 10;
    private static final int dayEnergy = 5;
    private static final Random random = new Random();
    public WorldMap(int width, int height){
        super(width, height);
        plants = new HashMap<>();
        for (int i = 0; i < noOfPlants;i++) addPlant();
        animals = new AnimalsMapping();
    }

    private void addPlant(){
        if (width * height == plants.size()) return;

        Vector2D position = getRandomPosition();
        while (isOccupiedByPlant(position)) position = getRandomPosition();
        plants.put(position, new Plant(position));
    }

    private boolean isOccupiedByPlant(Vector2D position) {
        return plants.containsKey(position);
    }

    private Vector2D getRandomPosition(){
        return new Vector2D(random.nextInt(width), random.nextInt(height));
    }
    @Override
    public void run() {
        MapDirection[] directions = MapDirection.values();
        animals.list.forEach(animal-> {
            animal.move(directions[random.nextInt(directions.length)]);
            animals.placeAnimalOnMap(animal);
        });
    }

    @Override
    public void eat() {
        animals.mapping.forEach((pos, animals) -> {
            if (isOccupiedByPlant(pos)) {
                animals.stream().max(animal::compareTo).ifPresent(animal -> {
                    System.out.println(String.format("Zwierzę %s zjadło roślinę", animal.getId()));
                    animal.withChangedEnergy(animal.getEnergy() + plantEnergy);
                    plants.remove(animal.getPosition());
                    addPlant();
                });
            }
        });
    }

    @Override
    public void startDay(){
        System.out.println("Nowy dzień numer" + dayNumber);
    }
    @Override
    public void endDay(){
        dayNumber++;
        int animalsCount = animals.list.size();
        animals.updateAnimals(
                animals.list.stream()
                        .map(animal -> animal.withChangedEnergy(animal.getEnergy() - dayEnergy))
                        .filter(animal ->animal.getEnergy()>=0)
                        .map(animal::dayOlder)
                        .toList()
        );
        System.out.printf("Zwierząt było %d, pozostało %d/n", animalsCount,animals.list.size());
    }

    private class AnimalsMapping {
        List<animal> list;
        Map<Vector2D, List<animal>> mapping;

        AnimalsMapping() {
            list = new LinkedList<>();
            mapping = new HashMap<>();
            for (int i = 0; i < noOfAnimals; i++) addAnimal();
        }

        void addAnimal() {
            animal animal = new animal(getRandomPosition(), animalEnergy);
            placeAnimalOnMap(animal);
            list.add(animal);
        }


        void placeAnimalOnMap(animal animal){
           mapping.computeIfAbsent(animal.getPosition(),pos-> new LinkedList<>()).add(animal);
        }


        void updateAnimals(List<animal> animals){
            list = animals;
            mapping.clear();
        }
    }
}
