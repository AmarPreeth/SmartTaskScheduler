package scheduler;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.animation.*;
import javafx.util.Duration;
import java.util.*;

public class MainApp extends Application {

    // ── Color Palette ──
    private static final String BG_DARK     = "#0D1117";
    private static final String BG_CARD     = "#161B22";
    private static final String BG_CARD2    = "#1C2128";
    private static final String ACCENT_GOLD = "#F0B429";
    private static final String ACCENT_TEAL = "#39D0D8";
    private static final String ACCENT_RED  = "#FF6B6B";
    private static final String TEXT_WHITE  = "#E6EDF3";
    private static final String TEXT_MUTED  = "#8B949E";

    private TabPane tabPane;

    @Override
    public void start(Stage stage) {
        stage.setTitle("⚡ Smart Task Scheduler — Greedy Algorithms");

        // Root layout
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + BG_DARK + ";");

        // Header
        root.setTop(buildHeader());

        // Tab Pane with 3 algorithms
        tabPane = new TabPane();
        tabPane.setStyle(
            "-fx-background-color: " + BG_DARK + ";" +
            "-fx-tab-min-height: 40px;"
        );
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Tab t1 = buildJobSequencingTab();
        Tab t2 = buildActivitySelectionTab();
        Tab t3 = buildHuffmanTab();

        tabPane.getTabs().addAll(t1, t2, t3);
        root.setCenter(tabPane);

        // Footer
        root.setBottom(buildFooter());

