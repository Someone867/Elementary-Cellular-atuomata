public class Grid {
    private int[][] grid;
    private int[] sRule;
    private int[] bRule;

    public Grid(int x, int y, int[] a, int[] b) {
        grid = new int[x][y];
        sRule = a;
        bRule = b;
    }

    public int[][] getGrid() {
        return grid;
    }

    public void setGrid(int[][] grid) {
        this.grid = grid;
    }

    public void setRule(int[] s, int[] b) {
        sRule = s;
        bRule = b;
    }

    public void addPattern(int[][] p) {
        if (p.length <= grid.length && p[0].length <= grid[0].length) {
            for (int i = 0; i < p.length; i++) {
                for (int j = 0; j < p[i].length; j++) {
                    grid[i][j] = p[i][j];
                }
            }
        } else {
            System.out.println("Pattern is too large for the grid dimensions.");
        }
    }

    public void print() {
        for (int[] i : grid) {
            for (int j : i) {
                System.out.print((j == 1) ? "█" : "+");
            }
            System.out.println();
        }
    }

    private int countNeighbors(int i, int j) {
        int neighbors = 0;
        int[][] dirs = {{-1,1},{0,1},{1,1},{-1,0},{1,0},{-1,-1},{0,-1},{1,-1}};
        for (int[] d : dirs) {
            if (checkCell(i + d[0], j + d[1]) == 1) neighbors++;
        }
        return neighbors;
    }

    private int checkCell(int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length) return 0;
        return grid[i][j];
    }

    private boolean contains(int[] arr, int val) {
        for (int k : arr) if (k == val) return true;
        return false;
    }

    public void next() {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] newGrid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int neighbors = countNeighbors(i, j);
                if (grid[i][j] == 1) {
                    newGrid[i][j] = contains(sRule, neighbors) ? 1 : 0;
                } else {
                    newGrid[i][j] = contains(bRule, neighbors) ? 1 : 0;
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            System.arraycopy(newGrid[i], 0, grid[i], 0, cols);
        }
    }

    public void noise(int c) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                grid[i][j] = ((Math.random() * 100) < c) ? 1 : 0;
            }
        }
    }
}
