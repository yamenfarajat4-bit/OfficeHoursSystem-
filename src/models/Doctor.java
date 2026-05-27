package models;

import java.io.Serializable;

/**
 * كلاس يمثل بيانات الدكتور
 */
public class Doctor implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private String college;
    private String department;
    private String sundayThursdayHours;  // الأحد والثلاثاء والخميس
    private String mondayWednesdayHours; // الاثنين والأربعاء
    private String officeLocation;
    private String email;
    
    public Doctor(String name, String college, String department, 
                  String sundayThursdayHours, String mondayWednesdayHours) {
        this.name = name;
        this.college = college;
        this.department = department;
        this.sundayThursdayHours = sundayThursdayHours;
        this.mondayWednesdayHours = mondayWednesdayHours;
        this.officeLocation = "";
        this.email = "";
    }
    
    public Doctor(String name, String college, String department, 
                  String sundayThursdayHours, String mondayWednesdayHours,
                  String officeLocation, String email) {
        this.name = name;
        this.college = college;
        this.department = department;
        this.sundayThursdayHours = sundayThursdayHours;
        this.mondayWednesdayHours = mondayWednesdayHours;
        this.officeLocation = officeLocation;
        this.email = email;
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public String getSundayThursdayHours() { return sundayThursdayHours; }
    public void setSundayThursdayHours(String hours) { this.sundayThursdayHours = hours; }
    
    public String getMondayWednesdayHours() { return mondayWednesdayHours; }
    public void setMondayWednesdayHours(String hours) { this.mondayWednesdayHours = hours; }
    
    public String getOfficeLocation() { return officeLocation; }
    public void setOfficeLocation(String location) { this.officeLocation = location; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() {
        return name + " - " + department;
    }
}
