import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Polyline;
import javafx.stage.Stage;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.geometry.Pos;
import javafx.scene.layout.FlowPane;
import javafx.scene.control.Slider;
import javafx.scene.transform.Rotate;
import javafx.geometry.Orientation;

public class Car extends Application
{
    public void start(Stage primaryStage)
    {
        double[] bodyPoints = {200, 25, 280, 25, 310, 50, 340, 50, 340, 80,
        300, 80, 300, 70, 290, 58, 270, 58, 260, 70, 260, 80, 210, 80, 210,
        70, 200, 58, 180, 58, 170, 70, 170, 80, 135, 80, 135, 50, 160, 50};
        Polygon car = new Polygon(bodyPoints);
        car.setFill(Color.GREEN);
        
        double[] door1points = {278, 27, 238, 27, 238, 78, 256, 78, 264, 57,
        278, 57, 278, 27};
        Polyline door1 = new Polyline(door1points);
        door1.setStroke(Color.BLACK);
 
        double[] door2points = {236, 27, 199, 27, 199, 57, 209, 57, 213, 78,
        236, 78, 236, 27};
        Polyline door2 = new Polyline(door2points);
        door2.setStroke(Color.BLACK);
        
        Circle tire1 = new Circle(280, 75, 15);
        tire1.setFill(Color.GREY);
        
        Circle tire2 = new Circle(190, 75, 15);
        tire2.setFill(Color.GREY);
        
        Rectangle light1 = new Rectangle(135, 60, 20, 10);
        light1.setFill(Color.YELLOW);

        Rectangle light2 = new Rectangle(320, 60, 20, 10);
        light2.setFill(Color.RED);
        
        Rectangle window1 = new Rectangle(275, 56, 35, 26);
        window1.setFill(Color.BLUE);
        Rotate rotate1 = new Rotate(180, 275, 56);
        window1.getTransforms().addAll(rotate1);
        Slider w1Slider = new Slider(0, 26, 26);
        w1Slider.setShowTickMarks(true);
        w1Slider.setOrientation(Orientation.VERTICAL);
        window1.heightProperty().bind(w1Slider.valueProperty());
        
        Rectangle window2 = new Rectangle(235, 56, 35, 26);
        window2.setFill(Color.BLUE);
        Rotate rotate2 = new Rotate(180, 235, 56);
        window2.getTransforms().addAll(rotate2);
        Slider w2Slider = new Slider(0, 26, 26);
        w2Slider.setShowTickMarks(true);
        w2Slider.setOrientation(Orientation.VERTICAL);
        window2.heightProperty().bind(w2Slider.valueProperty());

        
        Group root = new Group(car, tire1, tire2, light1, light2, window1,
        window2, door1, door2);
        
        FlowPane pane = new FlowPane(w2Slider, root, w1Slider);
        pane.setAlignment(Pos.CENTER);
        pane.setHgap(10);
        pane.setStyle("-fx-background-color: lightblue");
        
        Scene scene = new Scene(pane, 400, 400);
        
        primaryStage.setTitle("Car");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
