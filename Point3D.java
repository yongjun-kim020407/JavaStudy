class Point3D extends Point{
    private int z;

    
    Point3D(int x, int y, int z){
        super(x,y);
        this.z = z;
    }
    void move(int x, int y, int z){
        super.move(x, y);
        this.z = z;
    }

    void moveUp(int z){
        this.z += z;
    } 
    void moveDown(int z){
        this.z -= z;
    }
    @Override 
    public String toString(){
        return "(" + getX() + "," + getY() + "," + z + ")" ;
    }
    public static void main(String[] args){
        Point3D p = new Point3D(3, 2, 1);
        System.out.println(p.toString() + "의 점입니다. ");


        p.moveUp(3); //z축으로 3이동 
        System.out.println(p.toString() + "의 점입니다. ");
        p.moveDown(2);
        System.out.println(p.toString() + "의 점입니다. ");
        p.move(5,5);
        System.out.println(p.toString() + "의 점입니다. ");
        p.move(100,200,300);
        System.out.println(p.toString() + "의 점입니다. ");
    }

}