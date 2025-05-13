package seng201.team032.gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import seng201.team032.models.Race;
import seng201.team032.models.Route;


public class RouteSelectController extends WindowController {
    @FXML
    private Label labelRaceName;
    @FXML
    private Label labelRouteName;
    @FXML
    private Label labelDescription;
    @FXML
    private Label labelDistance;
    @FXML
    private Label labelDifficulty;
    @FXML
    private Label labelNumFuelStops;
    @FXML
    private Label labelFuelStopDistance;
    @FXML
    private ListView<Route> listViewRoutes;
    @FXML
    private Button buttonStartRace;
    private ObservableList<Route> routes;
    private Race selectedRace;

    @Override
    public void init() {
        selectedRace = getPlayer().getSelectedRace();
        labelRaceName.setText("Selected Race: " + selectedRace.getName());
        routes = FXCollections.observableArrayList(selectedRace.getRoutes());
        listViewRoutes.setItems(routes);
        listViewRoutes.getSelectionModel().selectedItemProperty().addListener(((observable, oldRoute, newRoute) -> {
            setLabels(newRoute);
            selectedRace.setSelectedRoute(newRoute);
        }));
        listViewRoutes.getSelectionModel().select(0);
    }

    private void setLabels(Route selected) {
        labelRouteName.setText("Selected Route: " + selected.getName());
        labelDescription.setText("Description: " + selected.getDescription());
        labelDistance.setText("Distance: " + selected.getDistance() + "km");
        labelDifficulty.setText("Difficulty: " + selected.getDifficulty() + "/5");
        labelNumFuelStops.setText("# Fuel Stops: " + selected.getFuelStops().size());
        labelFuelStopDistance.setText("Fuel Stop Distance: " + selected.getFuelStopDistance() + "km");
    }

    public void goBack() {
        getGameApplication().goToRace();
    }

    @FXML
    public void goToMainRace() {
        getGameApplication().goToMainRace(selectedRace);
    }
}
