
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {
    @Override
    public void start(Stage primaryStage) {
    	
    	ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");
    	
    	TextField textFieldName = new TextField();
    	TextField textFieldCity = new TextField();
    	TextField textFieldRent = new TextField();
    	TextField textFieldOwner = new TextField();
        
    	GridPane propertyGrid = new GridPane();
    	propertyGrid.setHgap(10);
    	propertyGrid.setVgap(6);

    	propertyGrid.addRow(0, new Label("Property Name:"), textFieldName);
    	propertyGrid.addRow(1, new Label("City:"), textFieldCity);
    	propertyGrid.addRow(2, new Label("Rent:"), textFieldRent);
    	propertyGrid.addRow(3, new Label("Owner:"), textFieldOwner);

    	VBox PropertyGridHolder = new VBox(10, propertyGrid);
    	PropertyGridHolder.setPadding(new Insets(0));

        TextFlow outputFlow = new TextFlow();
        outputFlow.setPadding(new Insets(10));
        outputFlow.setPrefHeight(250);
        outputFlow.setStyle("-fx-background-color: white; -fx-border-color: gray;");
        
        Button buttonAddProperty = new Button("Add Property");
        Button buttonShowAll = new Button("Show All Properties");
        Button buttonTotalRent = new Button("Show Total Rent");

        HBox buttons = new HBox(10, buttonShowAll, buttonTotalRent, buttonAddProperty);

        /* ================= EVENTS ================= */
        buttonAddProperty.setOnAction(e -> {
        	
        	Property toAdd = new Property(
        			textFieldName.getText(),
        			textFieldCity.getText(),
        			parseDouble(textFieldRent.getText()),
        			textFieldOwner.getText()
        			);

        	int index = mc.addProperty(toAdd);
        	Text propertyAddedStatus;
        	if(index == -1)
        	{
        		propertyAddedStatus = new Text("Failed to Add New Property!\n");
        	}
        	else
        	{
        		propertyAddedStatus = new Text("Property added at index " + index + ".\n");
        	}
        	outputFlow.getChildren().add(propertyAddedStatus);
        });

        buttonShowAll.setOnAction(e -> {
            Text output = new Text(mc.toString() + "\n\n" + "Program made by Benjamin Chu\n");
            outputFlow.getChildren().add(output);
        });

        buttonTotalRent.setOnAction(e -> {
        	Text output = new Text(String.format("Total rent: $%.2f", mc.totalRent()) + "\n");
        	outputFlow.getChildren().add(output);
        });

        /* ================= MAIN LAYOUT ================= */
        HBox propertyInput = new HBox(20, PropertyGridHolder);
        VBox mainLayout = new VBox(15, propertyInput, buttons, outputFlow);
        mainLayout.setPadding(new Insets(15));

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 700, 500);
        primaryStage.setTitle("Property Management");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(false);
        primaryStage.show();
    }
    
    private double parseDouble(String s) {
        try {
            return Double.parseDouble(s.trim());
        } catch (Exception e) {
            return 0.0;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
