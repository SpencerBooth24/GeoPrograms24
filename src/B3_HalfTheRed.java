public class B3_HalfTheRed extends World {
    public int red;
    public int blue;
    public int green;



    public int dinosaur;
    public void go() {
        plane.loadBackGround("pumpkin.png");
        plane.hideBackGround();

//todo: make the filter cover the whole picture
        for (int y = 1; y < 1000; y = y + 1) {
            for (int x = 1; x < 1000; x = x + 1) {
                plane.teleport(x, y);
                plane.getBackGroundHeight();
                plane.getBackGroundWidth();

            //   plane.teleport(x/2, y/2);
            //   plane.setPixelColor(red, green, blue);
            //   plane.teleport(x/2, y/2+1);
            //   plane.setPixelColor(red, green, blue);
            //   plane.teleport(x/2+1, y/2);
            //   plane.setPixelColor(red, green, blue);
            //   plane.teleport(x/2+1, y/2+1);
            //   plane.setPixelColor(red, green, blue);

                red = plane.howMuchRed();
                green = plane.howMuchGreen();
                blue = plane.howMuchBlue();


                if (y > 0 && x > 0) {

                    if (red <=240 && red > 200 && 135 > green && green > 87 && 22 < blue && blue < 48) {
                        plane.setPixelColor(255, 0, 0);

                    } else {
                        plane.setPixelColor(red, green, blue);
                    }
                }
            }
        }
      //  plane.teleport(500,400);
      // dinosaur=plane.random(0,2);
       // = assignment aka giving a value to a variable ex: int c=0
        // == question asking if this value is the same as another value ex: if (x==2)
       // if (dinosaur==0){
        //    plane.house(100);
       // } else {
        //    plane.pausetime=0;
        //    plane.circle(100);

    }
}

