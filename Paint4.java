package enshu11;

import javax.swing.*;
import java.awt.*;

public class Paint4 extends JFrame {
    JButton undoBtn;

    JButton clearBtn;
    JButton endBtn;
    ButtonGroup cb;

    ButtonGroup bg;
    JRadioButton r1, r2, r3, r4, r5, r6, r7;

    public static void main(String[] args) {
        Paint4 p = new Paint4();
        PaintCanvas canvas;

        // コマンドライン引数で読み込むファイル名を受け取る
        String fname = null;

        if (args.length == 1) {
            fname = args[0];
        }

        p.setTitle("Paint4");

        // 描画キャンバスを作成
        canvas = new PaintCanvas(p, fname);
        canvas.setBackground(Color.WHITE);

        // 縦方向のツールバーを作成
        JToolBar toolBar = new JToolBar(JToolBar.VERTICAL);
        toolBar.setFloatable(false);

        // 図形選択用のラジオボタン
        p.r1 = new JRadioButton("丸", true);
        p.r2 = new JRadioButton("円");
        p.r3 = new JRadioButton("四角");
        p.r4 = new JRadioButton("線");
        p.r5 = new JRadioButton("赤");
        p.r6 = new JRadioButton("青");
        p.r7 = new JRadioButton( "折れ線");

        
        p.cb = new ButtonGroup();
        p.cb.add(p.r5);
        p.cb.add(p.r6);
        // ラジオボタンをグループ化
        p.bg = new ButtonGroup();
        p.bg.add(p.r1);
        p.bg.add(p.r2);
        p.bg.add(p.r3);
        p.bg.add(p.r4);
        p.bg.add(p.r7);

        // 操作用ボタン
        p.undoBtn = new JButton("一つ戻る");
        p.clearBtn = new JButton("消去");
        p.endBtn = new JButton("終了");

        // ボタンのイベント処理をPaintCanvasに登録
        p.undoBtn.addActionListener(canvas);
        p.clearBtn.addActionListener(canvas);
        p.endBtn.addActionListener(canvas);

        // ツールバーに部品を追加
        toolBar.add(p.r1);
        toolBar.add(p.r2);
        toolBar.add(p.r3);
        toolBar.add(p.r4);
        toolBar.add(p.r7);

        toolBar.add(p.r5);
        toolBar.add(p.r6);

        toolBar.addSeparator(new Dimension(0, 200));
        
        toolBar.add(p.undoBtn);
        toolBar.add(p.clearBtn);
        toolBar.add(p.endBtn);

        // ウィンドウにツールバーとキャンバスを追加
        p.getContentPane().add(toolBar, BorderLayout.EAST);
        p.getContentPane().add(canvas, BorderLayout.CENTER);

        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p.setSize(900, 600);
        p.setLocationRelativeTo(null);
        p.setVisible(true);
    }
}