import java.util.ArrayList;
import java.util.Locale;

/** Owns the typed collection, traversal, and guarded lookup (Parts b and c). */
public class YouthRegistryManager {
    private final ArrayList<YouthParticipant> participants = new ArrayList<>();

    public void register(YouthParticipant participant) {
        if (participant == null) {
            throw new IllegalArgumentException("Participant must not be null.");
        }
        if (findByNationalId(participant.getNationalId()) != null) {
            throw new IllegalArgumentException("A participant with that ID already exists.");
        }
        participants.add(participant);
    }

    /** Searches without printing so registration and updates can reuse it. */
    public YouthParticipant findByNationalId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        String searchId = id.trim();
        for (YouthParticipant participant : participants) {
            if (participant.getNationalId().equalsIgnoreCase(searchId)) {
                return participant;
            }
        }
        return null;
    }

    /** User-facing lookup prints the complete record or a clear not-found result. */
    public void displayLookup(String id) {
        YouthParticipant match = findByNationalId(id);
        if (match != null) {
            System.out.println("Participant found:\n" + match);
        } else {
            System.out.println("No participant found for that national ID.");
        }
    }

    public void listAll() {
        int eligible = 0;
        int pending = 0;
        int ineligible = 0;
        double totalGrants = 0;
        if (participants.isEmpty()) {
            System.out.println("No participants registered yet.");
        }
        // Enhanced for-each visits every object and accumulates summary counts.
        for (YouthParticipant participant : participants) {
            System.out.println("----------------------------------------");
            System.out.println(participant);
            if (participant.isEligible()) {
                eligible++;
            } else if (participant.getEligibilityStatus().startsWith("PENDING")) {
                pending++;
            } else {
                ineligible++;
            }
            totalGrants += participant.getGrantBalance();
        }
        System.out.printf(Locale.ROOT,
                "Summary: %d total | %d eligible | %d pending | %d ineligible%n"
                + "Total assessed grants: UGX %,.0f%n",
                participants.size(), eligible, pending, ineligible, totalGrants);
    }

    public boolean updateAttendanceAndEvaluate(String id, double attendance) {
        YouthParticipant participant = findByNationalId(id);
        if (participant == null) {
            return false;
        }
        participant.setAttendancePercent(attendance);
        participant.evaluateGrantStatus();
        return true;
    }

    public int getRecordCount() { return participants.size(); }
}
