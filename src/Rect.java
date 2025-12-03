public class Rect {
    private Point ul, br;

    private Rect(Point ul, Point br) {
        this.ul = ul;
        this.br = br;
    }

    static Rect getRect(Point ull, int w, int h) {
        Point br = Point.getPoint(ull.x + w, ull.y - h);
        return new Rect(ull, br);
    }

    static Rect getContainingRect(Point[] arr) {
        int minX = arr[0].x;
        int maxX = arr[0].x;
        int minY = arr[0].y;
        int maxY = arr[0].y;

        // Iterate through the rest to find boundaries
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].x < minX) minX = arr[i].x;
            if (arr[i].x > maxX) maxX = arr[i].x;
            if (arr[i].y < minY) minY = arr[i].y;
            if (arr[i].y > maxY) maxY = arr[i].y;
        }

        // Upper-Left is (min X, max Y)
        Point ul = Point.getPoint(minX, maxY);
        // Bottom-Right is (max X, min Y)
        Point br = Point.getPoint(maxX, minY);

        return new Rect(ul, br);
    }

    void showInfo() {

        //System.out.println("Upper left: " + ul);
        //System.out.println("Bottom-right: " + br);
        //System.out.println("Width: " + width + " " + " Height: " + height);

        System.out.print("UL=(" + ul.x + "," + ul.y+ ")");
        System.out.print("BR=(" + br.x + "," + br.y+ ")");
        System.out.println();
    }
}
