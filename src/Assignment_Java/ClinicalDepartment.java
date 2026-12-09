/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_Java;

/**
 *
 * @author Adrianwong
 */
public class ClinicalDepartment {

    private String departmentId;
    private String departmentName;
    private String specialization;

    public ClinicalDepartment(String departmentId,
                              String departmentName,
                              String specialization) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.specialization = specialization;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return departmentId + "|"
                + departmentName + "|"
                + specialization;
    }
}
