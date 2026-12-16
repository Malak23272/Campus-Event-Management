package model;

public class Student extends Participant {
    public Student(int id, String name) {
        super(id, name);
    }

    @Override
    public ParticipantRole getRole() {
        throw new UnsupportedOperationException("TODO");
    }
}
