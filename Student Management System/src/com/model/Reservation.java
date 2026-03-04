package model;

public class Reservation {
    // Attributes
    private int reservationId;
    private String studentName;
    private String lecturerName;
    private String reservationDate;

    // Default constructor
    public Reservation() {
    }

    // Parameterized constructor
    public Reservation(int reservationId, String studentName,String lecturerName, String reservationDate) {
        this.reservationId = reservationId;
        this.studentName = studentName;
        this.lecturerName = lecturerName;
        this.reservationDate = reservationDate;
    }

    // Getters
    public int getReservationId() {
        return reservationId;
    }

    public String getStudentName() {
        return studentName;
    }
    public String getLecturerName(){
        return lecturerName;
    }

    public String getReservationDate() {
        return reservationDate;
    }

    // Setters
    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public void setLecturerName(String lecturerName){
        this.lecturerName = lecturerName;
    }

    public void setReservationDate(String reservationDate) {
        this.reservationDate = reservationDate;
    }
}

