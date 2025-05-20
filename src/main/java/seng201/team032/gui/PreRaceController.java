package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team032.models.Race;
import seng201.team032.services.DiskService;

import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Controller responsible for letting the player select the desired race
 */
public class PreRaceController extends WindowController {
    private static final int NUM_RACES = 6;
    private static final String RACES_PATH = "src/main/resources/races/";
    private final ArrayList<Race> races = new ArrayList<>();
    private List<Label> names;
    private List<Label> distances;
    private List<Label> opponents;
    private List<Label> prizes;
    private List<Label> routes;
    private List<Button> buttons;

    @FXML
    private Label labelName1;
    @FXML
    private Label labelName2;
    @FXML
    private Label labelName3;
    @FXML
    private Label labelName4;
    @FXML
    private Label labelName5;
    @FXML
    private Label labelName6;
    @FXML
    private Label labelDistance1;
    @FXML
    private Label labelDistance2;
    @FXML
    private Label labelDistance3;
    @FXML
    private Label labelDistance4;
    @FXML
    private Label labelDistance5;
    @FXML
    private Label labelDistance6;
    @FXML
    private Label labelOpponents1;
    @FXML
    private Label labelOpponents2;
    @FXML
    private Label labelOpponents3;
    @FXML
    private Label labelOpponents4;
    @FXML
    private Label labelOpponents5;
    @FXML
    private Label labelOpponents6;
    @FXML
    private Label labelPrize1;
    @FXML
    private Label labelPrize2;
    @FXML
    private Label labelPrize3;
    @FXML
    private Label labelPrize4;
    @FXML
    private Label labelPrize5;
    @FXML
    private Label labelPrize6;
    @FXML
    private Label labelRoutes1;
    @FXML
    private Label labelRoutes2;
    @FXML
    private Label labelRoutes3;
    @FXML
    private Label labelRoutes4;
    @FXML
    private Label labelRoutes5;
    @FXML
    private Label labelRoutes6;
    @FXML
    private Button buttonSelect1;
    @FXML
    private Button buttonSelect2;
    @FXML
    private Button buttonSelect3;
    @FXML
    private Button buttonSelect4;
    @FXML
    private Button buttonSelect5;
    @FXML
    private Button buttonSelect6;

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        names = List.of(labelName1, labelName2, labelName3, labelName4, labelName5, labelName6);
        distances = List.of(labelDistance1, labelDistance2, labelDistance3, labelDistance4, labelDistance5,
                labelDistance6);
        opponents = List.of(labelOpponents1, labelOpponents2, labelOpponents3, labelOpponents4, labelOpponents5,
                labelOpponents6);
        prizes = List.of(labelPrize1, labelPrize2, labelPrize3, labelPrize4, labelPrize5, labelPrize6);
        routes = List.of(labelRoutes1, labelRoutes2, labelRoutes3, labelRoutes4, labelRoutes5, labelRoutes6);
        buttons = List.of(buttonSelect1, buttonSelect2, buttonSelect3, buttonSelect4, buttonSelect5, buttonSelect6);
        populateRaces();
        DecimalFormat df = new DecimalFormat("$##,###");
        for (int i = 0; i < NUM_RACES; ++i) {
            Race r = races.get(i);
            names.get(i).setText(r.getName());
            distances.get(i).setText("Distance: " + r.getDuration() + "hrs");
            opponents.get(i).setText("Opponents: " + r.getEntries());
            prizes.get(i).setText("Prize Money: " + df.format(r.getPrizeMoney()));
            routes.get(i).setText("Available Routes: " + r.getRoutes().size());
            buttons.get(i).setOnAction((e) -> {
                getPlayer().setSelectedRace(r);
                goToRouteSelect();
            });
        }
    }

    /**
     * Reads races stored on disk and stores them for future use
     */
    private void populateRaces() {
        File dir = new File(RACES_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Race r = (Race) DiskService.readFromDisk(RACES_PATH + filename);
            races.add(r);
        }
        races.sort(Comparator.comparingInt(Race::getPrizeMoney));
    }

    /**
     * Goes to the route selection screen after player picks a race
     */
    public void goToRouteSelect() {
        getGameApplication().goToRouteSelect();
    }

    /**
     * Goes back to the main screen
     */
    public void goBack() {
        getGameApplication().goToMain();
    }
}
