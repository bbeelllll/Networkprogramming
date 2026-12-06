package enshu11;

import java.awt.*;
import java.awt.geom.*;

public class Circle extends Figure {

    Ellipse2D f;

    @Override
    public void paint(Graphics2D g) {
        // ドラッグ開始地点から現在地点までの距離
        double size = Math.sqrt(w * w + h * h);

        // (x, y)を中心とする円を作成
        f = new Ellipse2D.Double(
                x - size,
                y - size,
                size * 2,
                size * 2
        );

        g.setStroke(
                new BasicStroke(
                        2.0f,
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND
                )
        );

        g.setPaint(color);
        g.draw(f);

        // 塗りつぶす場合
        // g.fill(f);
    }
}