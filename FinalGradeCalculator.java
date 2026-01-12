/* Final Grade Calculator
    ⬡ Calculator to determine a student's final grades
    ⬡ Coded by: Nona Fulmore Harris
*/

import java.util.Scanner;

public class FinalGradeCalculator {
    // Creating instance variables and arrays for categories with more than 1 score (HWs, Exams, etc)
    private String name, course;
    private int quizCount, examCount, hwCount;
    private double finalScore, attendance, finalExam, avgHW, avgExam, avgQuiz, percentAttendance, percentFinal, percentHW, percentQuiz, percentExam;
    private double[] quizzes, exams, homeworks;

       public FinalGradeCalculator(String name, String course, double attendance, double finalExam, double percentAttendance, double percentFinal, double percentHW, double percentQuiz, double percentExam, int quizCount, int examCount, int hwCount) {
        this.name = name;
        this.course = course;
        this.attendance = attendance;
        this.finalExam = finalExam;
        this.quizCount = quizCount;
        this.examCount = examCount;
        this.hwCount = hwCount;
        this.percentAttendance = percentAttendance;
        this.percentFinal = percentFinal;
        this.percentQuiz = percentQuiz;
        this.percentExam = percentExam;
        this.percentHW = percentHW;

        this.quizzes = new double[quizCount];
        this.exams = new double[examCount];
        this.homeworks = new double[hwCount];
    }

    /**
     * Displays all of the grades and percentages for the student's course.
     */
    private void display(){
        System.out.println(name + "'s Grade Information for " + course);
        System.out.println("\t⬡ Final Score : " + finalScore);
        System.out.println("\t⬡ Final Exam Score: " + finalExam + "\t\tPercentage for Final Exam: " + percentFinal);
        System.out.println("\t⬡ Overall Attendance: " + attendance + "\t\tPercentage for Attendance: " + attendance);
        System.out.println("\t⬡ Exam Scores: " + finalExam + "\t\tPercentage for Exams: " + percentExam);
        for (int i = 0; i < examCount; i++) {
            System.out.println("\t\t\tExam " + i + " : " + exams[i]);
        }

        System.out.println("\t⬡ Homework Scores: "  + "\t\tPercentage for HW's: " + percentHW);
        for (int i = 0; i < hwCount; i++) {
            System.out.println("\t\t\tHomework " + i + " : " + homeworks[i]);
        }

        System.out.println("\t⬡ Quiz Scores: " + "\t\tPercentage for Quizzes: " + percentQuiz);
        for (int i = 0; i < quizCount; i++) {
            System.out.println("\t\t\tQuiz " + i + " : " + quizzes[i]);
        }
        return;
    }

    private void initArrays(){
        Scanner scan = new Scanner(System.in);
        // Getting the average and initializing the values for the quizzes array
        for (int i = 0; i < this.quizCount; i++) {
            System.out.println("Enter grade for Quiz " + i + ": ");
            this.quizzes[i] = scan.nextDouble();
            this.avgQuiz += this.quizzes[i];
        }
        this.avgQuiz /= this.quizCount;

        // Getting the average and initializing the values for the exams array
        for (int i = 0; i < this.examCount; i++) {
            System.out.println("Enter grade for Exam " + i + ": ");
            this.exams[i] = scan.nextDouble();
            this.avgExam += this.exams[i];
        }
        this.avgExam /= examCount;

        // Getting the average and initializing the values for the homeworks array
        for (int i = 0; i < this.hwCount; i++) {
            System.out.println("Enter grade for Homework " + i + ": ");
            this.homeworks[i] = scan.nextDouble();
            this.avgHW += this.homeworks[i];
        }
        this.avgHW /= this.hwCount;
        return;
    }

    /**
     * Calculates the student's final weighted course score.
     *
     * @return final weighted score as a double
     */
    private double calculateFinalScore(){
        this.finalScore = (this.percentFinal * finalExam) + (this.percentHW * avgHW) + (this.percentAttendance * attendance) + (this.percentQuiz * avgQuiz) + (this.percentExam * avgExam);
        return this.finalScore;
    }

    /**
     * Prints information about the course's final score.
     */
    public String toString(){
        return this.name + ", your final score for " + this.course + " is " + this.finalScore + ".";
    }

