package input;

import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import game.math.Vector2D;
import game.entities.allies.GameCharacter;
import game.Player;

public class InputHandler implements KeyListener {

    private Vector2D upWards = new Vector2D(0, 1);
    private Vector2D downWards = new Vector2D(0, -1);
    private Vector2D right = new Vector2D(1, 0);
    private Vector2D left = new Vector2D(-1, 0);

    private GameCharacter character;

    public InputHandler(Player player){
        
        this.character = player.getSelectedCharacter();
    }

    @Override
    public void keyPressed(KeyEvent event){

        switch(event.getKeyChar()){

            case 'w': if(character != null) character.move(upWards);
                break;

            case 's': if(character != null) character.move(downWards);
                break;

            case 'd': if(character != null) character.move(right);
                break;

            case 'a': if(character != null) character.move(left);
                break;

        }
    }

    @Override
    public void KeyReleased(KeyEvent event){

    }

    @Override
    public void keyTyped(KeyEvent event){

    }
}
