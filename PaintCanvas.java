package enshu11;

import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.io.*;

// 描画キャンバス
public class PaintCanvas extends JPanel
        implements MouseListener, MouseMotionListener, ActionListener {

    // 現在描画中の図形
    Figure obj = null;

    double x, y;

    // Paint4オブジェクトへの参照
    Paint4 p4;

    // 描画するすべての図形を管理する
    ArrayList<Figure> objList;

    /*
     * 0：何もしていない
     * 1：丸を描画中
     * 2：円、四角、線を描画中
     */
    int mode = 0;

    PaintCanvas(Paint4 p, String fname) {
        this.p4 = p;

        objList = new ArrayList<Figure>();

        addMouseListener(this);
        addMouseMotionListener(this);

        // ファイル名が指定されている場合は図形データを読み込む
        if (fname != null) {
            load(fname);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Point2D point = e.getPoint();

        x = point.getX();
        y = point.getY();

        if (p4.r1.isSelected()) {
            // 丸
            mode = 1;
            obj = new Dot();

        } else if (p4.r2.isSelected()) {
            // 円
            mode = 2;
            obj = new Circle();

        } else if (p4.r3.isSelected()) {
            // 四角
            mode = 2;
            obj = new Rect();

        } else if (p4.r4.isSelected()) {
            // 線
            mode = 2;
            obj = new Line();
        } else if (p4.r7.isSelected()) {
            // 折れ線
            mode = 2;
            obj = new Polyline();
        }


        if (obj != null) {
            obj.moveto(x, y);
            if (p4.r5.isSelected()) {
        obj.color = Color.RED;
    } else if (p4.r6.isSelected()) {
        obj.color = Color.BLUE;
    }
        }

        repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        Point2D point = e.getPoint();

        x = point.getX();
        y = point.getY();

        if (mode == 1) {
            obj.moveto(x, y);

        } else if (mode == 2) {
            // 幅と高さを設定
            obj.setWH(x - obj.x, y - obj.y);
        }

        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Point2D point = e.getPoint();

        x = point.getX();
        y = point.getY();

        if (mode == 1) {
            obj.moveto(x, y);

        } else if (mode == 2) {
            obj.setWH(x - obj.x, y - obj.y);
        }

        // 完成した図形をリストへ追加
        if (mode >= 1) {
            
            objList.add(obj);
            obj = null;
        }

        mode = 0;
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == p4.undoBtn) {
            if (!objList.isEmpty()) {
                objList.remove(objList.size() - 1);
                repaint();
            }
        }
        // 終了ボタン
        if (e.getSource() == p4.endBtn) {
            save("paint.dat");
            System.exit(0);

        // 消去ボタン
        } else if (e.getSource() == p4.clearBtn) {
            objList.clear();
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // 保存されている図形をすべて描画
        for (int i = 0; i < objList.size(); i++) {
            Figure f = objList.get(i);
            f.paint(g2);
        }

        // 現在作成中の図形も描画
        if (obj != null && mode > 1) {
            obj.paint(g2);
        }
    }

    /**
     * 図形のリストをファイルへ保存する。
     *
     * @param fname 保存先のファイル名
     */
    public void save(String fname) {
        try {
            FileOutputStream fos = new FileOutputStream(fname);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(objList);

            oos.close();
            fos.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * ファイルから図形のリストを読み込む。
     *
     * @param fname 読み込むファイル名
     */
    @SuppressWarnings("unchecked")
    public void load(String fname) {
        try {
            FileInputStream fis = new FileInputStream(fname);
            ObjectInputStream ois = new ObjectInputStream(fis);

            objList = (ArrayList<Figure>) ois.readObject();

            ois.close();
            fis.close();

        } catch (IOException e) {
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        // 読み込んだ図形を再描画
        repaint();
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }
}