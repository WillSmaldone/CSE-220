import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.transform.Rotate;
/**
 * Write a description of class Pinwheel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pinwheel extends Application
{
    public void start(Stage primaryStage){
        Arc blueArc = new Arc(150, 150, 50, 50, 45, 90);
        blueArc.setType(ArcType.ROUND);
        blueArc.setStroke(null);
        blueArc.setFill(Color.BLUE);
        
        Arc redArc = new Arc(150, 150, 50, 50, 135, 90);
        redArc.setType(ArcType.ROUND);
        redArc.setStroke(null);
        redArc.setFill(Color.RED);
        
        Arc yellowArc = new Arc(150, 150, 50, 50, 225, 90);
        yellowArc.setType(ArcType.ROUND);
        yellowArc.setStroke(null);
        yellowArc.setFill(Color.YELLOW);
        
        Arc greenArc = new Arc(150, 150, 50, 50, 315, 90);
        greenArc.setType(ArcType.ROUND);
        greenArc.setStroke(null);
        greenArc.setFill(Color.GREEN);       
        
        Group pinwheel = new Group(blueArc, redArc, yellowArc, greenArc);        
        
        Button spin = new Button("Rotate Right");
        spin.setOnAction(e -> {
            Rotate rotate = new Rotate(90, 150, 150);
            pinwheel.getTransforms().addAll(rotate);
        });

        FlowPane pane = new FlowPane(pinwheel, spin);
        pane.setAlignment(Pos.CENTER);
        pane.setHgap(60);
        
        Scene scene = new Scene(pane, 500, 300, Color.GREY);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
