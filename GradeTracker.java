public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Khalid Khan", "24P-3004", new double[] {88, 92, 79});
        Student s2 = new Student("Ayesha Siddiqui", "24P-3005", new double[] {75, 81, 68});
        Student s3 = new Student("Ali Raza", "24P-3006", new double[] {55, 63, 72});

        System.out.println(s1.getName() + " (" + s1.getRollNumber() + ") - Average: " + s1.average() + " - Grade: " + s1.grade());
        System.out.println(s2.getName() + " (" + s2.getRollNumber() + ") - Average: " + s2.average() + " - Grade: " + s2.grade());
        System.out.println(s3.getName() + " (" + s3.getRollNumber() + ") - Average: " + s3.average() + " - Grade: " + s3.grade());
    }
}
