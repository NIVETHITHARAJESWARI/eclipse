package stringsssss;
class Grade {

    int[] marks;
    double average;
    char finalGrade;

    // Default 
    Grade() {
        marks = new int[]{85, 90, 78};
        calculateAverage();
        calculateGrade();
    }

    //  Para
    Grade(int[] m) {
        marks = m;
        calculateAverage();
        calculateGrade();
    }

    // Copy
    Grade(Grade g) {
        marks = g.marks;
        average = g.average;
        finalGrade = g.finalGrade;
    }

    // Calculate average
    double calculateAverage() {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        average = (double) sum / marks.length;
        return average;
    }

    // grade
    char calculateGrade() {
        if (average >= 90)
            finalGrade = 'A';
        else if (average >= 80)
            finalGrade = 'B';
        else if (average >= 70)
            finalGrade = 'C';
        else if (average >= 60)
            finalGrade = 'D';
        else
            finalGrade = 'F';

        return finalGrade;
    }

    String getMarks() {
        String s = "Marks: ";
        for (int m : marks) s += m + " ";
        return s;
    }

    String getResult() {
        return "Average: " + average + "\nFinal Grade: " + finalGrade;
    }
}

