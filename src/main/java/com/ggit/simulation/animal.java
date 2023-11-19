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
        position = pbc(position.add(direction.getUnitVector()));
        System.out.println("Nowa pozycja zwierzęcia: " + position);
    }

    private Vector2D pbc(Vector2D position){
        int width = Simulation.getWidth();
        int  height = Simulation.getHeight();
        if (position.getX() < 0) return position.add(new Vector2D(width,0));
        if (position.getX() >= width) return position.substrack(new Vector2D(width,0));
        if (position.getY() < 0) return position.add(new Vector2D(0,height));
        if (position.getY() >= height) return position.substrack(new Vector2D(0,height));
        return position;
    }

}
