package General;

public class Employee {

    protected int empid;
    private String ename;
    protected double basic;

    public void setData(int id, String name, double b) {
        empid = id;
        ename = name;
        basic = b;
    }

    public double earnings() {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        return basic + da + hra;
    }
    public int getEmpid() {
        return empid;
    }

}
