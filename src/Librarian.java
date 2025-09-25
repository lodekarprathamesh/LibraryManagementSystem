public class Librarian extends User{

    private String department;

    Librarian(String id ,String name,String dept){
        super(id,name);
        this.department = dept;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
