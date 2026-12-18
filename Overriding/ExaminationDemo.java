class Examination {

    void calculateResult() {
        System.out.println("General Examination Result");
    }

    static void examType() {
        System.out.println("General Examination");
    }

    final void examRules() {
        System.out.println("Common Examination Rules");
    }
}

class TheoryExamination extends Examination {

    double written, internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    @Override
    void calculateResult() {
        double result = (written * 0.80) + (internal * 0.20);
        System.out.println("Theory Result: " + result);
    }

    static void examType() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {

    double practical, viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }

    @Override
    void calculateResult() {
        double result = (practical * 0.60) + (viva * 0.40);
        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {

    double project, presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

    @Override
    void calculateResult() {
        double result = (project * 0.70) + (presentation * 0.30);
        System.out.println("Project Result: " + result);
    }
}

public class ExaminationDemo {

    public static void main(String[] args) {

        Examination[] exams = {
            new TheoryExamination(90, 80),
            new PracticalExamination(85, 90),
            new ProjectExamination(95, 85)
        };

        System.out.println("EXAMINATION RESULTS");

        for (Examination e : exams) {
            e.calculateResult();
        }

        System.out.println("\nSTATIC METHOD HIDING");

        Examination e = new TheoryExamination(90, 80);

        e.examType();

        TheoryExamination t = new TheoryExamination(90, 80);

        t.examType();

        System.out.println("\nFINAL METHOD");

        e.examRules();
    }
}
