public class Tank {
    private int x = 0;
    private int y = 0;
    private int dir = 0;
    private int fuel = 100;

    public Tank(){}

    public Tank(int x, int y, int dir, int fuel) {
        this.x = x;
        this.y = y;
        this.dir = dir;
        this.fuel = fuel;
    }
    public void goForward(int distance){
        moveInDirection(distance);
    }
    public void goBackward(int distance){
        moveInOpposeteDirection(distance);
    }
    public void turnLeft(){
        this.dir = (dir+3)%4;
    }
    public void turnRight(){
       this.dir = (dir+1)%4;
    }
    public void printPosition(){
        System.out.println("Координаты танка," + x + "," + y + ".");
    }
    private void moveInDirection(int distance) {
        if (distance > fuel) {


            System.out.println("Не хвататет топлива, тчобы проехать данный путь!");
            return;
        }
        switch (dir) {
            case 0:
                x += distance;
                break;
            case 1:
                x -= distance;
                break;
            case 2:
                y += distance;
                break;
            case 3:
                y -= distance;
                break;
        }
        fuel -= distance;

    }
    private void moveInOpposeteDirection(int distance){
        if(distance > fuel);
        System.out.println("Не достаточно топлива, чтобы проделать данный путь!");
        return;
    }


    public int getFuel() {
        return fuel;
    }

    public void setFuel(int fuel) {
        this.fuel = fuel;
    }

    public int getDir() {
        return dir;
    }

    public void setDir(int dir) {
        this.dir = dir;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }
}







