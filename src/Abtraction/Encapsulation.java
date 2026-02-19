package Abtraction;
class Candidate {

    private int candidateId;
    private String candidateName;

    // Getter for candidateId
    public int getCandidateId() {
        return candidateId;
    }

    // Setter for candidateId
    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    // Getter for candidateName
    public String getCandidateName() {
        return candidateName;
    }

    // Setter for candidateName
    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }
}

public class Encapsulation {

    public static void main(String[] args) {

        Candidate ob = new Candidate();

        ob.setCandidateId(101);
        ob.setCandidateName("Sarangi");

        System.out.println("Candidate ID: " + ob.getCandidateId());
        System.out.println("Candidate Name: " + ob.getCandidateName());
    }
}
