package com.ggit.simulation;

public class animal {
    private Vector2D position ;
    public animal(Vector2D position){
        this.position = position;
    }
    public Vector2D getPosition(){
        return position;
    }

    public void move(MapDirection direction) {
        position = position.add(direction.getUnitVector());
        System.out.println("Nowa pozycja zwierzęcia: " + position);
    }


}
