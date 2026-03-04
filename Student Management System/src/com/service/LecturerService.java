package model.service;

public class LecturerService {
    public void registerLecturer(){
        validateName(lecturer.getName());
        validateEmail(lecturer.getEmail());
        validateId(lecturer.getId());
        validateAge(lacturer.getAge());

        System.out.println("Lecturer registered successfully");
    }
    public void updateLecturer(String name,String email,int id,int age){
        validateName(newName);
        validateEmail(newEmail);
        validateId(newId);
        validateAge(newAge);
        Student.setName(newName);
        Student.setEmail(newEmail);
        Student.setId(newId);
        Student.setAge(newAge);
        System.out.println("Lecturer Updated Successfully");
    }
public void deleteLecture(){
    validateId(Student.getId());
    System.out.println("Lecturer with Id"+ student.getId() + "deleted successfuly");
}
//validation methods
private void validateName(String name){
    if(name == null || name.trim().isEmpty()){
        throw new illegalArithmeticException("name can't be null");
    }
}
    private void validateEmail(String email){
        if(email == null){
            throw new illegalArithmeticException("Email provided is invalid");
        }
    }
    private void validateId(int id){
        if(id <= 0){
            throw new illegalArithmeticException("Invalid id provided");
        }
    }
    private void validateAge(int age){
        if(age <= 18){
            throw new illegalArithmeticException("invalid age");
        }
    }
}
