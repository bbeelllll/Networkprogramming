package enshu11;

import java.io.Serializable;

public class Coord implements Serializable {

    private static final long serialVersionUID = 1L;

    double x, y;

    Coord() {
        x = 0;
        y = 0;
    }

    // 現在位置から指定された量だけ移動する
    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    // 指定された座標へ移動する
    public void moveto(double x, double y) {
        this.x = x;
        this.y = y;
    }
}