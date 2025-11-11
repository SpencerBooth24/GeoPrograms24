public class GradedPicture extends World {
    public int star;
    public int red;
    public int green;
    public int blue;

    //this is the go method, which does everything to my picture
    public void go() {

        plane.loadBackGround("Wade2.png");
        plane.hideBackGround();


//todo: center the picture
        for (int y = 1; y < 800; y++) {
            for (int x = 1; x < 640; x++) {
                plane.teleport(x, y);
                red = plane.howMuchRed();
                green = plane.howMuchGreen();
                blue = plane.howMuchBlue();
                plane.teleport(x + 175, y);
                plane.setPixelColor(red, green, blue);
                //todo: make the picture look like night
                if (y > 0 && y < 801 && x > 0 && x < 641) {
                    plane.setPixelColor(red / 3, green / 3, blue);
                } else {
                    plane.setPixelColor(0, 0, 0);
                }
            }
        }
        drawstars(5);
        shadow();
    }

    //todo: make a method to draw 4 stars in the loop
    public void drawstars(int width) {

        for (int z = 0; z < 4; z++) {
            star = plane.random(50, 150);
            plane.teleport(200 + 175 * z, star);
            plane.isTrail = true;
            plane.trailWidth = width;
            plane.startingAngle(0);
            plane.setColor(250, 250, 250);
            for (int s = 0; s <= 5; s++) {
                plane.move(35);
                plane.turn(144);
            }
        }
    }

    //method to make firework
    public void shadow() {
        for (int s=0;s<20;s++) {
            plane.pausetime = 1/2;
            plane.teleport(700, 500);
            plane.trailWidth=4*s;
            plane.circle(1);
        }

        plane.isTrail=true;
        plane.setColor(250,0,0);
        for (int q=0;q<16;q++) {
            plane.trailWidth=5;
            plane.teleport(700, 575);
            plane.startingAngle(0+22*q);
            plane.move(80);
        }
    }


    }


