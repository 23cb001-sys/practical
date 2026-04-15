import java.io.IOException;

public class pra { // Changed from QuickGit to pra
    public static void main(String[] args) throws IOException, InterruptedException {
        
        new ProcessBuilder("git", "add", ".").inheritIO().start().waitFor();
        new ProcessBuilder("git", "commit", "-m", "Simple update").inheritIO().start().waitFor();
        new ProcessBuilder("git", "push").inheritIO().start().waitFor();

        System.out.println("Git operations complete.");
    }
}