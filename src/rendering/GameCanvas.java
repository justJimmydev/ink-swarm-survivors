package rendering;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.image.BufferStrategy;
import java.awt.Graphics;
import game.math.Vector2D;

public class GameCanvas extends Canvas{

    private static final Color BACKGROUND_COLOR = Color.decode("#303030");
    private static final Color OBJECT_COLOR = Color.decode("#87ceeb");
    
    private static final int BACKGROUND_WIDTH = 1280;
    private static final int BACKGROUND_HEIGHT = 720;

    private static final int CHARACTER_WIDTH = 85;
    private static final int CHARACTER_HEIGHT = 85;

    public GameCanvas(){
        
    }

    public void bufferCanvas(int numBuffers){

        createBufferStrategy(numBuffers);
    }

    public void render(Vector2D vector){

        BufferStrategy bufferStrat = getBufferStrategy();
        Graphics graphic = bufferStrat.getDrawGraphics();
    
        int xPosition = 0;
        int yPosition = 0;

        graphic.setColor(BACKGROUND_COLOR);
        graphic.fillRect(xPosition, yPosition, BACKGROUND_WIDTH, BACKGROUND_HEIGHT);

   
        int characterXPosition = (int) vector.getX();
        int characterYPosition = (int) vector.getY();

        graphic.setColor(OBJECT_COLOR);
        graphic.fillRect(characterXPosition, characterYPosition, CHARACTER_WIDTH, CHARACTER_HEIGHT);

        graphic.dispose();
        bufferStrat.show();
    }
}
