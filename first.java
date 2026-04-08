class Box {
    double height;
    double width;
    double depth;
    double volume() {
        return height * width * depth;
    }
}
class BoxDemo4 {
    public static void main(String args[]) {
        Box b1 = new Box();
        Box b2 = new Box();
        b1.height = 10;
        b1.width = 10;
        b1.depth = 10;
        b2.height = 10;
        b2.width = 10;
        b2.depth = 1;
        System.out.println("Volume For Box1 Is: " + b1.volume());
        System.out.println("Volume For Box2 Is: " + b2.volume());
    }
}
hello i want to test merge
