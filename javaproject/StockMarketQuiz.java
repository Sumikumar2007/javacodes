import java.io.*;
import java.util.*;

// User class to store user details and support serialization
class User implements Serializable {
    private static final long serialVersionUID = 1L;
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

public class StockMarketQuiz {
    // File ka naam yahan 'user_data.dat' set kiya hai
    private static final String FILE_NAME = "user_data.dat";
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

    // 2. Reading Binary File (Deserialization - Equivalent to pickle.load)
    @SuppressWarnings("unchecked")
    private static void loadUsers() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            userList = new ArrayList<>();
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            userList = (List<User>) ois.readObject();
        } catch (Exception e) {
            userList = new ArrayList<>();
        }
    }

    // 3. Writing Binary File (Serialization - Equivalent to pickle.dump)
    private static void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(userList);
        } catch (IOException e) {
            System.out.println("Error saving user data: " + e.getMessage());
        }
    }

    // 4. Register User Method
    private static void register(Scanner sc) {
        System.out.println("----NEW USER REGISTER----\n\n");
        System.out.print("Enter your desired username: ");
        String username = sc.nextLine().trim();
        System.out.print("Enter your desired password: ");
        String password = sc.nextLine().trim();

        for (User user : userList) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username already exists.\n Please choose another");
                return;
            }
        }

        User newUser = new User(username, password, 0);
        userList.add(newUser);
        saveUsers(); // Save to file_name
        System.out.println("Registration Successful !!");
    }

    // 5. User Login Method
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

    // 6. Quiz Run Engine Method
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

    // 7. Initializing Questions Method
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

    // MAIN METHOD (Ab yeh sabse neeche aa gaya hai)
    public static void main(String[] args) {
        initQuestions(); // Initialize quiz questions
        loadUsers(); // Load user data from binary file (user_data.dat)
        about(); // Show game rules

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

                    // Updating score if the new score is higher
                    if (score > loggedInUser.getScore()) {
                        loggedInUser.setScore(score);
                        saveUsers(); // Save the updated list back to the file
                        System.out.println("New High Score! Your best score is now: " + loggedInUser.getScore());
                    } else {
                        System.out.println("Your best score remains: " + loggedInUser.getScore());
                    }
                    break; // Exiting the game after playing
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