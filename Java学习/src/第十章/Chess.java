package 第十章;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Chess extends JFrame {
    // 构造函数  初始化整个窗口界面
    public Chess() {
        setTitle("围棋对弈");
        setSize(570, 650);    // 窗口宽和高尺寸
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   //  关闭窗口退出程序
        setLocationRelativeTo(null);  //  设置窗口居中显示
        JLabel tipLabel = new JLabel("左击下子，双击棋子吃子，右击棋子悔子", SwingConstants.CENTER);  //  定义标签 文本居中显示
        tipLabel.setBackground(Color.YELLOW); // 设置标签背景是黄色
        tipLabel.setOpaque(true);   // 标签本身不透明  才能显示背景
        add(tipLabel, BorderLayout.NORTH);   // 边界布局  上北

        ChessPad chessPad = new ChessPad();   // 创建一个自定义的棋盘
        add(chessPad, BorderLayout.CENTER);  // 棋盘边界布局在中间
    }

    public static void main(String[] args) {
        Chess go = new Chess();   // 创建整个窗口对象
        go.setVisible(true);   // 设置窗口可见 界面显示
    }


    // 棋盘类   继承JPanel 绘图功能   实现监听
    class ChessPad extends JPanel implements ActionListener {
        private final int CELL_SIZE = 30;   // final  常量    每个棋盘格子的像素大小
        private final int BOARD_SIZE = 19;  //  19路棋盘
        private final int TOP_OFFSET = 40;  //  棋盘网格的向上的偏移量，留出上方按钮和文本的空间

        private JButton btnRestart;    // 组件按钮  重新开局
        private JTextField txtTip;     // 提示文本框：轮到哪边下棋
        private boolean isBlackTurn = true;   //  布尔标记：true代表轮到黑棋下棋

        // 棋盘面板的构造方法： 初始化按钮、文本框和鼠标监听
        public ChessPad() {
            setLayout(null);   //  棋盘面板 绝对布局 使用坐标位置  布局管理器为null
            setBackground(new Color(255, 204, 204));  // 棋盘面板是粉色

            btnRestart = new JButton("重新开局");    // 按钮创建   对象实例化  实例化之后加属性
            btnRestart.setBounds(20, 10, 100, 25);   //  设置按钮的作为位置和大小
            btnRestart.addActionListener(this);   // 给按钮添加点击事件监听器  this 就表示当前的ChessPad对象
            add(btnRestart);   // 将按钮添加进棋盘面板

            txtTip = new JTextField("请黑棋下子");    // 创建提示文本框 初始化文字
            txtTip.setBounds(130, 10, 110, 25);  // 设置文本框位置和尺寸
            txtTip.setEditable(false);  // 文本框不可编辑
            add(txtTip);  //  添加文本框置棋盘面板

            // 给棋盘面板添加鼠标监听器，监听棋盘空白处鼠标按下事件
            addMouseListener(new MouseAdapter() {
                @Override
                //  MouseEvent e 鼠标事件对象  可直接保存点击的坐标和按键信息
                public void mousePressed(MouseEvent e) {
                    //  判断鼠标点击y坐标小于顶部偏移量，点击到该区域 直接返回return
                    if (e.getY() < TOP_OFFSET) {
                        return;
                    }
                    // 只响应单击！！过滤双击，防止双击棋子的时候额外落子   e.getClickCount()鼠标点击次数
                    if(e.getClickCount()>1){
                        return;
                    }
                    //  e.getModifiersEx()获取到鼠标点击的按键掩码   MouseEvent.BUTTON1_DOWN_MASK 鼠标左键
                    //  判断是否按了左键
                    if ((e.getModifiersEx() & MouseEvent.BUTTON1_DOWN_MASK) != 0) {
                        // 获取按下鼠标的 X  与  Y  坐标  换算成网格的行 列  编号
                        int gridX = (int) Math.round(e.getX() / (double) CELL_SIZE);
                        int gridY = (int) Math.round((e.getY() - TOP_OFFSET) / (double) CELL_SIZE);
                        // 边界校验 行列编号要在0-19之间
                        if (gridX >= 0 && gridX < BOARD_SIZE && gridY >= 0 && gridY < BOARD_SIZE) {
                            JPanel chess;  //  声明棋子的组件变量
                            if (isBlackTurn) {  // 如果是黑色
                                chess = new ChessPoint_black(ChessPad.this);  // 调用黑色棋子对象
                                txtTip.setText("请白棋下子"); // 修改文本框
                            } else {
                                chess = new ChessPoint_white(ChessPad.this);  // 反之调用白色棋子对象
                                txtTip.setText("请黑棋下子"); //  修改文本框
                            }
                            //  通过网格的行列编号，去计算棋子的横纵坐标
                            //  计算棋子x像素：网格编号*格子大小-半格，让棋子中心对准网格交叉点
                            int px = gridX * CELL_SIZE - CELL_SIZE / 2;
                            //  计算棋子y像素：网格编号*格子大小-半格，+顶部偏移量
                            int py = gridY * CELL_SIZE - CELL_SIZE / 2 + TOP_OFFSET;
                            //  设置棋子的坐标以及大小
                            chess.setBounds(px, py, CELL_SIZE, CELL_SIZE);
                            add(chess);  // 添加棋子
                            repaint();   // 重新绘制面板 刷新界面
                            isBlackTurn = !isBlackTurn;  // 黑白互换
                        }
                    }
                }
            });
        }

        @Override
        // 专门绘制棋盘底盘  就是网格 星位点
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);  // super重写方法  会自动绘制背景，不会覆盖添加的棋子组
            g.setColor(Color.BLACK);  // 用黑色画笔绘制
            //绘制横线 绘制0-18  条线段  横坐标是0到18*格子像素大小
            for (int i = 0; i < BOARD_SIZE; i++) {
                g.drawLine(0, i * CELL_SIZE + TOP_OFFSET,
                        (BOARD_SIZE - 1) * CELL_SIZE, i * CELL_SIZE + TOP_OFFSET);
            }
            //绘制横线 绘制0-18  条线段  横坐标是0到18*格子像素大小
            for (int i = 0; i < BOARD_SIZE; i++) {
                g.drawLine(i * CELL_SIZE, TOP_OFFSET,
                        i * CELL_SIZE, (BOARD_SIZE - 1) * CELL_SIZE + TOP_OFFSET);
            }
            // 绘制星位点  5个小黑点 starPos确定行列编号
            int[][] starPos = {{3, 3}, {3, 15}, {15, 3}, {15, 15}, {9, 9}};
            // 循环绘制五个小黑点
            for (int[] pos : starPos) {   // 直接获取starPos里面的元素
                int sx = pos[0] * CELL_SIZE;   // pos[0]里面小数组的第一个元素
                int sy = pos[1] * CELL_SIZE + TOP_OFFSET;
                //  fillOval 坐标+大小
                g.fillOval(sx - 4, sy - 4, 8, 8);
            }
        }

        @Override
        // 判断事件来源是按钮  ActionEvent
        public void actionPerformed(ActionEvent e) {
            //  判断事件来源是按钮 是重新开始按钮
            if (e.getSource() == btnRestart) {
                removeAll();  //  移除棋盘上所有的组件   棋子  按钮  文本框
                //  移除后重新绘制按钮
                btnRestart = new JButton("重新开局");
                btnRestart.setBounds(20, 10, 100, 25);
                btnRestart.addActionListener(this);
                add(btnRestart);
                //  移除后重新绘制文本框
                txtTip = new JTextField("请黑棋下子");
                txtTip.setBounds(130, 10, 110, 25);
                txtTip.setEditable(false);
                add(txtTip);
                // 重新定义黑棋先手
                isBlackTurn = true;
                repaint();//  刷新界面
            }
        }

        // 吃子功能  删除棋子功能
        public void removeChess(JPanel chess) {
            remove(chess);
            repaint();
        }

        //  悔棋功能
        public void revertTurn() {
            isBlackTurn = !isBlackTurn;
            if (isBlackTurn) {
                txtTip.setText("请黑棋下子");
            } else {
                txtTip.setText("请白棋下子");
            }
        }
    }

    // 黑棋类  棋子是独立组别
    class ChessPoint_black extends JPanel {
        private ChessPad pad;  //  引入棋盘面板
        //  构造方法   有参数  需要在棋盘上构造
        public ChessPoint_black(ChessPad pad) {
            this.pad = pad;  // 接收棋盘对象赋值给成员变量
            //关键：不要setOpaque(false)，改成完全接收鼠标，背景和棋盘同色  看不到棋子背景保证视觉上看不到方框
            setBackground(new Color(255,204,204));
            addMouseListener(new MouseAdapter() {
                @Override
                // 给棋子组件添加鼠标监听器，只在棋子范围内响应鼠标
                public void mousePressed(MouseEvent e) {
                    //双击棋子：吃子
                    if (e.getClickCount() == 2) {
                        pad.removeChess(ChessPoint_black.this);
                    }
                    //右键：悔子  判断是否是鼠标右键
                    else if ((e.getModifiersEx() & MouseEvent.BUTTON3_DOWN_MASK) != 0) {
                        pad.removeChess(ChessPoint_black.this);
                        pad.revertTurn();
                    }
                }
            });
        }
        @Override
        // 重新绘制棋子圆形
        public void paint(Graphics g) {
            super.paint(g);   //  执行父类绘制
            g.setColor(Color.BLACK);
            // 绘制棋子的形状和大小位置
            g.fillOval(2, 2, getWidth() - 4, getHeight() - 4);
        }
    }

    // 白棋类
    class ChessPoint_white extends JPanel {
        private ChessPad pad;
        public ChessPoint_white(ChessPad pad) {
            this.pad = pad;
            setBackground(new Color(255,204,204));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        pad.removeChess(ChessPoint_white.this);
                    } else if ((e.getModifiersEx() & MouseEvent.BUTTON3_DOWN_MASK) != 0) {
                        pad.removeChess(ChessPoint_white.this);
                        pad.revertTurn();
                    }
                }
            });
        }
        @Override
        public void paint(Graphics g) {
            super.paint(g);
            g.setColor(Color.WHITE);
            g.fillOval(2, 2, getWidth() - 4, getHeight() - 4);
            g.setColor(Color.GRAY);
            g.drawOval(2, 2, getWidth() - 4, getHeight() - 4);
        }
    }
}

