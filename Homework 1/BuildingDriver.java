public class BuildingDriver
{
    public static void main(String args[]) {
        Building build1 = new Building("The Midlands Dorm", 120);
        Building build2 = new Building("The Campus Library", 900);
        build1.printStatus();
        build2.printStatus();

        build1.addOccupants(50);
        build1.printStatus();
        build1.addOccupants(50);
        build1.printStatus();
        build1.addOccupants(50);
        build1.printStatus();

        build2.addOccupants(500);
        build2.printStatus();
        build2.subtractOccupants(300);
        build2.printStatus();
        build2.subtractOccupants(300);
        build2.printStatus();                
    }
}