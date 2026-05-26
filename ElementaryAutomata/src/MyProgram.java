public class MyProgram {
    public static void main(String[] args) {
        //int[][] glider = {{0, 0, 0, 1}, {0, 1, 1, 0}, {0, 0, 1, 1}};
        Grid g = new Grid(200, 200, new int[]{3, 2}, new int[]{3});
        g.noise(10);
        // g.addPattern(glider);
        Draw window = new Draw(g.getGrid());
        while (true) {
            try {
                Thread.sleep(5);
                g.next();
                window.refresh();
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }
}
