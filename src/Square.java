public class Square {
    private double side;

    public Square(double size) {
        this.side = size;
    }


    public Square() {
        this.side = 1.0;
    }

    @Override
    public String toString() {
        return "Square[" + side + "]";
    }

    public double getSide() {
        return side;
    }

    public double getArea() {
        return side * side;
    }

    public double getDiagonal() {
        return side * Math.sqrt(2.0);
    }

    public double getPerimeter() {
        return 4 * side;
    }

    public Square getDoubled() {
        return new Square(this.side * 2);
    }

    public static double getTotalArea(Square[] sqs) {
        double totalArea = 0;
        for(int i = 0; i < sqs.length; i++) {
            totalArea += sqs[i].getSide() * sqs[i].getSide();
        }
        return totalArea;
    }

    public static Square getMax(Square[] sqs) {
        double maxValue = sqs[0].getSide();
        Square res = sqs[0];
        for(int i = 0; i < sqs.length; i++) {
            if(sqs[i].getSide() > maxValue) {
                res = sqs[i];
            }
        }
        return  res;
    }
}
