package view.util;

import javafx.animation.FadeTransition;
import javafx.scene.Node;
import javafx.util.Duration;
import util.Pair;
import view.MainGUI;

public final class ViewStaticUtilities {
    private static final int STD_FPS_VALUE = 60;
    private static final Pair<Integer, Integer> STD_RESOUTION_VALUE = new Pair<Integer, Integer>(800, 450);
    private static final int STD_TRANSITION_TIME = 300;

    private static int selectedFPS = STD_FPS_VALUE;
    private static Pair<Integer, Integer> selectedResolution = STD_RESOUTION_VALUE;

    private static boolean godMode = false;
    
    

    public static void setSelectedFPS(int value) {
        selectedFPS = value;
    }
    public static int getSelectedFPS() {
        return selectedFPS;
    }

    public static void setSelectedResolution(Pair<Integer, Integer> value) {
        selectedResolution = value;
    }
    public static Pair<Integer, Integer> getSelectedResolution() {
        return selectedResolution;
    }

    public static boolean getGodMode() {
        return godMode;
    }
    public static void setGodMode(boolean value) {
        godMode = value;
    }

}

