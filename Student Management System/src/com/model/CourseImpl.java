package model.modules;

public class CourseImpl implements Course{
private String programID;
private String courseName;
private String courseCode;
private String description;
private int credits;

public CourseImpl(String programID,String courseName,String courseCode,String description,int credits){
this.programID = programID;
this.courseCode = courseCode;
this.courseName = courseName;
this.description = description;
this.credits = credits;
}
    @Override
    public String getProgramID() {
        return programID;
    }

    @Override
    public String getCourseName() {
        return courseName;
    }

    @Override
    public String getCourseCode() {
        return courseCode;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public int getCredits() {
        return credits;
    }

    // Optional setters if you want mutability
    public void setProgramID(String programID) {
         this.programID = programID; 
        }
    public void setCourseName(String courseName) { 
        
        this.courseName = courseName; 
    }
    public void setCourseCode(String courseCode) {
         this.courseCode = courseCode; 
        }
    public void setDescription(String description) {
         this.description = description; 
        }
    public void setCredits(int credits) { 
        this.credits = credits; 
    }
    @Override
    public String toString() {
        return courseCode + " - " + courseName + " (" + credits + " credits)";
    }
}
    