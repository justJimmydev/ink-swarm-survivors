package game;

import java.util.concurrent.locks.LockSupport;
import rendering.GameCanvas;
import game.math.Vector2D;
import game.entities.allies.GameCharacter;

public class GameLoop implements Runnable{

    private static final int TARGET_UPS = 60;
    private static final int TARGET_FPS = 165;
    private static final long NANOS_PER_SECOND = 1_000_000_000L;
    private static final long FIXEDUPDATE_INTERVAL_NANOS = NANOS_PER_SECOND / TARGET_UPS;
    private static final long UPDATE_INTERVAL_NANOS = NANOS_PER_SECOND / TARGET_FPS;
    private static boolean playing = true;

    private final GameCanvas canvas;

    public GameLoop(GameCanvas canvas){
        
        this.canvas = canvas;
    
    }

    @Override
    public void run(){
        
        long previousFixedTime = System.nanoTime();
        long previousTime = System.nanoTime();
        long debugPreviousTime = System.nanoTime();
        
        System.out.println("Game is running! Current Time: " + previousTime);

        int fixedUpdateCounter = 0;
        int renderedFramesCounter = 0;

        while(playing){
            
            long currentFixedTime = System.nanoTime();
                 
            while(currentFixedTime - previousFixedTime >= FIXEDUPDATE_INTERVAL_NANOS){
                
                fixedUpdate();
                previousFixedTime += FIXEDUPDATE_INTERVAL_NANOS;
                fixedUpdateCounter++;
            } 
            
            long currentTime = System.nanoTime();

            if(currentTime - previousTime >= UPDATE_INTERVAL_NANOS){

                update();
                render();
                
                previousTime = currentTime;
                renderedFramesCounter++;
            }

            long now = System.nanoTime();
            long remainingFixedTime = FIXEDUPDATE_INTERVAL_NANOS - (now - previousFixedTime);
            long remainingFrameTime = UPDATE_INTERVAL_NANOS - (now - previousTime);
            long sleepTime = Math.min(remainingFixedTime,remainingFrameTime);

            long debugTime = System.nanoTime();

            if(debugTime - debugPreviousTime >= NANOS_PER_SECOND){
         
                System.out.println("UPS: " + fixedUpdateCounter + " | FPS: " + renderedFramesCounter);
                fixedUpdateCounter = 0;
                renderedFramesCounter = 0;
                debugPreviousTime = debugTime;
        
            }

            if(sleepTime > 0){
                LockSupport.parkNanos(sleepTime);
            }
            
        }
    }

    private void fixedUpdate(){
        
    }

    private void update(){

    }

    private void render(){
        
    }
}
