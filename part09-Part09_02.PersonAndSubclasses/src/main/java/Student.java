public class Student extends Person {
    
    private int studyCredits;

    public Student(String name, String place) {
        super(name, place);
    }

    public void study() {
        studyCredits ++;
    }

    public int credits() {
        return studyCredits;
    }

    @Override
    public String toString() {
        return super.toString() + "\n  Study credits " + studyCredits;
    }
}
