public class ExitTicket extends World {
   // write a for lop that runs 4 times
    public void go(){

        for (int i=0;i<=4;i++){
            int distance;
            distance=plane.random(1,100);
            plane.trailWidth=5;
            plane.isTrail=true;
            plane.move(distance);
            plane.turn(90);
        }
    }
}
