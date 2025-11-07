import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;

import static java.lang.Integer.parseInt;

/**
 * @author Haniyeh Jalayeri
 * class PaintApp for the GUI
 */
public class PaintApp extends Application {
    // TODO: Instance Variables for View Components and Model
    private TextField xPosition, yPosition, sizeField, rgb1, rgb2, rgb3;
    private Label location, color, size, errorLabel;
    private Button circle, square, draw, unDraw;
    //adding variable for model
    GraphicsContext gc;
    private ArrayList<GeometricObject> shapes  =new ArrayList<>();
    private boolean drawSquare = false;


    // TODO: Private Event Handlers and Helper Methods

    /**
     * the method for circle button
     * @param e is an object of ActionEvent
     */
    private void circleButton(ActionEvent e){
        drawSquare = false;
    }
    /**
     * the method for square button
     * @param e is an object of ActionEvent
     */
    private void squareButton(ActionEvent e){
        drawSquare =true;
    }
    /**
     * the method for handeling the mouse event
     * @param me is an object of MouseEvent
     */
    private void drawMouseHandler(MouseEvent me){
        createShap(String.valueOf(me.getX()), String.valueOf(me.getY()),sizeField.getText(),rgb1.getText(),rgb2.getText(),rgb3.getText(), drawSquare);

    }
    /**
     * the method for draw button
     * @param e is an object of ActionEvent
     */
    private void drawButton(ActionEvent e){
        createShap(xPosition.getText(), yPosition.getText(),sizeField.getText(),rgb1.getText(),rgb2.getText(),rgb3.getText(), drawSquare);
    }
    /**
     * the method for undraw button
     * @param e is an object of ActionEvent
     */
    private void unDrawButton(ActionEvent e){
        unDraw();
    }

    /**
     * This is where you create your components and the model and add event
     * handlers.
     * @param stage The main stage
     * @throws Exception
     */
    @Override
    public void start(Stage stage) throws Exception {
        Pane root = new Pane();
        Scene scene = new Scene(root, 750, 600);
        stage.setTitle("Assignment 8");
        stage.setScene(scene);
        Canvas canvas = new Canvas(750, 600);
        gc = canvas.getGraphicsContext2D();
        root.getChildren().add(canvas);
        // TODO: Add your GUI-building code here

        // 1. Create the model
        // 2. Create the GUI components
        circle = new Button("Circle");
        square = new Button("Square");
        location = new Label("Location:");
        xPosition = new TextField("");
        yPosition = new TextField("");
        size = new Label("Size:");
        sizeField = new TextField("");
        color = new Label("Color:");
        rgb1 = new TextField("");
        rgb2 = new TextField("");
        rgb3 = new TextField("");
        draw = new Button("Draw");
        unDraw = new Button("UnDraw");
        errorLabel = new Label("No Errors");
        errorLabel.setTextFill(Color.GREEN);

        // 3. Add components to the root
        root.getChildren().addAll(xPosition, yPosition, sizeField, rgb1, rgb2, rgb3, location, color, size, errorLabel, circle, square, draw, unDraw);
        // 4. Configure the components (colors, fonts, size, location)
        circle.relocate(20, 500);
        square.relocate(70, 500);
        location.relocate(135, 505);
        xPosition.setPrefWidth(40);
        xPosition.relocate(190, 500);
        yPosition.setPrefWidth(40);
        yPosition.relocate(240, 500);
        size.relocate(300, 505);
        sizeField.relocate(330,500);
        sizeField.setPrefWidth(40);
        color.relocate(385,505);
        rgb1.relocate(420,500);
        rgb1.setPrefWidth(40);
        rgb2.relocate(460,500);
        rgb2.setPrefWidth(40);
        rgb3.relocate(500,500);
        rgb3.setPrefWidth(40);
        draw.relocate(560, 500);
        unDraw.relocate(610, 500);
        errorLabel.relocate(290, 550);
        // 5. Add Event Handlers and do final setup

        draw.setOnAction(this::drawButton);
        circle.setOnAction(this::circleButton);
        square.setOnAction(this::squareButton);
        unDraw.setOnAction(this::unDrawButton);
        scene.addEventHandler(MouseEvent.MOUSE_PRESSED, this::drawMouseHandler);
        scene.addEventHandler(MouseEvent.MOUSE_DRAGGED, this::drawMouseHandler);
        // 6. Show the stage
        stage.show();
    }

    /**
     * this a method for creating the shape
     * @param xP x position which is string and come from the textField
     * @param yP y position which is string and come from the textField
     * @param sSize size which is string and come from the textField
     * @param rC is related to red in rgb and come from the textField
     * @param gC is related to green in rgb and come from the textField
     * @param bC is related to blue in rgb and come from the textField
     * @param isSquare is a boolean which is based on that method draw square or circle
     */
    private void createShap(String xP, String yP, String sSize, String rC, String gC, String bC, boolean isSquare){
        try {
            double x = Double.parseDouble(xP);
            double y = Double.parseDouble(yP);
            double size = Double.parseDouble(sSize);
            int r = Integer.parseInt(rC);
            int g = Integer.parseInt(gC);
            int b = Integer.parseInt(bC);
            if(x <= 0 || x > 750){
                throw new IllegalArgumentException("X-location must be between 0 and 750");
            }
            if(y <=0 || y > 460){
                throw new IllegalArgumentException("Y-location must be between 0 and 460");
            }
            if(size <= 0 || size > 50){
                throw new IllegalArgumentException("size must be a number between 0 and 50");
            }
            if (r < 0 || r > 255) {
                throw new IllegalArgumentException("Red value must be between 0 and 255");
            }
            if (g < 0 || g > 255) {
                throw new IllegalArgumentException("Green value must be between 0 and 255");
            }
            if (b < 0 || b > 255) {
                throw new IllegalArgumentException("Blue value must be between 0 and 255");
            }
            GeometricObject shape;
            if(isSquare){
                shape = new Square(x, y, Color.rgb(r, g, b), size);
            }else{
                shape = new Circle(x, y, Color.rgb(r, g, b), size);
            }
            shapes.add(shape);
            draw();
            errorLabel.setText("No Error");
            errorLabel.setTextFill(Color.GREEN);

        }catch(NumberFormatException e){
            errorLabel.setText("Error: all fields must be numeric");
            errorLabel.setTextFill(Color.RED);
        }catch(Exception e){
            errorLabel.setText("Error: "+e.getMessage());
            errorLabel.setTextFill(Color.RED);
        }
    }

    /**
     * method draw which go to arraylist and draw each shapes
     */
    private void draw() {
        for (GeometricObject shape : shapes) {
            shape.draw(gc);
        }
    }

    /**
     * which remove the last shape that drawn and clear the canvas and draw. if there is no shape to remove it says no shape to remove
     */
    private void unDraw(){
        if(!shapes.isEmpty()){
            shapes.remove(shapes.size()-1);
            gc.clearRect(0, 0, 750,530);
            draw();
        }else{
            errorLabel.setText("No shapes to remove");
            errorLabel.setTextFill(Color.RED);
        }
    }
    /**
     * Make no changes here.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        launch(args);
    }
}
