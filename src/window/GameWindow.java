package window;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import rendering.GameCanvas;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.awt.GraphicsConfiguration;
import java.awt.Rectangle;



public class GameWindow extends JFrame{

    private static final String TITLE = "Ink Swarm Survivors";
    private static final String IMAGE = "/assets/Game-Logo.png";
    private static final int HEIGHT = 720;
    private static final int WIDTH = 1280;
    private static final int NUM_BUFFERS = 2;

    public GameWindow(GameCanvas canvas) {
        
        setTitle(TITLE);
        setSize(WIDTH, HEIGHT);                           
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   //exit out of application
        setResizable(false);                              //prevent frame from being resized
        ImageIcon image = new ImageIcon(                  //create an instance of the class ImageIcon
                GameWindow.class.getResource(IMAGE)
                );
        setIconImage(image.getImage());                   //change icon of frame
        
        add(canvas);
        
        centerOnDefaultMonitor();
        setVisible(true);
        
        canvas.bufferCanvas(NUM_BUFFERS);
    }

    private void centerOnDefaultMonitor() {

        GraphicsConfiguration config = GraphicsEnvironment
            .getLocalGraphicsEnvironment()
            .getDefaultScreenDevice()
            .getDefaultConfiguration();

        Rectangle bounds = config.getBounds();

        int x = bounds.x + Math.max(
                0, (bounds.width - getWidth()) / 2
        );

        int y = bounds.y + Math.max(
                0, (bounds.height - getHeight()) / 2
        );
        
        setLocation(x,y);
        
    }
}
