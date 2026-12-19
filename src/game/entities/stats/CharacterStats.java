package game.entities.stats;

public class CharacterStats{

    private final int maxHealth;
    private final double walkSpeed;
    private final double runSpeed;

    
    public CharacterStats(int maxHealth, double walkSpeed, double runSpeed){
        
        this.maxHealth = maxHealth;
        this.walkSpeed = walkSpeed;
        this.runSpeed = runSpeed;
    }

    public int getMaxHealth(){

        return this.maxHealth;
    }

    public double getWalkSpeed(){

        return this.walkSpeed;
    }

    public double getRunSpeed(){

        return this.runSpeed;
    }
}
