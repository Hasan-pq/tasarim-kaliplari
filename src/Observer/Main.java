package Observer;

public class Main {

    public static void main(String[] args) {
        NewsAgent newsAgent = new NewsAgent();

        User user1 = new User("Alice");
        User user2 = new User("Bob");

        newsAgent.addObserver(user1);
        newsAgent.addObserver(user2);

        newsAgent.notifyObservers("Breaking news!");
    }
}
