package qspiderJAVA.OOPS;
// ENCAPSULATION
public class Employee {
    private int empId;
     private String empName;
    private long phone_no;
    private int pwd ;

    // fetching data - empId
    public int getEmpId(int pwd) {
        if (pwd == this.pwd) {
            System.out.println(empId);
        } else {
            System.out.println("invalid password");

        }
        return-1;
        // return empId;
    }

    public void setEmpId(int empId, int pwd) {
        if (pwd == this.pwd) {
            this.empId = empId;
        }
        else {
            System.out.println("invalid password");

        }
//        return empId;
    }

    // fetching data - phone_no
    public long getPhone_no(int pwd) {
        if (pwd == this.pwd) {
            return phone_no;
        }
        else {
            System.out.println("invalid password");
            return -1;
        }

    }

    public void setPhone_no(long phone_no, int pwd) {
        if (pwd == this.pwd) {
            this.phone_no = phone_no;
        }
        else {
            System.out.println("invalid password");
        }
//        return phone_no;
    }
}