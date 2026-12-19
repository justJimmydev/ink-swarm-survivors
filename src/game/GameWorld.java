package game;

import java.awt.event.KeyListener
import rendering.Renderable;
import game.Updatable;
import game.FixedUpdatable;
import game.datastructure.ArrayList;
import game.entities.allies.GameCharacter;
import game.math.Vector2D;

//import game.entities.enemies.GameEnemies;

public class GameWorld implements Renderable, Updatable, FixedUpdatable{

    // private ArrayList<GameEnemies> enemyList = new ArrayList(100);
    
    private Player[] players;

    /*
    private int NumberOfWaves = 1;
    private double enemySpawnTimer = 0.0;
    private final double enemySpawnInterval = (Math.pow(NumberOfWaves,2) + 4.0) * 60; // 5 seconds Spawntime multiply with 60 UPS
    */

    public GameWorld(Player players[]){

        this.players = players;
    }

    @Override
    public void render(){
        
    }
        
    @Override
    public void update(){

    }

    @Override
    public void fixedUpdate(){
        
        //enemySpawnTimer += deltaTime;

        /*if(enemySpawnTimer >= enemySpawnInterval){

            spawnEnemy();
        }*/
        if(singlePlayer != null){
        
            switch(

        } else{

            for(int i = 0; i < players.length; i++){
            
                if()
                players[i].getSelectedCharacter().move();
            }
        }
    }

    /*
    private void spawnEnemy(){
        
        int counter = 0;
        enemyList.add(counter++);
    }

    private void enemyDied(){

        //drop item base on rarity 
    }
    */
}
