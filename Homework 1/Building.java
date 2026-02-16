//Problem #2
public class Building
{
    private String name;
    private int occCapacity;
    private int occPresent;
    public Building (String newName, int newCapacity){
        name = newName;
        occCapacity = newCapacity;
    }
    public void addOccupants(int arrivingOcc){
        if(occPresent + arrivingOcc <= occCapacity){
            occPresent = occPresent + arrivingOcc;
        }
        else{
            System.out.println(name + " cannot hold that many more occupants.");
        }
    }
    public void subtractOccupants(int departingOcc){
        if(occPresent - departingOcc > 0){
            occPresent = occPresent - departingOcc;
        }
        else{
            System.out.println(name + " cannot remove that many occupants.");
        }
    }
    public void printStatus(){
        System.out.println(name + " currently has " 
        + occPresent + " out of " + occCapacity + " people present.");
    }
}
