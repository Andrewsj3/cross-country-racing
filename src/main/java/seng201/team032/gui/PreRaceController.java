package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team032.models.Race;

import java.util.ArrayList;
import java.util.List;

public class PreRaceController extends WindowController {
    private static final int NUM_RACES = 6;
    private ArrayList<Race> races;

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
    private final List<Label> names = List.of(labelName1, labelName2, labelName3, labelName4, labelName5, labelName6);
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
    private final List<Label> distances = List.of(labelDistance1, labelDistance2, labelDistance3, labelDistance4,
            labelDistance5, labelDistance6);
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
    private final List<Label> opponents = List.of(labelOpponents1, labelOpponents2, labelOpponents3, labelOpponents4,
            labelOpponents5, labelOpponents6);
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
    private final List<Label> prizes = List.of(labelPrize1, labelPrize2, labelPrize3, labelPrize4, labelPrize5,
            labelPrize6);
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
    private final List<Label> routes = List.of(labelRoutes1, labelRoutes2, labelRoutes3, labelRoutes4, labelRoutes5,
            labelRoutes6);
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
    private final List<Button> buttons = List.of(buttonSelect1, buttonSelect2, buttonSelect3, buttonSelect4,
            buttonSelect5, buttonSelect6);

    /**
     * {@inheritDoc}
     */
//    @Override
//    public void init() {
//        System.out.println("hi from race");
//        for (int i = 0; i < NUM_RACES; ++i) {
//            Race r = races.get(i);
//            names.get(i).setText(r.getName());
//            distances.get(i).setText("Distance: " + r.getDuration());
//            opponents.get(i).setText("Opponents: " + r.getEntries());
//            prizes.get(i).setText("Prize Money: $" + r.getPrizeMoney());
//            routes.get(i).setText("Available Routes: " + r.getRoutes().size());
//        }
//    }
}
