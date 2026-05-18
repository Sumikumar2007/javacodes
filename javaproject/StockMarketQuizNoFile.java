import java.io.*;
import java.util.*;

// User class to store user details (No Serializable needed here)
class User {
    private String username;
    private String password;
    private int score;

    public User(String username, String password, int score) {
        this.username = username;
        this.password = password;
        this.score = score;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}

// Question class to store quiz questions and options
class Question {
    String question;
    String[] options;
    String answer;

    public Question(String question, String[] options, String answer) {
        this.question = question;
        this.options = options;
        this.answer = answer;
    }
}

public class StockMarketQuizNoFile {
    // Runtime memory lists - Data sirf tab tak rahega jab tak program chal raha hai
    private static List<User> userList = new ArrayList<>();
    private static List<Question> quizQuestions = new ArrayList<>();

    // 1. Method to display rules
    private static void about() {
        System.out.println("This is a text based stock market quiz game \n");
        System.out.println("This is for educational purpose only\n ");
        System.out.println(" - Here are some game rules : \n");
        System.out.println(" -> Here you got a question and its four options\n");
        System.out.println(" -> You have to give your answer from those four options by writing it \n");
        System.out.println(" -> If you give right answer you will get +10 score points");
    }

    // 2. Register User Method (Data goes into RAM list)
    private static void register(Scanner sc) {
        System.out.println("----NEW USER REGISTER----\n\n");
        System.out.print("Enter your desired username: ");
        String username = sc.nextLine().trim();
        System.out.print("Enter your desired password: ");
        String password = sc.nextLine().trim();

        // Check if username already exists in the list
        for (User user : userList) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username already exists.\n Please choose another");
                return;
            }
        }

        User newUser = new User(username, password, 0);
        userList.add(newUser); // Temporary list mein save ho gaya
        System.out.println("Registration Successful !!");
    }

    // 3. User Login Method
    private static User login(Scanner sc) {
        System.out.println("----USER LOGIN----");
        System.out.print("Enter your registered Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Enter your password: ");
        String password = sc.nextLine().trim();

        for (User user : userList) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        System.out.println("Invalid username or password");
        return null;
    }

    // 4. Quiz Engine Method
    private static int runQuiz(Scanner sc) {
        System.out.println("----STOCK MARKET QUIZ----");
        int score = 0;
        for (Question q : quizQuestions) {
            System.out.println("\n" + q.question);
            for (String opt : q.options) {
                System.out.println(opt);
            }
            System.out.print("Enter your answer in (A/B/C/D): ");
            String userAns = sc.nextLine().trim().toUpperCase();
            if (userAns.equals(q.answer)) {
                System.out.println("Hurray !! Right answer");
                score += 10;
            } else {
                System.out.println("OOPS !! Wrong answer");
            }
        }
        System.out.println("\n Your score:" + score + "/" + (quizQuestions.size() * 10));
        return score;
    }

    // 5. Initialize Questions Method
    private static void initQuestions() {
        quizQuestions.add(new Question("What does IPO stand for?", new String[] {
                "(A) Internal Portfolio Option", "(B) Investment Portfolio Outlook",
                "(C) Initial Public Offering", "(D) Income Producing Organisation"
        }, "C"));

        quizQuestions.add(new Question("How many stock exchanges are there in India?", new String[] {
                "(A) 3", "(B) 5", "(C) 1", "(D) 2"
        }, "D"));

        quizQuestions.add(new Question("Which is the first stock exchange of Asia?", new String[] {
                "(A) Shanghai Stock Exchange (China)", "(B) Tokyo Stock Exchange (Japan)",
                "(C) Bombay Stock Exchange (India)", "(D) Saudi Exchange (Saudi Arabia)"
        }, "C"));

        quizQuestions.add(new Question("Which was the first Indian bank listed on the New York Stock Exchange (NYSE)?",
                new String[] {
                        "(A) SBI", "(B) ICICI", "(C) HDFC", "(D) RBI"
                }, "B"));

        quizQuestions.add(new Question("NASDAQ index belongs to which country?", new String[] {
                "(A) USA", "(B) Africa", "(C) India", "(D) China"
        }, "A"));

        quizQuestions.add(new Question("Which of the following is India's first stock index?", new String[] {
                "(A) Nifty", "(B) Sensex", "(C) Nasdaq", "(D) Mutual Funds"
        }, "B"));

        quizQuestions.add(new Question("Sensex is the stock index of which stock exchange?", new String[] {
                "(A) Bombay Stock Exchange (BSE)", "(B) National Stock Exchange (NSE)",
                "(C) Shanghai Stock Exchange (SSE)", "(D) Tokyo Stock Exchange (TSE)"
        }, "A"));

        quizQuestions.add(new Question("What is the full form of SENSEX?", new String[] {
                "(A) Sensitive Index of Bombay Stock Exchange", "(B) Sensitive Index of National Stock Exchange",
                "(C) Indian Sectorial Index", "(D) Government"
        }, "A"));
    }

    // MAIN METHOD (Sabse end mein)
    public static void main(String[] args) {
        initQuestions(); // Questions load ho gaye
        about(); // Rules print ho gaye

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nMAIN MENU\n 1. REGISTER(If new user)\n 2. LOGIN & PLAY\n 3. EXIT ");
            System.out.print("Enter your choice between (1-3) : ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("LAADLE AUKAAT MEI");
                continue;
            }

            if (choice == 1) {
                register(sc);
            } else if (choice == 2) {
                User loggedInUser = login(sc);
                if (loggedInUser != null) {
                    System.out.println("Welcome " + loggedInUser.getUsername() + " to the Quiz Game");
                    int score = runQuiz(sc);

                    if (score > loggedInUser.getScore()) {
                        loggedInUser.setScore(score); // Score updated only in RAM list
                        System.out.println("New High Score! Your best score is now: " + loggedInUser.getScore());
                    } else {
                        System.out.println("Your best score remains: " + loggedInUser.getScore());
                    }
                    break;
                }
            } else if (choice == 3) {
                System.out.println("Thank you for your time");
                break;
            } else {
                System.out.println("LAADLE AUKAAT MEI");
            }
        }
        sc.close();
    }
}