package model;

public class Staff extends Participant {
    public Staff(int id, String name) {
        super(id, name);
    }

    @Override
    public ParticipantRole getRole() {
       return ParticipantRole.STAFF;
    }
}