        Scene scene = new Scene(root, 950, 700);
        scene.getStylesheets().add("data:text/css," + getCSS());
        stage.setScene(scene);
        stage.setMinWidth(800);
        stage.setMinHeight(600);
        stage.show();
    }

    // ══════════════════════════════════════════════
    // HEADER
    // ══════════════════════════════════════════════
    private VBox buildHeader() {
        VBox header = new VBox(4);
        header.setPadding(new Insets(20, 30, 16, 30));
        header.setStyle("-fx-background-color: " + BG_CARD + ";" +
                        "-fx-border-color: " + ACCENT_GOLD + ";" +
                        "-fx-border-width: 0 0 2 0;");

        Label title = new Label("⚡ Smart Task Scheduler");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;" +
                       "-fx-text-fill: " + ACCENT_GOLD + ";" +
                       "-fx-font-family: 'Consolas';");

        Label subtitle = new Label(
            "Visualizing Greedy Algorithms  ·  Job Sequencing  ·  Activity Selection  ·  Huffman Coding"
        );
        subtitle.setStyle("-fx-font-size: 12px; -fx-text-fill: " + TEXT_MUTED + ";" +
                          "-fx-font-family: 'Consolas';");

        header.getChildren().addAll(title, subtitle);
        return header;
    }

    // ══════════════════════════════════════════════
    // TAB 1 — JOB SEQUENCING
    // ══════════════════════════════════════════════
    private Tab buildJobSequencingTab() {
        Tab tab = new Tab("📋  Job Sequencing");

        VBox content = new VBox(16);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: " + BG_DARK + ";");

        // Description card
        content.getChildren().add(infoCard(
            "Job Sequencing with Deadlines",
            "Greedy Strategy: Sort jobs by profit (descending). Assign each job to the latest available slot before its deadline.\n" +
            "Goal: Maximize total profit.   Time Complexity: O(n²)",
            ACCENT_GOLD
        ));

        // Input area
        Label inputLabel = styledLabel("Add Jobs (Name, Deadline, Profit):", TEXT_WHITE, 13);

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(8);

        TextField tfName     = styledField("Job Name  e.g. J1");
        TextField tfDeadline = styledField("Deadline  e.g. 2");
        TextField tfProfit   = styledField("Profit    e.g. 100");
        Button btnAdd        = accentButton("＋ Add Job", ACCENT_GOLD);

        grid.add(new Label("Name:"),     0, 0); grid.add(tfName,     1, 0);
        grid.add(new Label("Deadline:"), 0, 1); grid.add(tfDeadline, 1, 1);
        grid.add(new Label("Profit ₹:"), 0, 2); grid.add(tfProfit,   1, 2);
        grid.add(btnAdd,                 1, 3);
        styleGridLabels(grid);

        // Jobs list
        ListView<String> jobList = new ListView<>();
        jobList.setStyle(listStyle());
        jobList.setPrefHeight(120);

        List<GreedyAlgorithms.Job> jobs = new ArrayList<>();

        // Pre-load sample data
        String[][] samples = {{"J1","2","100"},{"J2","1","19"},{"J3","2","27"},{"J4","1","25"},{"J5","3","15"}};
        for (String[] s : samples) {
            jobs.add(new GreedyAlgorithms.Job(s[0], Integer.parseInt(s[1]), Integer.parseInt(s[2])));
            jobList.getItems().add(s[0] + "  |  Deadline: " + s[1] + "  |  Profit: ₹" + s[2]);
        }

        btnAdd.setOnAction(e -> {
            try {
                String name = tfName.getText().trim();
                int d = Integer.parseInt(tfDeadline.getText().trim());
                int p = Integer.parseInt(tfProfit.getText().trim());
                jobs.add(new GreedyAlgorithms.Job(name, d, p));
                jobList.getItems().add(name + "  |  Deadline: " + d + "  |  Profit: ₹" + p);
                tfName.clear(); tfDeadline.clear(); tfProfit.clear();
            } catch (Exception ex) {
                showAlert("Invalid input. Please enter correct values.");
            }
        });

        // Result area
        TextArea resultArea = styledTextArea();
        Button btnRun = accentButton("▶  Run Job Sequencing", ACCENT_GOLD);
        Button btnClear = ghostButton("✕  Clear");

        btnRun.setOnAction(e -> {
            if (jobs.isEmpty()) { showAlert("Please add jobs first."); return; }
            List<GreedyAlgorithms.Job> copy = new ArrayList<>();
            for (GreedyAlgorithms.Job j : jobs)
                copy.add(new GreedyAlgorithms.Job(j.name, j.deadline, j.profit));
            GreedyAlgorithms.JobResult result = GreedyAlgorithms.jobSequencing(copy);
            resultArea.setText(result.steps);
            animateTextArea(resultArea);
        });

        btnClear.setOnAction(e -> { jobs.clear(); jobList.getItems().clear(); resultArea.clear(); });

        HBox buttons = new HBox(10, btnRun, btnClear);

        content.getChildren().addAll(
            inputLabel, grid,
            styledLabel("Current Jobs:", TEXT_MUTED, 12), jobList,
            buttons,
            styledLabel("📊 Algorithm Steps & Result:", TEXT_WHITE, 13), resultArea
        );

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: " + BG_DARK + "; -fx-background: " + BG_DARK + ";");
        tab.setContent(scroll);
        return tab;
    }

    // ══════════════════════════════════════════════
    // TAB 2 — ACTIVITY SELECTION
    // ══════════════════════════════════════════════
    private Tab buildActivitySelectionTab() {
        Tab tab = new Tab("🗓️  Activity Selection");

        VBox content = new VBox(16);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: " + BG_DARK + ";");

        content.getChildren().add(infoCard(
            "Activity Selection Problem",
            "Greedy Strategy: Sort activities by finish time. Always pick the activity that ends earliest.\n" +
            "Goal: Select maximum non-overlapping activities.   Time Complexity: O(n log n)",
            ACCENT_TEAL
        ));

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(8);

        TextField tfName  = styledField("Activity  e.g. A1");
        TextField tfStart = styledField("Start Time  e.g. 1");
        TextField tfEnd   = styledField("End Time    e.g. 3");
        Button btnAdd     = accentButton("＋ Add Activity", ACCENT_TEAL);

        grid.add(new Label("Name:"),  0, 0); grid.add(tfName,  1, 0);
        grid.add(new Label("Start:"), 0, 1); grid.add(tfStart, 1, 1);
        grid.add(new Label("End:"),   0, 2); grid.add(tfEnd,   1, 2);
        grid.add(btnAdd,              1, 3);
        styleGridLabels(grid);

        ListView<String> actList = new ListView<>();
        actList.setStyle(listStyle());
        actList.setPrefHeight(120);

        List<GreedyAlgorithms.Activity> activities = new ArrayList<>();

        // Sample data
        Object[][] samples = {{"A1",1,3},{"A2",2,5},{"A3",4,7},{"A4",1,8},{"A5",5,9},{"A6",8,10}};
        for (Object[] s : samples) {
            activities.add(new GreedyAlgorithms.Activity((String)s[0], (int)s[1], (int)s[2]));
            actList.getItems().add(s[0] + "  |  [" + s[1] + " → " + s[2] + "]");
        }

        btnAdd.setOnAction(e -> {
            try {
                String name = tfName.getText().trim();
                int s = Integer.parseInt(tfStart.getText().trim());
                int en = Integer.parseInt(tfEnd.getText().trim());
                activities.add(new GreedyAlgorithms.Activity(name, s, en));
                actList.getItems().add(name + "  |  [" + s + " → " + en + "]");
                tfName.clear(); tfStart.clear(); tfEnd.clear();
            } catch (Exception ex) {
                showAlert("Invalid input.");
            }
        });

        TextArea resultArea = styledTextArea();
        Button btnRun   = accentButton("▶  Run Activity Selection", ACCENT_TEAL);
        Button btnClear = ghostButton("✕  Clear");

        btnRun.setOnAction(e -> {
            if (activities.isEmpty()) { showAlert("Please add activities first."); return; }
            List<GreedyAlgorithms.Activity> copy = new ArrayList<>();
            for (GreedyAlgorithms.Activity a : activities)
                copy.add(new GreedyAlgorithms.Activity(a.name, a.start, a.end));
            GreedyAlgorithms.ActivityResult result = GreedyAlgorithms.activitySelection(copy);
            resultArea.setText(result.steps);
            animateTextArea(resultArea);
        });

        btnClear.setOnAction(e -> { activities.clear(); actList.getItems().clear(); resultArea.clear(); });

        content.getChildren().addAll(
            styledLabel("Add Activities (Name, Start, End):", TEXT_WHITE, 13), grid,
            styledLabel("Current Activities:", TEXT_MUTED, 12), actList,
            new HBox(10, btnRun, btnClear),
            styledLabel("📊 Algorithm Steps & Result:", TEXT_WHITE, 13), resultArea
        );

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: " + BG_DARK + "; -fx-background: " + BG_DARK + ";");
        tab.setContent(scroll);
        return tab;
    }

    // ══════════════════════════════════════════════
    // TAB 3 — HUFFMAN CODING
    // ══════════════════════════════════════════════
    private Tab buildHuffmanTab() {
        Tab tab = new Tab("🔢  Huffman Coding");

        VBox content = new VBox(16);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: " + BG_DARK + ";");

        content.getChildren().add(infoCard(
            "Huffman Coding",
            "Greedy Strategy: Repeatedly merge two nodes with lowest frequency using a Min-Heap (Priority Queue).\n" +
            "Goal: Optimal prefix-free encoding to minimize total bits.   Time Complexity: O(n log n)",
            ACCENT_RED
        ));

        // Option 1: Text input
        Label opt1 = styledLabel("Option A — Enter text to encode:", TEXT_WHITE, 13);
        TextField tfText = styledField("Type any text here...");
        tfText.setPrefWidth(400);
        Button btnFromText = accentButton("▶  Encode Text", ACCENT_RED);

        // Option 2: Manual symbol input
        Label opt2 = styledLabel("Option B — Add symbols manually:", TEXT_WHITE, 13);
        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(8);
        TextField tfSym  = styledField("Symbol  e.g. A");
        TextField tfFreq = styledField("Frequency  e.g. 5");
        Button btnAdd    = accentButton("＋ Add Symbol", ACCENT_RED);
        grid.add(new Label("Symbol:"),    0, 0); grid.add(tfSym,  1, 0);
        grid.add(new Label("Frequency:"), 0, 1); grid.add(tfFreq, 1, 1);
        grid.add(btnAdd,                  1, 2);
        styleGridLabels(grid);

        ListView<String> symList = new ListView<>();
        symList.setStyle(listStyle());
        symList.setPrefHeight(100);

        Map<String, Integer> freqMap = new LinkedHashMap<>();

        // Pre-load samples
        Map<String, Integer> samples = new LinkedHashMap<>();
        samples.put("A", 5); samples.put("B", 9); samples.put("C", 12);
        samples.put("D", 13); samples.put("E", 16); samples.put("F", 45);
        freqMap.putAll(samples);
        for (Map.Entry<String, Integer> e : samples.entrySet())
            symList.getItems().add(e.getKey() + "  →  freq: " + e.getValue());

        btnAdd.setOnAction(e -> {
            try {
                String sym = tfSym.getText().trim();
                int freq = Integer.parseInt(tfFreq.getText().trim());
                freqMap.put(sym, freq);
                symList.getItems().add(sym + "  →  freq: " + freq);
                tfSym.clear(); tfFreq.clear();
            } catch (Exception ex) { showAlert("Invalid input."); }
        });

        btnFromText.setOnAction(e -> {
            String text = tfText.getText();
            if (text.isEmpty()) { showAlert("Enter some text."); return; }
            freqMap.clear(); symList.getItems().clear();
            for (char c : text.toCharArray())
                freqMap.merge(String.valueOf(c), 1, Integer::sum);
            for (Map.Entry<String, Integer> en : freqMap.entrySet())
                symList.getItems().add("'" + en.getKey() + "'  →  freq: " + en.getValue());
        });

        TextArea resultArea = styledTextArea();
        resultArea.setPrefHeight(220);
        Button btnRun   = accentButton("▶  Build Huffman Tree", ACCENT_RED);
        Button btnClear = ghostButton("✕  Clear");

        btnRun.setOnAction(e -> {
            if (freqMap.isEmpty()) { showAlert("Please add symbols first."); return; }
            GreedyAlgorithms.HuffmanResult result =
                GreedyAlgorithms.huffmanCoding(new LinkedHashMap<>(freqMap));
            resultArea.setText(result.steps);
            animateTextArea(resultArea);
        });

        btnClear.setOnAction(e -> { freqMap.clear(); symList.getItems().clear(); resultArea.clear(); });

        content.getChildren().addAll(
            opt1, new HBox(10, tfText, btnFromText),
            new Separator(),
            opt2, grid,
            styledLabel("Current Symbols:", TEXT_MUTED, 12), symList,
            new HBox(10, btnRun, btnClear),
            styledLabel("📊 Algorithm Steps & Result:", TEXT_WHITE, 13), resultArea
        );

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: " + BG_DARK + "; -fx-background: " + BG_DARK + ";");
        tab.setContent(scroll);
        return tab;
    }

    // ══════════════════════════════════════════════
    // FOOTER
    // ══════════════════════════════════════════════
    private HBox buildFooter() {
        HBox footer = new HBox();
        footer.setPadding(new Insets(8, 20, 8, 20));
        footer.setStyle("-fx-background-color: " + BG_CARD + ";" +
                        "-fx-border-color: #30363D; -fx-border-width: 1 0 0 0;");
        footer.setAlignment(Pos.CENTER_LEFT);

        Label lbl = new Label("Smart Task Scheduler  ·  Greedy Algorithms Visualizer  ·  DSA Mini Project");
        lbl.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11px; -fx-font-family: 'Consolas';");
        footer.getChildren().add(lbl);
        return footer;
    }

    // ══════════════════════════════════════════════
    // UI HELPERS
    // ══════════════════════════════════════════════
    private VBox infoCard(String title, String desc, String color) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(14));
        card.setStyle("-fx-background-color: " + BG_CARD2 + ";" +
                      "-fx-border-color: " + color + ";" +
                      "-fx-border-width: 0 0 0 4;" +
                      "-fx-background-radius: 4;" +
                      "-fx-border-radius: 4;");

        Label t = new Label(title);
        t.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: " + color + ";" +
                   "-fx-font-family: 'Consolas';");

        Label d = new Label(desc);
        d.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px; -fx-wrap-text: true;");
        d.setWrapText(true);

        card.getChildren().addAll(t, d);
        return card;
    }

    private TextField styledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle(
            "-fx-background-color: " + BG_CARD2 + ";" +
            "-fx-text-fill: " + TEXT_WHITE + ";" +
            "-fx-prompt-text-fill: " + TEXT_MUTED + ";" +
            "-fx-border-color: #30363D; -fx-border-radius: 4;" +
            "-fx-background-radius: 4; -fx-padding: 8 12;" +
            "-fx-font-family: 'Consolas'; -fx-font-size: 13px;"
        );
        tf.setPrefWidth(220);
        return tf;
    }

    private Button accentButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: #0D1117;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Consolas';" +
            "-fx-font-size: 13px;" +
            "-fx-padding: 9 20;" +
            "-fx-background-radius: 4;" +
            "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setOpacity(0.85));
        btn.setOnMouseExited(e -> btn.setOpacity(1.0));
        return btn;
    }

    private Button ghostButton(String text) {
        Button btn = new Button(text);
        btn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + TEXT_MUTED + ";" +
            "-fx-border-color: #30363D;" +
            "-fx-border-radius: 4;" +
            "-fx-font-family: 'Consolas';" +
            "-fx-font-size: 13px;" +
            "-fx-padding: 9 20;" +
            "-fx-cursor: hand;"
        );
        return btn;
    }

    private TextArea styledTextArea() {
        TextArea ta = new TextArea();
        ta.setEditable(false);
        ta.setPrefHeight(180);
        ta.setStyle(
            "-fx-control-inner-background: " + BG_CARD2 + ";" +
            "-fx-text-fill: #A8FF78;" +
            "-fx-font-family: 'Consolas';" +
            "-fx-font-size: 12px;" +
            "-fx-border-color: #30363D;" +
            "-fx-border-radius: 4;"
        );
        return ta;
    }

    private Label styledLabel(String text, String color, int size) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-text-fill: " + color + "; -fx-font-size: " + size + "px;" +
                     "-fx-font-family: 'Consolas';");
        return lbl;
    }

    private String listStyle() {
        return "-fx-background-color: " + BG_CARD2 + ";" +
               "-fx-border-color: #30363D;" +
               "-fx-control-inner-background: " + BG_CARD2 + ";" +
               "-fx-font-family: 'Consolas'; -fx-font-size: 12px;";
    }

    private void styleGridLabels(GridPane grid) {
        grid.getChildren().forEach(node -> {
            if (node instanceof Label) {
                ((Label) node).setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Consolas';");
            }
        });
    }

    private void animateTextArea(TextArea ta) {
        FadeTransition ft = new FadeTransition(Duration.millis(400), ta);
        ft.setFromValue(0.3);
        ft.setToValue(1.0);
        ft.play();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        alert.setHeaderText(null);
        alert.setTitle("Smart Task Scheduler");
        alert.showAndWait();
    }

    private String getCSS() {
        return
            ".tab-pane .tab {" +
            "  -fx-background-color: " + BG_CARD + ";" +
            "  -fx-padding: 8 16;" +
            "}" +
            ".tab-pane .tab .tab-label {" +
            "  -fx-text-fill: " + TEXT_MUTED + ";" +
            "  -fx-font-family: Consolas;" +
            "  -fx-font-size: 13px;" +
            "}" +
            ".tab-pane .tab:selected {" +
            "  -fx-background-color: " + BG_DARK + ";" +
            "}" +
            ".tab-pane .tab:selected .tab-label {" +
            "  -fx-text-fill: " + ACCENT_GOLD + ";" +
            "  -fx-font-weight: bold;" +
            "}" +
            ".tab-pane .tab-header-area .tab-header-background {" +
            "  -fx-background-color: " + BG_CARD + ";" +
            "}" +
            ".list-view .list-cell {" +
            "  -fx-background-color: " + BG_CARD2 + ";" +
            "  -fx-text-fill: " + TEXT_WHITE + ";" +
            "  -fx-font-family: Consolas;" +
            "  -fx-padding: 6 10;" +
            "}" +
            ".list-view .list-cell:selected {" +
            "  -fx-background-color: #21262D;" +
            "  -fx-text-fill: " + ACCENT_GOLD + ";" +
            "}" +
            ".separator .line {" +
            "  -fx-border-color: #30363D;" +
            "}" +
            ".scroll-pane > .viewport {" +
            "  -fx-background-color: " + BG_DARK + ";" +
            "}";
    }

    public static void main(String[] args) {
        launch(args);
    }
}