    /**
     * Asks for the number of courses, initializes all of the necessary values, and handles the rest of the calculator's functions with the course(s).
     */
    public static void runCalculator() {
        String name, course;
        int amountOfCourses;
        Scanner scan = new Scanner(System.in);
        System.out.println("Student's Name: ");
        name = scan.nextLine();
        System.out.println("How many courses would you like to check for a final score: ");
        amountOfCourses = scan.nextInt();
        // If there is more than 1 course to check:
        if (amountOfCourses > 1){
            FinalGradeCalculator[] courses = new FinalGradeCalculator[amountOfCourses];
            for (int i = 0; i < amountOfCourses; i++){
                // Receiving all of the variables needed for the constructor and initializing the object
                double attendance, finalExam, percentAttendance, percentFinal, percentHW, percentQuiz, percentExam;
                int quizCount, examCount, hwCount;
                System.out.println("What is the name of this course? ");
                course = scan.nextLine();
                System.out.println("How many total quizzes, exams, and homeworks have been assigned to this course?");
                System.out.println("Quiz Count: ");
                quizCount = scan.nextInt();
                System.out.println("Exam Count: ");
                examCount = scan.nextInt();
                System.out.println("Homework Count: ");
                hwCount = scan.nextInt();
                System.out.println("What is the percentage for the attendance, final, homeworks, quizzes, and exams?\tPlease write the answer in decimal form (e.g 0.25)");
                System.out.println("Attendance %: ");
                percentAttendance = scan.nextDouble();
                System.out.println("Final Exam %: ");
                percentFinal = scan.nextDouble();
                System.out.println("Homework %: ");
                percentHW = scan.nextDouble();
                System.out.println("Quiz %: ");
                percentQuiz = scan.nextDouble();
                System.out.println("Exam %: ");
                percentExam = scan.nextDouble();
                System.out.println("What was the final exam score: ");
                finalExam = scan.nextDouble();
                System.out.println("What is the attendance grade receieved: ");
                attendance = scan.nextDouble();
                courses[i] = new FinalGradeCalculator(name, course, attendance, finalExam, percentAttendance, percentFinal, percentHW, percentQuiz, percentExam, quizCount, examCount, hwCount);
            }

            for (int i = 0; i < amountOfCourses; i++) {
                // Calculating the final Scores and display all of the courses' information
                courses[i].initArrays();
                courses[i].calculateFinalScore();
                courses[i].display();
            }
        }

        // If there is only one course to check:
        else if (amountOfCourses == 1){
            System.out.println("Enter the course name: ");
            String course1 = scan.nextLine();
            // Receiving all of the variables needed for the constructor and initializing the object
            double attendance, finalExam, percentAttendance, percentFinal, percentHW, percentQuiz, percentExam;
            int quizCount, examCount, hwCount;
            System.out.println("How many total quizzes, exams, and homeworks have been assigned to this course?");
            System.out.println("Quiz Count: ");
            quizCount = scan.nextInt();
            System.out.println("Exam Count: ");
            examCount = scan.nextInt();
            System.out.println("Homework Count: ");
            hwCount = scan.nextInt();
            System.out.println("What is the percentage for the attendance, final, homeworks, quizzes, and exams?\tPlease write the answer in decimal form (e.g 0.25)");
            System.out.println("Attendance %: ");
            percentAttendance = scan.nextDouble();
            System.out.println("Final Exam %: ");
            percentFinal = scan.nextDouble();
            System.out.println("Homework %: ");
            percentHW = scan.nextDouble();
            System.out.println("Quiz %: ");
            percentQuiz = scan.nextDouble();
            System.out.println("Exam %: ");
            percentExam = scan.nextDouble();
            System.out.println("What was the final exam score: ");
            finalExam = scan.nextDouble();
            System.out.println("What is the attendance grade receieved: ");
            attendance = scan.nextDouble();

            // Creating the object for this course, calculating the final Score, and display the course's information
            FinalGradeCalculator singleCourse = new FinalGradeCalculator(name, course1, attendance, finalExam, percentAttendance, percentFinal, percentHW, percentQuiz, percentExam, quizCount, examCount, hwCount);
            singleCourse.initArrays();
            singleCourse.calculateFinalScore();
            singleCourse.display();
        }

        // If the amount of courses set is less than 1 (0):
        else {
            System.out.println("At least one course is needed to use the system.");
        }

        System.out.println("Thank you for using my final grade calculator!");
        return;
    }

    public static void main(String[] args) {
        System.out.println("Welcome and thank you for using my final grade calculator! Please enter the needed information below. Modify the percentages as needed.");
        runCalculator();
    }
}