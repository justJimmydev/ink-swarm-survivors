package game;

import window.GameWindow;
import rendering.GameCanvas;

public class Main{

    public static void main(String[] args){
        
        GameCanvas canva = new GameCanvas();
        GameWindow window = new GameWindow(canva);
        GameLoop gameLoop = new GameLoop(canva);

        Thread game = new Thread(gameLoop);

        game.start();
    }
}
