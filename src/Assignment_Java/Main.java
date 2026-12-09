package Assignment_Java;

public class Main {

    public static void main(String[] args) {

        FileHandler.ensureFile(FileLocation.USERS,
                "UserID|Name|ICNumber|PhoneNumber|Username|Password|Role");
 
        FileHandler.ensureFile(FileLocation.DOCTOR_ASSIGNMENTS,
                "AssignmentID|DoctorID|MedicalManagerID");
 
        FileHandler.ensureFile(FileLocation.ASSETS,
                "AssetID|AssetName|Type|Status");
 
        FileHandler.ensureFile(FileLocation.CONSULTATION_RATES,
                "RateID|ConsultationType|Rate");
 
        FileHandler.ensureFile(FileLocation.INSURANCE,
                "InsuranceID|ProviderName|CoveragePercent|Status");
 
        FileHandler.ensureFile(FileLocation.BILLING,
                "billingId|apptId|patientId|rateId|insuranceId|amount|status");
 
        FileHandler.ensureFile(FileLocation.LAB_REQUESTS,
                "requestId|patientId|doctorId|testType|status");
 
        FileHandler.ensureFile(FileLocation.LAB_ALLOCATIONS,
                "allocationId|requestId|assetId");
 
        FileHandler.ensureFile(FileLocation.APPOINTMENTS,
                "apptId|patientId|doctorId|dateTime|status");
        
        
        LoginGUI loginGUI = new LoginGUI();
        loginGUI.setVisible(true);
    }

}
