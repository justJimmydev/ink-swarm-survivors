package game;

import window.GameWindow;
import rendering.GameCanvas;
import game.entities.allies.GameCharacter;
import game.math.Vector2D;
import game.entities.stats.CharacterStats;

public class Main{

    public static void main(String[] args){
        
        GameCanvas canva = new GameCanvas();
        GameWindow window = new GameWindow(canva);
        
        CharacterStats hinaStats = new CharacterStats(100, 1.5, 3);
        GameCharacter hina = new GameCharacter("Hina", hinaStats, new Vector2D(80, 120));
        GameLoop gameLoop = new GameLoop(canva, hina);

        Thread game = new Thread(gameLoop);

        game.start();

    }
}
