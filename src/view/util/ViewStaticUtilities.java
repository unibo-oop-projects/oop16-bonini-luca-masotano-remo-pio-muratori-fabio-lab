package view.util;

import util.Pair;

public final class ViewStaticUtilities {
    private static final int STD_FPS_VALUE = 60;
    private static final Pair<Integer, Integer> STD_RESOLUTION_VALUE = new Pair<Integer, Integer>(800, 450);

    private static int selectedFPS = STD_FPS_VALUE;
    private static Pair<Integer, Integer> selectedResolution = STD_RESOLUTION_VALUE;

    private static boolean godMode;



    public static void setSelectedFPS(int value) {
        selectedFPS = value;
    }
    public static int getSelectedFPS() {
        return selectedFPS;
    }

    public static Pair<Integer, Integer> getStandardResolution() {
        return STD_RESOLUTION_VALUE;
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

