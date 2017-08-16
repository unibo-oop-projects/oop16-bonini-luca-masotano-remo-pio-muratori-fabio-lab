package view.render;

import controller.ModelWrapper;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import view.GameViewImpl;
import view.MainGUI;

public class CanvasDrawer{

    private Canvas c;
    private boolean running = true;
    private static final int SLEEP = 1000 / 60;

    public CanvasDrawer(final Canvas c) {
        this.c = c;

        new AnimationTimer()
        {
            int fpsCount = 0;
            long time = System.currentTimeMillis();
            GraphicsContext gc = c.getGraphicsContext2D();
            double scale = MainGUI.get().getWidth() / 1600;

            public void handle(long currentNanoTime)
            {
                fpsCount++;

                gc.setFill(Color.AQUA);
                gc.fillRect(0, 0, c.getWidth(), c.getHeight());
                gc.setFill(Color.RED);

                for (ModelWrapper elem : GameViewImpl.getObjects()) {
                    gc.fillOval(
                            (elem.getX() - elem.getSprite()) * scale, 
                            (elem.getY() - elem.getSprite()) * scale, 
                            elem.getSprite() * scale, 
                            elem.getSprite() * scale);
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
        }.start();

    }


    public void startRendering() {
        running = true;
    }

    public void stopRendering() {
        running = false;
    }
}
