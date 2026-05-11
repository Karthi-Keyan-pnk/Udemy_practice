import java.util.Scanner;

public class QuestionService {

    Question[] question =new Question[5];

    String[] answer = new String[5];

    public QuestionService() {
        question[0] = new Question(1, "Which language is platform independent?", "Java", "C", "C++", "Python", "Java");

        question[1] = new Question(2, "Which keyword is used to inherit a class in Java?", "extends", "implements", "import", "package", "extends");

        question[2] = new Question(3, "Which data structure uses FIFO?", "Stack", "Queue", "Tree", "Graph", "Queue");

        question[3] = new Question(4, "Which method is the entry point in Java?", "start()", "run()", "main()", "init()", "main()");

        question[4] = new Question(5, "Which company developed Java?", "Microsoft", "Apple", "Sun Microsystems", "Google", "Sun Microsystems");
    }
    public void dispQuestion() {
        System.out.println(question[0].getQuestion());
    }

    public void dispAnswer() {
        System.out.println(question[0].getAnswer());
    }
    int i=0;
    public void playGame(){
        Scanner sc=new Scanner(System.in);
        for(Question q:question) {
            System.out.println(q.getQuestion());
            System.out.println(q.getOption1());
            System.out.println(q.getOption2());
            System.out.println(q.getOption3());
            System.out.println(q.getOption4());
            answer[i++]=sc.nextLine();
        }
        for(String s:answer){
            System.out.println("User Selected : "+s);
        }
        for(Question q:question) {
            System.out.println("Correct Ans: "+q.getAnswer());
        }
    }

    public void score() {
       int score=0;
        for(int j=0;j<question.length;j++){
            String ans= question[j].getAnswer().toLowerCase();
            if(ans.equals(answer[j].toLowerCase())){
                score++;
            }
        }
        System.out.println("The score is "+score);
    }
}
