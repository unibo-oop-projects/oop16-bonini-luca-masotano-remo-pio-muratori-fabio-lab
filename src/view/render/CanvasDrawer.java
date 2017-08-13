package view.render;

import javafx.geometry.HPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import model.MovableEntity;
import view.GameViewImpl;
import view.MainGUI;

public class CanvasDrawer implements Runnable {

    private Canvas c;
    private boolean running = true;
    private static final int SLEEP = 1000 / 60;

    public CanvasDrawer(final Canvas c) {
        this.c = c;
    }

    @Override
    public void run() {
        int fpsCount = 0;
        long time = System.currentTimeMillis();
        GraphicsContext gc = c.getGraphicsContext2D();
        double scale = MainGUI.get().getWidth() / 1600;
        while (running) {

            fpsCount++;

            gc.setFill(Color.AQUA);
            gc.fillRect(0, 0, c.getWidth(), c.getHeight());
            gc.setFill(Color.RED);

            for (MovableEntity elem : GameViewImpl.getObjects()) {
                gc.fillOval(elem.getHitbox().getX() * scale, c.getHeight() - elem.getHitbox().getY() * scale, elem.getHitbox().getRadius() * scale, elem.getHitbox().getRadius() * scale);
            }

            try {

                Thread.sleep(SLEEP);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (System.currentTimeMillis() - time > 1000) {
                System.out.println("True FPS:" + fpsCount);
                fpsCount = 0;
                time = System.currentTimeMillis();
            }
        }


    }

    public void startRendering() {
        running = true;
    }

    public void stopRendering() {
        running = false;
    }
}
