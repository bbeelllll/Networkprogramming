package enshu11;

import java.awt.*;

public class Figure extends Coord {

    Color color;
    double w, h;

    Figure() {
        color = Color.BLACK;
    }

    // 描画処理用
    // 実際の処理は各サブクラスで上書きする
    public void paint(Graphics2D g) {
    }

    // 幅と高さを設定する
    public void setWH(double w, double h) {
        this.w = w;
        this.h = h;
    }
}