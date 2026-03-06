import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class Main extends Applet {

    int x = 0;
    int y = 0;

    int dx = 1;
    int dy = 1;
    int ballWnH = 80;

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.blue);
        g.fillOval(x, y, ballWnH, ballWnH);
    }

    @Override
    public void start() {

        Thread thread = new Thread() {
            @Override
            public void run() {

                while (true) {
                    bounce();
                    repaint();
                    try {
                        Thread.sleep(5);
                    } catch (InterruptedException e) {
                        // TODO: handle exception
                    }
                    
                }
                
            }
        };

        thread.start();
    }

    private void bounce() {
        x += dx;
        y += dy;
        //y + dy;
        if (x + ballWnH >= this.size().width && dx > 0) {
            dx = -1;
        } else if (x <= 0 && dx < 0){
            dx = 1;
        }

        if (y + ballWnH >= this.size().height && dy > 0) {
            dy = -1;
        } else if (y <= 0 && dy < 0){
            dy = 1;
        }
    }
}