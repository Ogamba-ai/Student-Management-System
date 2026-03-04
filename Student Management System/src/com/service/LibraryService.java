package model.service;

public class LibraryService { 
    //register user
public void registerPerson(Person person){
    if(validateCredentials(person.getPassword(),person.getEmail())){
    users.put(person.getId(),person);
    System.out.println("Person Registed successfully.");
} else {
System.out.println("invalid credentials.");
}

//update person
public void updatePerson(String newName,int newId,String newPassword,int age,String newEmail){
Person person = person.getCredentials();
if(person != null){
    person.setName(newName);
    person.setId(newId);
    person.setEmail(newEmail);
    person.setpassword(newPassword);
    System.out.println("User updated Successfully");
}else{
    System.out.println("user not found");
}
}
//delete user
public void deletePerson(String id){
    if(person.remove(id) != null){
        System.out.println("person deleted successfully");
    } else {
        System.out.println("user not found");
    }
}
//validate credentials
    public boolean validateCredentials(String email, String password) {
        return email != null && email.contains("@") && password.length() >= 6;
    }

    // Authenticate login
    public boolean authenticate(String email, String password) {
        for (User user : users.values()) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}
