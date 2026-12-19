package game.math;

public class Vector2D{

    private final double x;
    private final double y;

    
    public Vector2D(double x, double y){
            
        this.x = x;
        this.y = y;
        
    }

    public Vector2D add(Vector2D vector2D){
        
        double newX = this.x + vector2D.getX();
        double newY = this.y + vector2D.getY(); 

        return new Vector2D(newX, newY);
    
    }

    public Vector2D substract(Vector2D vector2D){

        double newX = this.x - vector2D.getX();
        double newY = this.y - vector2D.getY();

        return new Vector2D(newX, newY);

    }

    public Vector2D multiply(double scalar){

        double newX = scalar * this.x;
        double newY = scalar * this.y;

        Vector2D newVector2D = new Vector2D(newX, newY);

        return newVector2D;
    }

    public double getX(){

        return x;
    }

    public double getY(){

        return y;
    }

}
