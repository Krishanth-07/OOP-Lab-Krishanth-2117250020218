package exp15;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;

public class exp15 {

    // Launcher: lets the program run in Eclipse without extra VM arguments
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }

    public static class App extends Application {

        private static final int MAX_POINTS = 20;

        private final XYChart.Series<Number, Number> cpuSeries = new XYChart.Series<>();
        private final XYChart.Series<Number, Number> memorySeries = new XYChart.Series<>();
        private final NumberAxis xAxis = new NumberAxis(1, MAX_POINTS, 1);
        private final Label statusLabel = new Label("Status: Stopped");
        private final OperatingSystemMXBean os =
                (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
        private Timeline timeline;

        private int time = 0;
        private double lastCpu = 0, lastMemory = 0;
        private boolean failNext = false;

        @Override
        public void start(Stage stage) {
            Label header = new Label("Name: Krishanth R    Register Number: 2117250020218");

            // Chart setup
            xAxis.setAutoRanging(false);
            xAxis.setLabel("Time (s)");
            NumberAxis yAxis = new NumberAxis(0, 100, 10);
            yAxis.setLabel("Usage (%)");

            LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);
            chart.setTitle("Real-Time System Monitor");
            chart.setAnimated(false);              // smooth updates for long runs
            cpuSeries.setName("CPU Usage (%)");
            memorySeries.setName("Memory Usage (%)");
            chart.getData().add(cpuSeries);
            chart.getData().add(memorySeries);

            // One Timeline only, created once -> no duplicates on rapid clicks
            timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> addPoint()));
            timeline.setCycleCount(Animation.INDEFINITE);

            // Buttons
            Button startButton = new Button("Start");
            Button pauseButton = new Button("Pause");
            Button stopButton = new Button("Stop");
            Button failButton = new Button("Simulate Failure");

            startButton.setOnAction(e -> {
                timeline.play();
                updateStatus("Running");
            });

            pauseButton.setOnAction(e -> {
                if (timeline.getStatus() == Animation.Status.RUNNING) {
                    timeline.pause();
                    updateStatus("Paused");
                }
            });

            stopButton.setOnAction(e -> {
                timeline.stop();
                cpuSeries.getData().clear();
                memorySeries.getData().clear();
                time = 0;
                lastCpu = 0;
                lastMemory = 0;
                xAxis.setLowerBound(1);
                xAxis.setUpperBound(MAX_POINTS);
                updateStatus("Stopped");
            });

            failButton.setOnAction(e -> failNext = true);

            HBox buttons = new HBox(10, startButton, pauseButton, stopButton, failButton);
            VBox root = new VBox(10, header, chart, buttons, statusLabel);
            root.setStyle("-fx-padding: 15;");

            stage.setTitle("Krishanth R 2117250020218");
            stage.setScene(new Scene(root, 750, 520));
            stage.show();
        }

        // Real-time data source: this computer's CPU and memory usage
        private double readCpu() throws Exception {
            if (failNext) {
                throw new Exception("Data source not responding");
            }
            double load = os.getCpuLoad();          // 0.0 to 1.0, negative if unavailable
            if (load < 0) {
                throw new Exception("CPU load unavailable");
            }
            return Math.round(load * 1000) / 10.0;  // percent, 1 decimal
        }

        private double readMemory() throws Exception {
            if (failNext) {
                throw new Exception("Data source not responding");
            }
            double total = os.getTotalMemorySize();
            double free = os.getFreeMemorySize();
            return Math.round((total - free) / total * 1000) / 10.0;
        }

        // Called by the Timeline every second
        private void addPoint() {
            try {
                lastCpu = readCpu();
                lastMemory = readMemory();
            } catch (Exception ex) {
                timeline.stop();
                failNext = false;
                statusLabel.setText("Error: Unable to retrieve data.");
                return;
            }

            time++;
            cpuSeries.getData().add(new XYChart.Data<>(time, lastCpu));
            memorySeries.getData().add(new XYChart.Data<>(time, lastMemory));

            // Keep only the latest 20 points and scroll the x-axis
            if (cpuSeries.getData().size() > MAX_POINTS) {
                cpuSeries.getData().remove(0);
                memorySeries.getData().remove(0);
                xAxis.setLowerBound(time - MAX_POINTS + 1);
                xAxis.setUpperBound(time);
            }

            updateStatus("Running");
        }

        private void updateStatus(String state) {
            statusLabel.setText("Status: " + state + "  |  Points: " + time
                    + "  |  CPU: " + lastCpu + " %  |  Memory: " + lastMemory + " %");
        }
    }
}