package com.busyrev.simulation;
import com.busyrev.simulation.renderer.*;
import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.texture.Texture;
import de.codecentric.centerdevice.javafxsvg.SvgImageLoaderFactory;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

import java.io.IOException;

import static com.almasb.fxgl.dsl.FXGL.*;

public class Main extends GameApplication {

    private SimulationController controller;

    static {
        // Регистрируем поддержку SVG

        System.out.println(">>> SVG support installed");
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    protected void initSettings(GameSettings settings) {
        settings.setWidth(800);
        settings.setHeight(800);
        settings.setTitle("SIMULATION");
        settings.setIntroEnabled(false);
        // settings.setMenuEnabled(false); // удали, если нет такого метода
    }

    @Override
    protected void initUI() {
        System.out.println(">>> initUI started");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/simulation.fxml"));
            Parent root = loader.load();
            controller = loader.getController();

            if (controller != null) {
                setSvgOnButton(controller.getStartButton(), "play.png");
                setSvgOnButton(controller.getPauseButton(), "pause.png");
                setSvgOnButton(controller.getNextButton(), "next.png");
                setSvgOnButton(controller.getGrassButton(), "grass.png");
                setSvgOnButton(controller.getRockButton(), "rock.png");
                setSvgOnButton(controller.getTreeButton(), "tree.png");
                setSvgOnButton(controller.getWolfButton(), "wolf.png");
                setSvgOnButton(controller.getSheepButton(), "sheep.png");
            } else {System.out.println(1);}

            getGameScene().addUINode(root);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void setSvgOnButton(Button button, String svgFileName) {
        System.out.println(1);
        if (button == null) {
            System.out.println("Button is null for " + svgFileName);
            return;
        }
        System.out.println("Loading texture: " + svgFileName);
        Texture texture = getAssetLoader().loadTexture(svgFileName);
        if (texture == null) {
            System.err.println("Texture not found: " + svgFileName);
            return;
        }
        ImageView imageView = new ImageView(texture.getImage());
        imageView.setFitWidth(24);
        imageView.setFitHeight(24);
        button.setGraphic(imageView);
        System.out.println("Icon set for " + button.getId());
    }
}

//        Simulation simulation = new SimulationImpl(14, 14);