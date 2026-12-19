import java.util.Locale;

/**
 * One registered youth. Private fields enforce encapsulation (Part a).
 * Grant thresholds are academic demonstration rules, not official policy.
 */
public class YouthParticipant {
    private String nationalId;
    private String fullName;
    private int age;
    private String district;
    private String skillTrack;
    private double attendancePercent;
    private double grantBalance;
    private String eligibilityStatus;

    public YouthParticipant(String nationalId, String fullName, int age,
                            String district, String skillTrack, double attendancePercent) {
        setNationalId(nationalId);
        setFullName(fullName);
        setAge(age);
        setDistrict(district);
        setSkillTrack(skillTrack);
        setAttendancePercent(attendancePercent);
        evaluateGrantStatus();
    }

    /** Conditional branching determines a tier; repeated evaluation never adds funds. */
    public void evaluateGrantStatus() {
        if (age < 18 || age > 35) {
            eligibilityStatus = "INELIGIBLE - age must be 18 to 35";
            grantBalance = 0;
        } else if (attendancePercent < 80) {
            eligibilityStatus = "PENDING - attendance below 80%";
            grantBalance = 0;
        } else if (attendancePercent >= 90) {
            eligibilityStatus = "ELIGIBLE - Gold tier";
            grantBalance = 150000;
        } else {
            eligibilityStatus = "ELIGIBLE - Standard tier";
            grantBalance = 100000;
        }
    }

    private static String requiredText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " must not be empty.");
        }
        return value.trim();
    }

    public String getNationalId() { return nationalId; }
    // Identity is immutable after construction so manager uniqueness cannot be bypassed.
    private void setNationalId(String value) {
        nationalId = requiredText(value, "National ID").toUpperCase(Locale.ROOT);
    }
    public String getFullName() { return fullName; }
    public void setFullName(String value) { fullName = requiredText(value, "Full name"); }
    public int getAge() { return age; }
    public void setAge(int value) {
        if (value < 1 || value > 120) {
            throw new IllegalArgumentException("Age must be between 1 and 120.");
        }
        age = value;
        evaluateGrantStatus();
    }
    public String getDistrict() { return district; }
    public void setDistrict(String value) { district = requiredText(value, "District"); }
    public String getSkillTrack() { return skillTrack; }
    public void setSkillTrack(String value) {
        String track = requiredText(value, "Skill track").toLowerCase(Locale.ROOT);
        // A switch demonstrates selection across the supported tracks.
        switch (track) {
            case "digital skills": skillTrack = "Digital Skills"; break;
            case "tailoring": skillTrack = "Tailoring"; break;
            case "agribusiness": skillTrack = "Agribusiness"; break;
            default: throw new IllegalArgumentException(
                    "Choose Digital Skills, Tailoring, or Agribusiness.");
        }
    }
    public double getAttendancePercent() { return attendancePercent; }
    public void setAttendancePercent(double value) {
        if (!Double.isFinite(value) || value < 0 || value > 100) {
            throw new IllegalArgumentException("Attendance must be between 0 and 100.");
        }
        attendancePercent = value;
        evaluateGrantStatus();
    }
    // Computed values are read-only to prevent inconsistent eligibility or balances.
    public double getGrantBalance() { return grantBalance; }
    public String getEligibilityStatus() { return eligibilityStatus; }
    public boolean isEligible() { return eligibilityStatus.startsWith("ELIGIBLE"); }

    @Override
    public String toString() {
        return String.format(Locale.ROOT,
                "ID: %s%nName: %s%nAge: %d%nDistrict: %s%nSkill track: %s%n"
                + "Attendance: %.1f%%%nGrant balance: UGX %,.0f%nStatus: %s",
                nationalId, fullName, age, district, skillTrack,
                attendancePercent, grantBalance, eligibilityStatus);
    }
}
