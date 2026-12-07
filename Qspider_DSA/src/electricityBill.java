public class electricityBill {
    public static void main(String[] args) {
        int cibil = 720;
        int age = 33;
        double salary = 30000;
        if (age >= 21 && age <= 60) {
            if (salary >= 30000 && cibil >= 750) {
                System.out.println("Applicant is Eligible.");
            } else if (salary > 25000 && cibil >= 700) {
                System.out.println("you are eligible to lone conditionally ");
            } else {
                System.out.println("age is not matched you are not eligible:");
            }
        }
    }
}
