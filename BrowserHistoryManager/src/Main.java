public class Main {


    static class PageNode{
        String url;
        PageNode next;
        PageNode prev;

        public PageNode(String url){
            this.url = url;
            this.next = null;
            this.prev = null;
        }
    }

    static class Browser{

        PageNode head;
        PageNode current;

        public void visit(String url){
            PageNode newPage = new PageNode(url);

            if (head == null){
                head = newPage;
                current = newPage;
                return;
            }

            //delete all forward history
            current.next = null;

            //linking the new page
            newPage.prev = current;
            current.next = newPage;

            //moving the current page to new page
            current = newPage;
        }

        public void back(){
            if (current.prev == null) {
                System.out.println("No previous page");
                return;
            }
            current = current.prev;
            System.out.println("Current page: " + current.url);
        }

        public void forward(){
            if (current.next == null) {
                System.out.println("No previous page");
                return;
            }
            current = current.next;
            System.out.println("Current page: " + current.url);
        }

        public void getCurrentPage(){
            if (current != null) {
                System.out.println("Current page: " + current.url);
            }
        }

        public void displayHistory(){
            PageNode temp = head;

            while (temp != null) {
                if (temp == current) {
                    System.out.print("[" + temp.url + "] -> ");
                } else {
                    System.out.print(temp.url + " -> ");
                }

                temp = temp.next;
            }
            System.out.println("null");
        }

    }

    public static void main(String[] args) {
        Browser browser = new Browser();

        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.visit("github.com");

        System.out.println("\nInitial History:");
        browser.displayHistory();

        // 🔹 Go back twice
        System.out.println("\nGoing back:");
        browser.back();
        browser.back();

        // 🔹 Check current page
        System.out.println("\nCheck current page:");
        browser.getCurrentPage();

        // 🔹 Go forward
        System.out.println("\nGoing forward:");
        browser.forward();

        // 🔹 Visit new page (this should delete forward history)
        System.out.println("\nVisit new page:");
        browser.visit("stackoverflow.com");

        // 🔹 Try going forward again (should fail)
        System.out.println("\nTrying forward again:");
        browser.forward();

        // 🔹 Final history
        System.out.println("\nFinal History:");
        browser.displayHistory();
    }
}