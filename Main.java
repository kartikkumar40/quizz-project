import java.util.Scanner;

public class Main {

    // -------- STUDENT DATA --------
    static Student[] students = {
        new Student("Kartik Kumar",  "STU001", "pass123"),
        new Student("Kawish Zia",    "STU002", "pass456"),
        new Student("Mubeen Ahmed",  "STU003", "pass789"),
        new Student("Syed Hamza",    "STU004", "pass321"),
        new Student("M. Marij",      "STU005", "pass654")
    };

    // -------- QUIZ QUESTIONS --------
    static Question[] questions = {
        new Question("What does OOP stand for?",
            "Open Online Platform", "Object-Oriented Programming", "Ordered Output Process", "None of these", 2),
        new Question("Which keyword creates an object in Java?",
            "create", "object", "new", "make", 3),
        new Question("What is the default value of an int in Java?",
            "null", "1", "0", "-1", 3),
        new Question("Which of these is NOT a primitive type in Java?",
            "int", "boolean", "String", "char", 3),
        new Question("What does JVM stand for?",
            "Java Visual Module", "Java Version Manager", "Java Virtual Machine", "None", 3),
        new Question("Which method is the entry point of a Java program?",
            "start()", "run()", "init()", "main()", 4),
        new Question("What is encapsulation?",
            "Hiding data using access modifiers", "Inheriting from a class", "Using multiple classes", "None", 1),
        new Question("Which loop always runs at least once?",
            "for", "while", "do-while", "foreach", 3),
        new Question("What does 'extends' do in Java?",
            "Implements an interface", "Inherits a class", "Creates an object", "None", 2),
        new Question("What is a constructor?",
            "Destroys an object", "A special method to initialize objects", "A loop", "None", 2),
        new Question("Which data structure stores key-value pairs in Java?",
            "ArrayList", "Array", "HashMap", "Stack", 3),
        new Question("What is polymorphism?",
            "Multiple forms of a method/object", "Single class only", "Static methods", "None", 1),
        new Question("Which access modifier makes a member accessible everywhere?",
            "private", "protected", "default", "public", 4),
        new Question("What is the size of an int in Java?",
            "8 bits", "16 bits", "32 bits", "64 bits", 3),
        new Question("What does 'static' mean in Java?",
            "Belongs to an instance", "Belongs to the class", "Cannot be changed", "None", 2),
        new Question("Which exception is thrown when dividing by zero?",
            "NullPointerException", "IOException", "ArithmeticException", "ClassCastException", 3),
        new Question("What is inheritance in Java?",
            "Creating objects", "Hiding methods", "One class getting properties of another", "None", 3),
        new Question("Which collection allows duplicate elements?",
            "Set", "HashSet", "TreeSet", "ArrayList", 4),
        new Question("What is an interface in Java?",
            "A class with all methods implemented", "A blueprint with abstract methods", "A variable type", "None", 2),
        new Question("What is the correct way to print in Java?",
            "print()", "echo()", "System.out.println()", "console.log()", 3)
    };

    static Scanner scanner = new Scanner(System.in);
    static int[] userAnswers = new int[20];

    public static void main(String[] args) {
        printHeader();
        Student student = login();
        if (student == null) {
            System.out.println("Too many failed attempts. Exiting.");
            return;
        }
        startQuiz(student);
    }

    // -------- HEADER --------
    static void printHeader() {
        System.out.println("============================================");
        System.out.println("       STUDENT QUIZ PORTAL - Java           ");
        System.out.println("      Programming Fundamentals Project       ");
        System.out.println("============================================");
        System.out.println();
    }

