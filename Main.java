import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // ANSI color codes untuk tampilan warna
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";
    private static final String BOLD = "\u001B[1m";
    
    private static Scanner scanner = new Scanner(System.in);
    private static List<Integer> scoreHistory = new ArrayList<>();
    
    public static void main(String[] args) {
        clearScreen();
        showWelcomeAnimation();
        
        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = getMenuChoice();
            
            switch (choice) {
                case 1:
                    playQuiz();
                    break;
                case 2:
                    showInstructions();
                    break;
                case 3:
                    showScoreHistory();
                    break;
                case 4:
                    showAbout();
                    break;
                case 5:
                    showExitMessage();
                    running = false;
                    break;
                default:
                    System.out.println(RED + "❌ Pilihan tidak valid!" + RESET);
                    pause();
            }
        }
        
        scanner.close();
    }
    
    private static void showWelcomeAnimation() {
        String[] frames = {
            "█▒▒▒▒▒▒▒▒▒",
            "███▒▒▒▒▒▒▒",
            "█████▒▒▒▒▒",
            "███████▒▒▒",
            "█████████▒",
            "██████████"
        };
        
        System.out.println(CYAN + BOLD);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║                                        ║");
        System.out.println("║      🎮 YES/NO QUIZ APPLICATION 🎮     ║");
        System.out.println("║                                        ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(RESET);
        
        System.out.print(YELLOW + "Loading ");
        for (String frame : frames) {
            System.out.print("\r" + YELLOW + "Loading " + frame);
            sleep(150);
        }
        System.out.println(GREEN + " ✓ Complete!" + RESET);
        sleep(500);
    }
    
    private static void showMainMenu() {
        clearScreen();
        System.out.println(CYAN + "╔════════════════════════════════════════╗");
        System.out.println("║            📋 MENU UTAMA 📋            ║");
        System.out.println("╚════════════════════════════════════════╝" + RESET);
        System.out.println();
        System.out.println(YELLOW + "  [1]" + WHITE + " 🎯 Mulai Kuis");
        System.out.println(YELLOW + "  [2]" + WHITE + " 📖 Instruksi");
        System.out.println(YELLOW + "  [3]" + WHITE + " 📊 Riwayat Skor");
        System.out.println(YELLOW + "  [4]" + WHITE + " ℹ️  Tentang");
        System.out.println(YELLOW + "  [5]" + WHITE + " 🚪 Keluar");
        System.out.println(RESET);
        System.out.println(CYAN + "╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌" + RESET);
    }
    
    private static int getMenuChoice() {
        System.out.print(PURPLE + "➤ Pilihan Anda: " + RESET);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void playQuiz() {
        clearScreen();
        System.out.println(GREEN + BOLD);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║          🎮 MULAI KUIS! 🎮             ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(RESET);
        
        // Daftar pertanyaan
        Question[] questions = {
            new Question("Apakah matahari terbit dari timur?", true),
            new Question("Apakah air mendidih pada suhu 50°C?", false),
            new Question("Apakah Indonesia adalah negara kepulauan?", true),
            new Question("Apakah ikan bisa hidup di darat?", false),
            new Question("Apakah bumi itu bulat?", true),
            new Question("Apakah 2 + 2 = 5?", false),
            new Question("Apakah bulan memiliki cahaya sendiri?", false),
            new Question("Apakah coklat terbuat dari biji kakao?", true),
            new Question("Apakah penyu adalah mamalia?", false),
            new Question("Apakah Paris adalah ibukota Prancis?", true)
        };
        
        int score = 0;
        int questionNumber = 1;
        
        for (Question q : questions) {
            System.out.println(CYAN + "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
            System.out.println(YELLOW + "Pertanyaan " + questionNumber + "/" + questions.length + RESET);
            System.out.println(WHITE + BOLD + q.getText() + RESET);
            System.out.println(CYAN + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
            
            System.out.print(PURPLE + "➤ Jawaban (yes/no): " + RESET);
            String answer = scanner.nextLine().toLowerCase().trim();
            
            boolean userAnswer;
            if (answer.equals("yes") || answer.equals("ya") || answer.equals("y")) {
                userAnswer = true;
            } else if (answer.equals("no") || answer.equals("tidak") || answer.equals("n")) {
                userAnswer = false;
            } else {
                System.out.println(RED + "⚠️  Jawaban tidak valid! Dihitung salah." + RESET);
                sleep(1000);
                questionNumber++;
                continue;
            }
            
            if (userAnswer == q.getAnswer()) {
                score++;
                System.out.println(GREEN + "✓✓✓ BENAR! Mantap! ✓✓✓" + RESET);
                showConfetti();
            } else {
                System.out.println(RED + "✗✗✗ SALAH! " + RESET);
                System.out.println(YELLOW + "Jawaban yang benar: " + (q.getAnswer() ? "YES" : "NO") + RESET);
            }
            
            sleep(1500);
            questionNumber++;
        }
        
        // Tampilkan hasil
        showResults(score, questions.length);
        scoreHistory.add(score);
        
        System.out.println(CYAN + "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
        pause();
    }
    
    private static void showResults(int score, int total) {
        clearScreen();
        double percentage = (double) score / total * 100;
        
        System.out.println(PURPLE + BOLD);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║          🏆 HASIL KUIS 🏆              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(RESET);
        
        // Progress bar
        System.out.print(WHITE + "Skor Anda: " + RESET);
        showProgressBar(score, total);
        
        System.out.println(YELLOW + "\n📊 Skor: " + BOLD + score + "/" + total + RESET);
        System.out.println(YELLOW + "📈 Persentase: " + BOLD + String.format("%.1f", percentage) + "%" + RESET);
        
        // Rating
        System.out.print(YELLOW + "⭐ Rating: " + RESET);
        if (percentage >= 90) {
            System.out.println(GREEN + BOLD + "SEMPURNA! 🌟🌟🌟" + RESET);
        } else if (percentage >= 80) {
            System.out.println(GREEN + BOLD + "SANGAT BAIK! 🌟🌟" + RESET);
        } else if (percentage >= 70) {
            System.out.println(CYAN + BOLD + "BAIK! 🌟" + RESET);
        } else if (percentage >= 60) {
            System.out.println(YELLOW + BOLD + "CUKUP! 👍" + RESET);
        } else {
            System.out.println(RED + BOLD + "PERLU BELAJAR LAGI! 📚" + RESET);
        }
        
        // Motivasi
        System.out.println();
        if (percentage >= 80) {
            System.out.println(GREEN + "💬 \"Luar biasa! Kamu memang jenius!\" 🎉" + RESET);
        } else if (percentage >= 60) {
            System.out.println(CYAN + "💬 \"Bagus! Terus tingkatkan ya!\" 💪" + RESET);
        } else {
            System.out.println(YELLOW + "💬 \"Jangan menyerah! Practice makes perfect!\" 🚀" + RESET);
        }
    }
    
    private static void showProgressBar(int current, int total) {
        int barLength = 30;
        int filled = (int) ((double) current / total * barLength);
        
        System.out.print("[");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                System.out.print(GREEN + "█" + RESET);
            } else {
                System.out.print(WHITE + "░" + RESET);
            }
        }
        System.out.println("]");
    }
    
    private static void showConfetti() {
        String[] confetti = {"🎉", "✨", "🎊", "⭐"};
        System.out.print("   ");
        for (int i = 0; i < 5; i++) {
            System.out.print(confetti[i % confetti.length] + " ");
        }
        System.out.println();
    }
    
    private static void showInstructions() {
        clearScreen();
        System.out.println(BLUE + BOLD);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║          📖 INSTRUKSI 📖               ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(RESET);
        
        System.out.println(WHITE + "\n📌 Cara Bermain:");
        System.out.println("   • Baca pertanyaan dengan teliti");
        System.out.println("   • Jawab dengan 'yes' atau 'no'");
        System.out.println("   • Anda juga bisa menggunakan 'ya' atau 'tidak'");
        System.out.println("   • Setiap jawaban benar mendapat 1 poin");
        System.out.println("   • Tidak ada pengurangan nilai untuk jawaban salah");
        
        System.out.println(WHITE + "\n🎯 Tips:");
        System.out.println("   • Pikirkan baik-baik sebelum menjawab");
        System.out.println("   • Percaya pada intuisi Anda");
        System.out.println("   • Jangan terburu-buru");
        
        System.out.println(WHITE + "\n⭐ Penilaian:");
        System.out.println("   • 90-100% = " + GREEN + "SEMPURNA 🌟🌟🌟" + RESET);
        System.out.println("   • 80-89%  = " + GREEN + "SANGAT BAIK 🌟🌟" + RESET);
        System.out.println("   • 70-79%  = " + CYAN + "BAIK 🌟" + RESET);
        System.out.println("   • 60-69%  = " + YELLOW + "CUKUP 👍" + RESET);
        System.out.println("   • <60%    = " + RED + "PERLU BELAJAR 📚" + RESET);
        
        System.out.println(CYAN + "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
        pause();
    }
    
    private static void showScoreHistory() {
        clearScreen();
        System.out.println(YELLOW + BOLD);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║        📊 RIWAYAT SKOR 📊              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(RESET);
        
        if (scoreHistory.isEmpty()) {
            System.out.println(RED + "\n❌ Belum ada riwayat skor." + RESET);
            System.out.println(YELLOW + "💡 Mainkan kuis terlebih dahulu!" + RESET);
        } else {
            System.out.println(WHITE + "\n📝 Skor dari permainan sebelumnya:\n" + RESET);
            
            int gameNumber = 1;
            int totalScore = 0;
            for (Integer score : scoreHistory) {
                System.out.println(CYAN + "   Game " + gameNumber + ": " + GREEN + BOLD + score + "/10" + RESET);
                totalScore += score;
                gameNumber++;
            }
            
            double average = (double) totalScore / scoreHistory.size();
            System.out.println(YELLOW + "\n📊 Rata-rata: " + BOLD + String.format("%.1f", average) + "/10" + RESET);
            
            int highest = scoreHistory.stream().max(Integer::compare).orElse(0);
            System.out.println(GREEN + "🏆 Skor Tertinggi: " + BOLD + highest + "/10" + RESET);
        }
        
        System.out.println(CYAN + "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
        pause();
    }
    
    private static void showAbout() {
        clearScreen();
        System.out.println(PURPLE + BOLD);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║           ℹ️  TENTANG ℹ️                ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(RESET);
        
        System.out.println(WHITE + "\n🎮 Aplikasi: " + CYAN + BOLD + "Yes/No Quiz Game" + RESET);
        System.out.println(WHITE + "📅 Versi: " + CYAN + BOLD + "2.0" + RESET);
        System.out.println(WHITE + "👨‍💻 Dibuat dengan: " + CYAN + BOLD + "Java" + RESET);
        System.out.println(WHITE + "🎯 Tujuan: " + CYAN + "Aplikasi kuis interaktif untuk mengasah pengetahuan" + RESET);
        
        System.out.println(WHITE + "\n✨ Fitur:");
        System.out.println("   • Menu interaktif dengan warna");
        System.out.println("   • 10 pertanyaan pengetahuan umum");
        System.out.println("   • Sistem scoring otomatis");
        System.out.println("   • Riwayat skor");
        System.out.println("   • Animasi dan efek visual");
        
        System.out.println(GREEN + "\n💚 Terima kasih telah menggunakan aplikasi ini!" + RESET);
        System.out.println(YELLOW + "🌟 Selamat bermain dan semoga berhasil!" + RESET);
        
        System.out.println(CYAN + "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
        pause();
    }
    // 
    private static void showExitMessage() {
        clearScreen();
        System.out.println(CYAN + BOLD);
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║                                        ║");
        System.out.println("║         👋 TERIMA KASIH! 👋            ║");
        System.out.println("║                                        ║");
        System.out.println("║    Sampai jumpa lagi! See you! 🌟     ║");
        System.out.println("║                                        ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(RESET);
    }
    
    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    private static void pause() {
        System.out.print(YELLOW + "\nTekan ENTER untuk melanjutkan..." + RESET);
        scanner.nextLine();
    }
    
    private static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

// Class untuk Question
class Question {
    private String text;
    private boolean answer;
    
    public Question(String text, boolean answer) {
        this.text = text;
        this.answer = answer;
    }
    
    public String getText() {
        return text;
    }
    
    public boolean getAnswer() {
        return answer;
    }
}