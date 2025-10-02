public class Kvadraticka {
    private double a;
    private double b;
    private double c;

    public Kvadraticka(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double[] reseni() throws ZapornyDiskriminant, IllegalAccessException {
        if (a==0) {
            throw new IllegalAccessException("Rovnice je linearní");
        }
        else{
            double D = b*b-(4*a*c);
            if (D>0){
                double x1 = (-b+Math.sqrt(D))/(2*a);
                double x2 = (-b-Math.sqrt(D))/(2*a);
                return new double[]{x1,x2};
            }
            if (D==0){
                double x1 = (-b+Math.sqrt(D))/(2*a);

                return new double[]{x1};
            }
            else{
                throw new ZapornyDiskriminant("Diskriminant je zaporny");

            }
        }

    }

    @Override
    public String toString() {
        return a+"x2+"+b+"x+"+c+"=0";
    }
}

