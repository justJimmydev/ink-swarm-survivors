package game;

import game.entities.allies.GameCharacter;

public class Player{

    private final String username;
    private final String birthday;
    
    private GameCharacter selectedCharacter = null;

    
    public Player(String username, String birthday){
        
        this.username = username;
        this.birthday = birthday;
    }

    public void setSelectedCharacter(GameCharacter selectedCharacter){

        this.selectedCharacter = selectedCharacter;
    }

    public String getUsername(){
        
        return this.username;
    }

    public String getBirthday(){

        return this.birthday;
    }

    public GameCharacter getSelectedCharacter(){

        return this.selectedCharacter;
    }
}
