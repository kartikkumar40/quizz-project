public class Question {
    String questionText;
    String optionA;
    String optionB;
    String optionC;
    String optionD;
    int correctAnswer; // 1=A, 2=B, 3=C, 4=D

    Question(String questionText, String optionA, String optionB, String optionC, String optionD, int correctAnswer) {
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
    }
}
