public class Lab04Main {

    public static void main(String[] args) {

        StaffMember.showSystemName();
        UniversityPolicy.showPolicyHeader();

        Lecturer lec1 = new Lecturer("Kamal", "L001", "IT", 3, 20000);
        Lecturer lec2 = new Lecturer("Nimal", "L002", "CS", 2, 25000);
        LabAssistant la1 = new LabAssistant("Saman", "A001", "IT", 120, 500);

        lec1.changeDepartment("Engineering");

        lec1.displayLecturerDetails();
        System.out.println("Salary: " + lec1.calculateMonthlyPayment());

        lec2.displayLecturerDetails();
        System.out.println("Salary: " + lec2.calculateMonthlyPayment());

        la1.displayLabAssistantDetails();
        System.out.println("Salary: " + la1.calculateMonthlyPayment());

        double total = lec1.calculateMonthlyPayment() +
                       lec2.calculateMonthlyPayment() +
                       la1.calculateMonthlyPayment();

        System.out.println("Total Payment: " + total);

        System.out.println("Staff Count: " + StaffMember.getStaffCount());

        lec1.showCommonNotice();
        lec2.showCommonNotice();
        la1.showCommonNotice();
    }
}