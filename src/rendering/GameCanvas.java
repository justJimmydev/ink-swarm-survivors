package rendering;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.image.BufferStrategy;
import java.awt.Graphics;

public class GameCanvas extends Canvas{

    private static final Color BACKGROUND_COLOR = Color.decode("#303030");
    private static final Color OBJECT_COLOR = Color.decode("#87ceeb");
    
    private static final int BACKGROUND_WIDTH = 1280;
    private static final int BACKGROUND_HEIGHT = 720;

    private static final int OBJECT_WIDTH = 85;
    private static final int OBJECT_HEIGHT = 85;

    public GameCanvas(){
        
    }

    public void bufferCanvas(int numBuffers){

        createBufferStrategy(numBuffers);
    }

    public void render(){

        BufferStrategy bufferStrat = getBufferStrategy();
        Graphics graphic = bufferStrat.getDrawGraphics();
    
        int xPosition = 0;
        int yPosition = 0;

        graphic.setColor(BACKGROUND_COLOR);
        graphic.fillRect(xPosition, yPosition, BACKGROUND_WIDTH, BACKGROUND_HEIGHT);

   
        xPosition = 100;
        yPosition = 120;

        graphic.setColor(OBJECT_COLOR);
        graphic.fillRect(xPosition, yPosition, OBJECT_WIDTH, OBJECT_HEIGHT);

        graphic.dispose();
        bufferStrat.show();
    }
}
