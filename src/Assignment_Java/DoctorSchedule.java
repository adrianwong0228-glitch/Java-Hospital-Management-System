/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_Java;

/**
 *
 * @author Adrianwong
 */
public class DoctorSchedule {
    private String scheduleId;
private String doctorId;
private String date;
private String shift;
private String startTime;
private String endTime;
private String status;

    public DoctorSchedule(String scheduleId, String doctorId, String date,
        String shift, String startTime, String endTime, String status ) {

    this.scheduleId = scheduleId;
    this.doctorId = doctorId;
    this.date = date;
    this.shift = shift;
    this.startTime = startTime;
    this.endTime = endTime;
    this.status = status;
    }

    public String getScheduleId() {
    return scheduleId;
}

    public String getDoctorId() {
        return doctorId;
    }

    public String getDate() {
        return date;
    }

    public String getShift() {
        return shift;
    }
    public String getStartTime() {
    return startTime;
}
    public String getEndTime() {
    return endTime;
}
    public String getStatus() {
    return status;
}

    public void setScheduleId(String scheduleId) {
    this.scheduleId = scheduleId;
}
    public void setDoctorId(String doctorId) {
    this.doctorId = doctorId;
}

    public void setDate(String date) {
        this.date = date;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }
    public void setStartTime(String startTime) {
    this.startTime = startTime;
}
    public void setEndTime(String endTime) {
    this.endTime = endTime;
}
    public void setStatus(String status) {
    this.status = status;
}


    @Override
    public String toString() {
        return scheduleId + "|" + doctorId + "|" + date + "|" + shift
            + "|" + startTime + "|" + endTime + "|" + status;
    }
    
}
