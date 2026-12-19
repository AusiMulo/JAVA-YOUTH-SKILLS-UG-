/** Dependency-free regression tests: failures throw AssertionError (no -ea needed). */
public class RegistryTests {
    private static int checks = 0;
    private static void check(boolean result, String rule) {
        checks++;
        if (!result) { throw new AssertionError(rule); }
    }
    private static YouthParticipant youth(String id, int age, double attendance) {
        return new YouthParticipant(id, "Amina Nakato", age, "Kampala", "Digital Skills", attendance);
    }
    private static void rejects(Runnable action, String rule) {
        try { action.run(); } catch (IllegalArgumentException expected) {
            check(true, rule); return;
        }
        check(false, rule);
    }
    public static void main(String[] args) {
        check(youth("A", 17, 100).getGrantBalance() == 0, "Under-18 is ineligible");
        check(youth("A", 36, 100).getGrantBalance() == 0, "Over-35 is ineligible");
        check(youth("A", 18, 80).getGrantBalance() == 100000, "Age 18 and 80%: Standard");
        check(youth("A", 35, 90).getGrantBalance() == 150000, "Age 35 and 90%: Gold");
        check(youth("A", 22, 79.9).getEligibilityStatus().startsWith("PENDING"), "Below 80% is pending");
        check(youth("A", 22, 89.9).getGrantBalance() == 100000, "Below 90% remains Standard");
        rejects(() -> youth(" ", 22, 90), "Blank ID is rejected");
        rejects(() -> youth("A", 0, 90), "Invalid age is rejected");
        rejects(() -> youth("A", 22, Double.NaN), "NaN is rejected");
        rejects(() -> youth("A", 22, Double.POSITIVE_INFINITY), "Infinity is rejected");
        rejects(() -> youth("A", 22, -1), "Negative attendance is rejected");
        rejects(() -> youth("A", 22, 101), "Attendance above 100 is rejected");
        rejects(() -> new YouthParticipant("A", " ", 22, "Kampala", "Tailoring", 90), "Blank name");
        rejects(() -> new YouthParticipant("A", "Amina", 22, "Kampala", "Unknown", 90), "Unsupported track");
        YouthRegistryManager manager = new YouthRegistryManager();
        YouthParticipant participant = youth(" UG001 ", 22, 75);
        manager.register(participant);
        check(manager.findByNationalId(" ug001 ") == participant, "Trimmed case-insensitive lookup");
        check(manager.findByNationalId(null) == null, "Null lookup returns no match");
        check(manager.findByNationalId(" ") == null, "Blank lookup returns no match");
        check(manager.findByNationalId("missing") == null, "Missing lookup returns no match");
        rejects(() -> manager.register(youth("ug001", 22, 90)), "Duplicate identity is rejected");
        rejects(() -> manager.register(null), "Null participant is rejected");
        check(manager.getRecordCount() == 1, "Rejected registrations preserve the collection");
        check(!manager.updateAttendanceAndEvaluate("missing", 90), "Missing update returns false");
        check(manager.updateAttendanceAndEvaluate(" ug001 ", 90), "Existing participant updates");
        check(participant.getGrantBalance() == 150000, "Update recomputes grant tier");
        participant.evaluateGrantStatus();
        check(participant.getGrantBalance() == 150000, "Repeated evaluation does not accumulate money");
        participant.setAge(36);
        check(!participant.isEligible() && participant.getGrantBalance() == 0, "Age change recomputes status");
        System.out.println("PASS: " + checks + " regression checks.");
    }
}
