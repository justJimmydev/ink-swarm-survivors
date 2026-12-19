package game.datastructure;

public class ArrayList<T>{

    private Object[] objectArray;
    private int size = 0;
    
    public ArrayList(int initialCapacity){
        
        if(initialCapacity > 0){
        
            objectArray = new Object[initialCapacity];
                      
        } else {
            
            throw new IllegalArgumentException("Invalid argument");
        }
    }

    public int getSize(){

        return size;
    }

    public T get(int index){

        if(index < 0 || index >= size) {

            return null;
        }

        return (T) objectArray[index];
    }

    private void ensureCapacity(){

        if(size == objectArray.length){

            Object[] tmp = new Object[objectArray.length * 2];
            
            for(int i = 0; i < objectArray.length; i++){

                tmp[i] = objectArray[i];
            }

            objectArray = tmp;
        }
    }

    private void reduceCapacity(){

        if(objectArray.length / 4 > 0 && size == objectArray.length / 4){

            Object[] tmp = new Object[objectArray.length / 2];
            
            for(int i = 0; i < tmp.length; i++){

                tmp[i] = objectArray[i];
            }

            objectArray = tmp;
        }
    }

    public void add(T object){

        ensureCapacity();
        objectArray[size] = object;
        size++;
    }

    public void remove(int index){

        if(index >= 0 && index < size){     
            
            int counter = index;

            while(counter < size - 1){

                objectArray[counter] = objectArray[counter + 1];
                counter++;
            }
        
            objectArray[counter] = null;
            size--;

            reduceCapacity();
        
        } else{
            
            throw new IllegalArgumentException("Index out of Bounds!");

        }
    }

    public void removeUnordered(int index){

        if(index >= 0 && index < size - 1){
            
            objectArray[index] = objectArray[size - 1];
            objectArray[size - 1] = null;
            size--;
        
        } else if(index < 0 || index >= size){

            throw new IllegalArgumentException("Index out of Bounds!");
        
        } else if(size > 0 && index == size - 1){

            objectArray[index] = null;
            size--;
        }
    } 
}