    // -------- LOGIN --------
    static Student login() {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter University ID : ");
            String id = scanner.nextLine().trim();
            System.out.print("Enter Password      : ");
            String pass = scanner.nextLine().trim();

            for (int i = 0; i < students.length; i++) {
                if (students[i].universityId.equals(id) && students[i].password.equals(pass)) {
                    System.out.println();
                    System.out.println("Login Successful! Welcome, " + students[i].name + "!");
                    System.out.println("--------------------------------------------");
                    return students[i];
                }
            }
            attempts++;
            System.out.println("Wrong ID or Password. Attempts left: " + (3 - attempts));
            System.out.println();
        }
        return null;
    }

    // -------- QUIZ --------
    static void startQuiz(Student student) {
        System.out.println();
        System.out.println("Quiz is starting! Total Questions: 20");
        System.out.println("Enter 1, 2, 3, or 4 for your answer.");
        System.out.println("============================================");
        System.out.println();

        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            System.out.println("Question " + (i + 1) + " of 20:");
            System.out.println(q.questionText);
            System.out.println("  1. " + q.optionA);
            System.out.println("  2. " + q.optionB);
            System.out.println("  3. " + q.optionC);
            System.out.println("  4. " + q.optionD);
            System.out.print("Your Answer: ");

            int answer = 0;
            while (answer < 1 || answer > 4) {
                try {
                    answer = Integer.parseInt(scanner.nextLine().trim());
                    if (answer < 1 || answer > 4) {
                        System.out.print("Please enter 1, 2, 3 or 4: ");
                    }
                } catch (Exception e) {
                    System.out.print("Please enter 1, 2, 3 or 4: ");
                }
            }

            userAnswers[i] = answer;
            System.out.println();
        }

        showResult(student);
    }

    // -------- RESULT --------
    static void showResult(Student student) {
        int correct = 0;
        int wrong = 0;

        for (int i = 0; i < questions.length; i++) {
            if (userAnswers[i] == questions[i].correctAnswer) {
                correct++;
            } else {
                wrong++;
            }
        }

        double percentage = (correct * 100.0) / questions.length;
        String grade;
        if (percentage >= 90) grade = "A+";
        else if (percentage >= 80) grade = "A";
        else if (percentage >= 70) grade = "B";
        else if (percentage >= 60) grade = "C";
        else grade = "F";

        System.out.println("============================================");
        System.out.println("                QUIZ RESULT                 ");
        System.out.println("============================================");
        System.out.println("Student    : " + student.name);
        System.out.println("Student ID : " + student.universityId);
        System.out.println("--------------------------------------------");
        System.out.println("Correct    : " + correct + " / 20");
        System.out.println("Wrong      : " + wrong + " / 20");
        System.out.printf ("Percentage : %.1f%%\n", percentage);
        System.out.println("Grade      : " + grade);
        System.out.println("============================================");

        System.out.println();
        System.out.print("Do you want to review your answers? (yes/no): ");
        String choice = scanner.nextLine().trim().toLowerCase();

        if (choice.equals("yes")) {
            reviewAnswers();
        }

        System.out.println();
        System.out.println("Thank you for using the Student Quiz Portal!");
        System.out.println("============================================");
    }

    // -------- REVIEW --------
    static void reviewAnswers() {
        System.out.println();
        System.out.println("============================================");
        System.out.println("             ANSWER REVIEW                  ");
        System.out.println("============================================");

        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            boolean isCorrect = userAnswers[i] == q.correctAnswer;
            String status = isCorrect ? "CORRECT" : "WRONG";
            String yourAns = getOptionText(q, userAnswers[i]);
            String correctAns = getOptionText(q, q.correctAnswer);

            System.out.println("Q" + (i + 1) + ": " + q.questionText);
            System.out.println("   Your Answer   : " + yourAns);
            if (!isCorrect) {
                System.out.println("   Correct Answer: " + correctAns);
            }
            System.out.println("   Status        : " + status);
            System.out.println();
        }
    }

    // -------- HELPER: Get option text --------
    static String getOptionText(Question q, int option) {
        if (option == 1) return q.optionA;
        if (option == 2) return q.optionB;
        if (option == 3) return q.optionC;
        if (option == 4) return q.optionD;
        return "Not answered";
    }
}
