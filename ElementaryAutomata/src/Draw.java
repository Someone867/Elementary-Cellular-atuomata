import javax.swing.*;
import java.awt.*;

public class Draw {
    private GridPanel gridPanel;
    private JFrame frame;
    private final int[][] g; 

    public Draw(int[][] g) {
        frame = new JFrame("Conway's Game of Life");
        this.g = g;
        initializeGUI();
    }
    
    private void initializeGUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gridPanel = new GridPanel(g); 
        frame.add(gridPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    public void refresh() {
        gridPanel.repaint(); 
    }

    public static void createAndShowGUI(int[][] i) {
        // 1. Create the main application window (JFrame)
        JFrame frame = new JFrame("Grid of Squares");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. Create the custom panel where the drawing will occur
        GridPanel gridPanel = new GridPanel(i); // 10x10 grid, 30px squares
        
        // 3. Add the panel to the frame's content pane
        frame.getContentPane().add(gridPanel);

        // 4. Pack the frame to fit the preferred size of its components
        frame.pack();
        // Center the window on the screen
        frame.setLocationRelativeTo(null);
        // Make the window visible
        frame.setVisible(true);
    }
    
}

class GridPanel extends JPanel {
    private static final int WINDOW_SIZE = 375;
    final int[][] grid;
    private final int rows;
    private final int cols;
    private final int squareSize;

    public GridPanel(int[][] g) {
        this.grid = g;
        this.rows = g.length;
        this.cols = g[0].length;
        this.squareSize = WINDOW_SIZE / g.length;
        setPreferredSize(new Dimension(cols * squareSize + 1, rows * squareSize + 1));
        
    }
    public void update(){
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int x = j * squareSize;
                int y = i * squareSize;

                if (grid[i][j] == 1) {
                    g2d.setColor(Color.BLACK);
                    g2d.fillRect(x, y, squareSize, squareSize);
                }
                else {
                    g2d.setColor(Color.WHITE);
                }

                g2d.drawRect(x, y, squareSize, squareSize);
            }
        }
    }
}