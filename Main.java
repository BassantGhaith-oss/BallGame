import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.scene.input.KeyCode;

public class Main extends Application{
    public static void main(String[] args){
        launch(args);
    }
    public void start(Stage stage){
        Pane pane = new Pane();
        Rectangle LeftBasket = new Rectangle(0,125,150,250);
        Rectangle RightBasket = new Rectangle(550,125,150,250);

        LeftBasket.setFill(Color.LIGHTBLUE);
        RightBasket.setFill(Color.PINK);

        
        Polygon LeftPlayer  = new Polygon(
            150, 225,
            150, 275,
            200, 250
        );

        Polygon RightPlayer = new Polygon(
            550,225,
            500,250,
            550,275
        );

        LeftPlayer.setFill(Color.BLUE); 
        RightPlayer.setFill(Color.RED);

        Scene scene = new Scene (pane,700,500);
        scene.setOnKeyPressed(e->{
            
            if(e.getCode() == KeyCode.UP)    { RightPlayer.setTranslateY( RightPlayer.getTranslateY() - 10 );}
            if(e.getCode() == KeyCode.DOWN)  { RightPlayer.setTranslateY( RightPlayer.getTranslateY() + 10 );}
            if(e.getCode() == KeyCode.LEFT)  { RightPlayer.setTranslateX( RightPlayer.getTranslateX() - 10 );}
            if(e.getCode() == KeyCode.RIGHT) { RightPlayer.setTranslateX( RightPlayer.getTranslateX() + 10 );}


            if(e.getCode() == KeyCode.W)  { LeftPlayer.setTranslateY( LeftPlayer.getTranslateY() - 10 );}
            if(e.getCode() == KeyCode.S)  { LeftPlayer.setTranslateY( LeftPlayer.getTranslateY() + 10 );}
            if(e.getCode() == KeyCode.A)  { LeftPlayer.setTranslateX( LeftPlayer.getTranslateX() - 10 );}
            if(e.getCode() == KeyCode.D)  { LeftPlayer.setTranslateX( LeftPlayer.getTranslateX() + 10 );}

        });

        //set the background color to be alike to the grass
        for (int i = 0; i < 7; i++) {
           Rectangle stripe = new Rectangle(i * 100, 0, 100, 500);   
           stripe.setFill(i % 2 == 0 ? Color.web("#4CAF50") : Color.web("#43A047"));
           pane.getChildren().add(stripe);
        }
        
        Timeline spawner = new Timeline(new KeyFrame(Duration.seconds(1.5), e -> {

        double r = 13;
        double x = 150 + r + Math.random() * (400 - 2 * r);
        double y = r + Math.random() * (500 - 2 * r);
        
        Circle ball = new Circle(x, y, r, Color.WHITE);
        pane.getChildren().add(ball);

        }));

        spawner.setCycleCount(Timeline.INDEFINITE); 
        spawner.play();                    

        pane.getChildren().addAll(LeftBasket , RightBasket , LeftPlayer , RightPlayer);
        stage.setTitle("Douple Trouble");
        stage.setScene(scene);
        stage.show();
    }
}
