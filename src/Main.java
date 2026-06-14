import java.util.*;
class BrowserHistory {




    private Stack<String> backStack;
    private Stack<String> forwardStack;

    private ArrayList<String> bookmarks;
    private ArrayList<String> historyLog;
    private String currentPage;

    // Constructor
    public BrowserHistory() {
        //Back history ke liye empty stack bana rahe hain.
        backStack = new Stack<>();
        forwardStack = new Stack<>();
        bookmarks = new ArrayList<>();
        historyLog = new ArrayList<>();
        currentPage = "";
    }


    public void visit(String url) {


        if (!currentPage.equals("")) {
            backStack.push(currentPage);
        }





        currentPage = url;
        forwardStack.clear();


        historyLog.add(url);

        System.out.println("\n[VISIT] " + currentPage);
    }


    public void back() {
        if (backStack.isEmpty()) {

            System.out.println("\n[BACK] No history available");
            return;
        }
        // jo current m h forward kro
        forwardStack.push(currentPage);

        currentPage = backStack.pop();
        System.out.println("\n[BACK] Current Page: " + currentPage); }

    public void forward() {

        if (forwardStack.isEmpty()) {
            System.out.println("\n[FORWARD] No forward history");
            return;
        }

        backStack.push(currentPage);
        currentPage = forwardStack.pop();

        System.out.println("\n[FORWARD] Current Page: " + currentPage);
    }


    public void addBookmark() {

        if (!currentPage.equals("")) {
            bookmarks.add(currentPage);
            System.out.println("\n[BOOKMARK] Added: " + currentPage);
        }
    }


    public void showHistory() {

        System.out.println("\n==============================");
        System.out.println("        HISTORY STACKS        ");
        System.out.println("==============================");

        System.out.println("Back Stack    : " + backStack);
        System.out.println("Current Page  : " + currentPage);
        System.out.println("Forward Stack : " + forwardStack);

        System.out.println("==============================");
    }



    public void showBookmarks() {


        System.out.println("\n==============================");
        System.out.println("         BOOKMARKS            ");
        System.out.println("==============================");

        if (bookmarks.isEmpty()) {
            System.out.println("No bookmarks found");
        } else {
            for (int i = 0; i < bookmarks.size(); i++) {
                System.out.println((i + 1) + ". " + bookmarks.get(i));
            }
        }

        System.out.println("==============================");
    }


    public void showVisitLog() {

        System.out.println("\n==============================");
        System.out.println("         VISIT LOG            ");
        System.out.println("==============================");
        //historyLog ke andar jitni websites hain, un sab ko ek ek karke uthao”

        for (String site : historyLog) {
            System.out.println(site);
        }

        System.out.println("==============================");
    }


    public void clearHistory() {

        backStack.clear();
        forwardStack.clear();
        historyLog.clear();
        currentPage = "";

        System.out.println("\n[INFO] All history cleared!");
    }


    public void printRecursively(int index) {
        //Ye function history ko recursion (apne aap ko call karke) print karta hai.

        if (index == historyLog.size()) {
            return;
        }


        System.out.println(historyLog.get(index));


        printRecursively(index + 1);
    }

    // Getter for history log
    public ArrayList<String> getHistoryLog() {
        return historyLog;
    }
}


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BrowserHistory browser = new BrowserHistory();

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println("   BROWSER HISTORY SIMULATOR");
            System.out.println("==================================");
            System.out.println("1. Visit Website");
            System.out.println("2. Back");
            System.out.println("3. Forward");
            System.out.println("4. Show History");
            System.out.println("5. Add Bookmark");
            System.out.println("6. Show Bookmarks");
            System.out.println("7. Show Visit Log");
            System.out.println("8. Recursive History Print");
            System.out.println("9. Clear History");
            System.out.println("10. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter website name: ");
                    String site = sc.nextLine();
                    browser.visit(site);
                    break;

                case 2:
                    browser.back();
                    break;

                case 3:
                    browser.forward();
                    break;

                case 4:
                    browser.showHistory();
                    break;

                case 5:
                    browser.addBookmark();
                    break;

                case 6:
                    browser.showBookmarks();
                    break;

                case 7:
                    browser.showVisitLog();
                    break;

                case 8:
                    System.out.println("\n--- Recursive History ---");
                    browser.printRecursively(0);
                    break;

                case 9:
                    browser.clearHistory();
                    break;

                case 10:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 10);

        sc.close();
    }
}



