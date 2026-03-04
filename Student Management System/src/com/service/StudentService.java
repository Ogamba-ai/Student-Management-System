package model.service;

public class StudentService {
    //create student
    public void registerStudent(Student student){
 validateName(student.getName());
 validateEmail(student.getEmail());
 validateId(student.getId());
 validateAge(student.getAge());
 System.out.println("Student Registed Successfully");
}
//update student
public void updateStudent(Student student,String newName,String newEmail,int id,int age){
validateName(newName);
validateEmail(newEmail);
validateId(newId);
validateAge(newAge);
Student.setName(newName);
Student.setEmail(newEmail);
Student.setId(newId);
Student.setAge(newAge);

System.out.println("Student Updated Successfully");
}
// delete student
public void deleteStudent(Student student){
validateId(student.getId());
System.out.println("Student with ID"+ student.getId()+ "deleted successfuly");
}
//validation method
private void validateName(String name){
    if(studentName == null|| StudentName.trim().isEmpty()){
        throw new illegalArgumentException("user can't be empty");
    }
}
private void validateEmail(String email){
    if(email == null || !email.contains("@")){
        throw new illegalArgumentException("invalid email provided");
    }
}
    private void validateId(int id){
        if(id <= 0){
            throw new illegalArgumentException("invalid id provided");
        }
    }
    private void validateAge(int age){
        if(age < 18){
            throw new illegalArgumentException("age must be 18 and above");
        }
    }
}