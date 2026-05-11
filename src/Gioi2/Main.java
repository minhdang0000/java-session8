package Gioi2;

public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);
        Rectangle[] rectangles = {r1,r2,r3};
        for (int i = 0; i < rectangles.length; i++) {
            System.out.println("Rectangle "+(i+1)+ " : "+rectangles[i]);
        }
        Rectangle maxRectangle = rectangles[0];

        for(int i = 0; i < rectangles.length; i++){
            if(rectangles[i].getArea() > maxRectangle.getArea()){
                maxRectangle = rectangles[i];
            }
        }
        System.out.println("Largest area = " + maxRectangle.getArea() +
                " (Rectangle: width=" + maxRectangle.getWidth() +
                ", height=" + maxRectangle.getHeight() + ")");
    }
}
