package com.busyrev.simulation;
import com.busyrev.simulation.sim.*;
import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

import static org.fusesource.jansi.Ansi.Color.*;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        Simulation simulation = new SimulationImpl(14, 14);
    }
}