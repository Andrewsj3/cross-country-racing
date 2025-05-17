package seng201.team032.gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import seng201.team032.models.Race;
import seng201.team032.models.Route;

/**
 * Controller responsible for letting the player choose a route before racing
 */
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
    private ObservableList<Route> routes;
    private Race selectedRace;

    /**
     * {@inheritDoc}
     */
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

    /**
     * Displays information for the selected route
     *
     * @param selected The selected route
     */
    private void setLabels(Route selected) {
        labelRouteName.setText("Selected Route: " + selected.getName());
        labelDescription.setText("Description: " + selected.getDescription());
        labelDistance.setText("Distance: " + selected.getDistance() + "km");
        labelDifficulty.setText("Difficulty: " + selected.getDifficulty() + "/3");
        labelNumFuelStops.setText("# Fuel Stops: " + selected.getFuelStops().size());
        labelFuelStopDistance.setText("Fuel Stop Distance: " + selected.getFuelStopDistance() + "km");
    }

    /**
     * Goes back to the race selection screen
     */
    @FXML
    public void goBack() {
        getGameApplication().goToRace();
    }

    /**
     * Proceeds to the main race
     */
    @FXML
    public void goToMainRace() {
        getGameApplication().goToMainRace(selectedRace);
    }
}
