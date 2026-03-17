package com.busyrev.simulation.renderer;
import com.busyrev.simulation.map.*;
import com.busyrev.simulation.entity.*;
import org.fusesource.jansi.Ansi;

import java.util.Map;
import java.util.HashMap;

public class ConsoleRenderer implements Renderer {
    private SimMap map;
    private Map<Class<? extends Entity>, String> defaultEntitySymbols;
    private Map<Entity, String> uniqueEntitySymbols;
    private Map<Position, Entity> entities;
    private int width;
    private int height;
    
    public ConsoleRenderer(SimMap map) {
        this.map = map;
        width = map.getWidth();
        height = map.getHeight();
    }
    
    private void defaultEntitySymbolsInit() {
        defaultEntitySymbols = new HashMap<>();
        defaultEntitySymbols.put(Grass.class, Ansi.ansi().fg(Ansi.Color.GREEN).a('^').reset().toString());
        defaultEntitySymbols.put(Rock.class, Ansi.ansi().fgRgb(128, 128, 128).a('*').reset().toString());
        defaultEntitySymbols.put(Tree.class, Ansi.ansi().fgRgb(139, 69, 19).a('░').reset().toString());
    }

    private void uniqueEntitySymbolsInit() {
        uniqueEntitySymbols = new HashMap<>();
        for (Entity entity : entities.values()) {
            if (entity instanceof Herbivore) {
                uniqueEntitySymbols.put(entity, Ansi.ansi()
                        .fgRgb((int) (Math.random() * 256), (int) (Math.random() * 256), (int) (Math.random() * 256))
                        .a('Y')
                        .reset()
                        .toString());
            }
            if (entity instanceof Predator) {
                uniqueEntitySymbols.put(entity, Ansi.ansi()
                        .fgRgb((int) (Math.random() * 256), (int) (Math.random() * 256), (int) (Math.random() * 256))
                        .a('W')
                        .reset()
                        .toString());
            }
        }
    }

    @Override
    public void displayMap() {
        entities = map.getEntityMap();
        defaultEntitySymbolsInit();
        uniqueEntitySymbolsInit();
        System.out.println();
        StringBuilder line = new StringBuilder();
        Ansi.ansi().fgRgb(55, 55, 55);
        for (int i = 0; i < height * 2 + 1; i++) {
            for (int j = 0; j < width + 1; j++) {
                if (i % 2 == 0) {
                    if (j < width) {
                        line.append(Ansi.ansi().fgRgb(55, 55, 55).a("+---").reset().toString());
                    } else {
                        line.append(Ansi.ansi().fgRgb(55, 55, 55).a('+').reset().toString());
                    }
                } else {
                    if (j < width) {
                        Entity entity = entities.get(new Position(j, i / 2));
                        line.append(getEntitySymbol(entity));
                    } else {
                        line.append(Ansi.ansi().fgRgb(55, 55, 55).a('|').reset().toString());
                    }
                }
            }
            System.out.println(line);
            line.setLength(0);
        }
    }

    private String getEntitySymbol(Entity entity) {
        if (entity != null) {
            if (entity instanceof Tree
                    || entity instanceof Grass
                    || entity instanceof Rock) {
                return Ansi.ansi().fgRgb(55, 55, 55).a("| ").reset() + defaultEntitySymbols.getOrDefault(entity.getClass(), "?") + " ";
            }
            if (entity instanceof Predator || entity instanceof Herbivore) {
                return Ansi.ansi().fgRgb(55, 55, 55).a("| ").reset() + uniqueEntitySymbols.get(entity) + " ";
            }
        } else {
            return Ansi.ansi().fgRgb(55, 55, 55).a("|   ").reset().toString();
        }
        return null;
    }
}
