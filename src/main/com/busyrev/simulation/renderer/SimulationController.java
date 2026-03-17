package com.busyrev.simulation.renderer;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.event.ActionEvent;

public class SimulationController {

    // Поля ввода
    @FXML
    private TextField widthField;

    @FXML
    private TextField heightField;

    @FXML
    private TextField percentField;

    // Кнопки сущностей
    @FXML
    private Button grassButton;

    @FXML
    private Button rockButton;

    @FXML
    private Button treeButton;

    @FXML
    private Button wolfButton;

    @FXML
    private Button sheepButton;

    // Кнопки управления
    @FXML
    private Button startButton;

    @FXML
    private Button pauseButton;

    @FXML
    private Button nextButton;

    // Сетка для поля симуляции (если есть)
    @FXML
    private GridPane fieldGrid;

    // Метод, вызываемый автоматически после загрузки FXML
    @FXML
    public void initialize() {
        // Здесь можно настроить начальное состояние, например:
        // - задать значения по умолчанию
        // - добавить слушатели
        // - отключить кнопки, если нужно
        System.out.println("Controller initialized");
    }

    // Обработчики событий для кнопок сущностей
    @FXML
    private void handleGrassButton(ActionEvent event) {
        System.out.println("Grass selected");
        // Здесь можно установить режим добавления травы
    }

    @FXML
    private void handleRockButton(ActionEvent event) {
        System.out.println("Rock selected");
    }

    @FXML
    private void handleTreeButton(ActionEvent event) {
        System.out.println("Tree selected");
    }

    @FXML
    private void handleWolfButton(ActionEvent event) {
        System.out.println("Wolf selected");
    }

    @FXML
    private void handleCowButton(ActionEvent event) {
        System.out.println("Cow selected");
    }

    // Обработчики кнопок управления
    @FXML
    private void handleStart(ActionEvent event) {
        String widthText = widthField.getText();
        String heightText = heightField.getText();
        String percentText = percentField.getText();

        // Проверка и преобразование в числа
        try {
            int width = Integer.parseInt(widthText);
            int height = Integer.parseInt(heightText);
            int percent = Integer.parseInt(percentText);

            System.out.println("Start simulation with: " + width + "x" + height + ", percent=" + percent);
            // Здесь запуск симуляции
        } catch (NumberFormatException e) {
            System.out.println("Invalid input");
        }
    }

    @FXML
    private void handlePause(ActionEvent event) {
        System.out.println("Pause");
    }

    @FXML
    private void handleNext(ActionEvent event) {
        System.out.println("Next step");
    }
    public Button getStartButton() { return startButton; }
    public Button getPauseButton() { return pauseButton; }
    public Button getNextButton() { return nextButton; }
    public Button getGrassButton() { return grassButton; }
    public Button getRockButton() { return rockButton; }
    public Button getTreeButton() { return treeButton; }
    public Button getWolfButton() { return wolfButton; }
    public Button getSheepButton() { return sheepButton; }

}