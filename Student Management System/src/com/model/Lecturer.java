package model.modules;

public class Lecturer implements Person{
    // Fields
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String idNumber;
    private String staffId;
    private String password;

    // Constructor
    public Lecturer( String firstName, String lastName,String email,String phoneNumber, String idNumber,String staffId,String password) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.idNumber = idNumber;
        this.staffId = staffId;
        this.passWord = password;
    }
    // Getters and setters
    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public String getLastName() {
        return lastName;
    }
@Override
    public String getEmail() {
        return email;
    }
@Override
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public String getStaffId() {
        return staffId;
    }
    
    public String getPassword() {
        return password;
    }

    // Setters (optional, depending on immutability preference)
    public void setFirstName(String firstName) {
         this.firstName = firstName;
         }
    public void setLastName(String lastName) {
         this.lastName = lastName; 
        }
    public void setEmail(String email) {
         this.email = email; 
        }
    public void setPhoneNumber(String phoneNumber) { 
        this.phoneNumber = phoneNumber; 
    }
    public void setIdNumber(String idNumber) { 
        this.idNumber = idNumber; 
    }
    public void setStaffId(String staffId) {
         this.staffId = staffId; 
        }
    public void setPassword(String password) {
         this.password = password; 
        }
}


