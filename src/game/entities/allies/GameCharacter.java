package game.entities.allies;

import game.math.Vector2D;
import game.entities.stats.CharacterStats;


public class GameCharacter{

    private final String name;
    
    private final CharacterStats stats;

    private int currentHealth;
    private Vector2D position;


    public GameCharacter(String name, CharacterStats stats, Vector2D position){

        this.name = name;
        this.stats = stats;
        this.currentHealth = stats.getMaxHealth();  
        this.position = position;
    
    }

    public void move(Vector2D direction){

        // If the shift key isn't pressed, then walk
        Vector2D displacement = direction.multiply(stats.getWalkSpeed());
        Vector2D newPosition = getPosition().add(displacement);
        setPosition(newPosition);

        //else if the shift key is pressed, then run
        // Vector2D displacement = direction.multiply(this.runSpeed);
        // Vector2D displacement = getPosition().add(displacement);
        // setPosition(newPosition);
    }


    public void sufferDamage(int damage){
        
        if(this.currentHealth > 0){
        
            this.currentHealth = Math.max(0, getCurrentHealth() - damage);
        }
    }

    public String getName(){
        
        return this.name;
    }

    public Vector2D getPosition(){

        return this.position;
    }

    public int getCurrentHealth(){

        return this.currentHealth;
    }


    public void setPosition(Vector2D position){

        this.position = position;
    }
}
