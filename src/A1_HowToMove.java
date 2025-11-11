public class A1_HowToMove extends World {

    int Width;
    int redColor;
    int greenColor;
    int blueColor;

    public void go() {

        System.out.println("This message will be printed to the window below.");
        sqr(plane.random(1,1000));
    }
//parameters are special variables the are created inside variables of methods and only exist inside that method


    //this is a method to make a square
public void sqr(int size){
    width=4;
    redColor=plane.random(0,255);
    blueColor=plane.random(0,255);
    greenColor=plane.random(0,255);
    plane.pausetime =3;
    plane.trailWidth = width;
    plane.startingAngle(0);
    plane.isTrail = true;
    plane.setColor(redColor,greenColor,blueColor);
    plane.move(size);
    plane.startingAngle(90);
    plane.trailWidth = width;
    plane.setColor(redColor,greenColor,blueColor);
    plane.move(size);
    plane.startingAngle(180);
    plane.trailWidth = width;
    plane.setColor(redColor,greenColor,blueColor);
    plane.move(size);
    plane.startingAngle(270);
    plane.trailWidth = width;
    plane.setColor(redColor,greenColor,blueColor);
    plane.move(size);
    tri(plane.random(1,1000));

}
//todo: make a method that makes a triangle
    public void tri(int size){
        plane.isTrail=true;
        plane.trailWidth=width;
        plane.setColor(redColor,greenColor,blueColor);
        plane.turn(-30);
        plane.move(size);
        plane.turn(-120);
        plane.move(size);
        plane.turn(-120);
        plane.move(size);

    }
}

