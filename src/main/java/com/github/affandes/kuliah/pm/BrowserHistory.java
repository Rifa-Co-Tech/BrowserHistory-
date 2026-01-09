import java.util.Stack;

public class BrowserHistory {

    private Stack<String> history = new Stack<>();

    public void browse(String url) {
        history.push(url);
        System.out.println("Membuka: " + url);
    }

    public void view() {
        if (history.isEmpty()) {
            System.out.println("History kosong.");
            return;
        }

        System.out.println("=== History Browser (Terbaru) ===");
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println("- " + history.get(i));
        }
    }

    public void back() {
        if (history.isEmpty()) {
            System.out.println("Tidak ada halaman untuk kembali.");
            return;
        }

        String last = history.pop();
        System.out.println("Kembali dari: " + last);

        if (!history.isEmpty()) {
            System.out.println("Sekarang di: " + history.peek());
        } else {
            System.out.println("Tidak ada halaman tersisa.");
        }
    }

    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();

        browser.browse("google.com");
        browser.browse("youtube.com");
        browser.browse("github.com");

        System.out.println();
        browser.view();

        System.out.println();
        browser.back();

        System.out.println();
        browser.view();
    }
}
