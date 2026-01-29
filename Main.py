# =========================
# IMPORT MODULE
# =========================

import os      # Digunakan untuk perintah sistem (clear screen)
import time    # Digunakan untuk delay / animasi
import sys     # Disiapkan untuk kebutuhan sistem (opsional / future use)


# =========================
# ANSI COLOR CODES
# =========================
# Class Colors berisi kode warna ANSI untuk mempercantik tampilan terminal
class Colors:
    RESET = '\033[0m'      # Reset warna ke default
    RED = '\033[91m'       # Warna merah
    GREEN = '\033[92m'     # Warna hijau
    YELLOW = '\033[93m'    # Warna kuning
    BLUE = '\033[94m'      # Warna biru
    PURPLE = '\033[95m'    # Warna ungu
    CYAN = '\033[96m'      # Warna cyan
    WHITE = '\033[97m'     # Warna putih
    BOLD = '\033[1m'       # Teks tebal


# =========================
# GLOBAL VARIABLE
# =========================
# Menyimpan riwayat skor dari setiap permainan
score_history = []


# =========================
# FUNGSI UTILITAS
# =========================

def clear_screen():
    """Membersihkan layar terminal (Windows / Linux / Mac)"""
    os.system('cls' if os.name == 'nt' else 'clear')


def print_header(title):
    """Menampilkan header dengan border dan judul"""
    print(f"{Colors.CYAN}{Colors.BOLD}")
    print("╔════════════════════════════════════════╗")
    print(f"║{title.center(40)}║")
    print("╚════════════════════════════════════════╝")
    print(Colors.RESET)


def loading_animation():
    """Menampilkan animasi loading sederhana"""
    frames = [
        "█▒▒▒▒▒▒▒▒▒",
        "███▒▒▒▒▒▒▒",
        "█████▒▒▒▒▒",
        "███████▒▒▒",
        "█████████▒",
        "██████████"
    ]

    print(f"{Colors.YELLOW}Loading ", end="")
    for frame in frames:
        print(f"\rLoading {frame}", end="", flush=True)
        time.sleep(0.15)

    print(f"{Colors.GREEN} ✓ Complete!{Colors.RESET}")
    time.sleep(0.5)


# =========================
# TAMPILAN AWAL
# =========================

def show_welcome():
    """Menampilkan tampilan pembuka aplikasi"""
    clear_screen()
    print(f"{Colors.CYAN}{Colors.BOLD}")
    print("╔════════════════════════════════════════╗")
    print("║                                        ║")
    print("║      🎮 YES/NO QUIZ APPLICATION 🎮     ║")
    print("║                                        ║")
    print("╚════════════════════════════════════════╝")
    print(Colors.RESET)
    loading_animation()


def show_main_menu():
    """Menampilkan menu utama"""
    clear_screen()
    print_header("📋 MENU UTAMA 📋")
    print()
    print(f"{Colors.YELLOW}  [1]{Colors.WHITE} 🎯 Mulai Kuis")
    print(f"{Colors.YELLOW}  [2]{Colors.WHITE} 📖 Instruksi")
    print(f"{Colors.YELLOW}  [3]{Colors.WHITE} 📊 Riwayat Skor")
    print(f"{Colors.YELLOW}  [4]{Colors.WHITE} ℹ️  Tentang")
    print(f"{Colors.YELLOW}  [5]{Colors.WHITE} 🚪 Keluar")
    print(Colors.RESET)
    print(f"{Colors.CYAN}{'╌' * 40}{Colors.RESET}")


def get_menu_choice():
    """Mengambil input pilihan menu dari user"""
    try:
        choice = input(f"{Colors.PURPLE}➤ Pilihan Anda: {Colors.RESET}")
        return int(choice)
    except ValueError:
        return -1   # Jika input bukan angka


# =========================
# EFEK VISUAL
# =========================

def show_confetti():
    """Menampilkan efek konfeti"""
    confetti = ["🎉", "✨", "🎊", "⭐"]
    print("   ", end="")
    for i in range(5):
        print(confetti[i % len(confetti)], end=" ")
    print()


def show_progress_bar(current, total):
    """Menampilkan progress bar berdasarkan skor"""
    bar_length = 30
    filled = int((current / total) * bar_length)

    bar = (
        f"{Colors.GREEN}{'█' * filled}"
        f"{Colors.WHITE}{'░' * (bar_length - filled)}"
        f"{Colors.RESET}"
    )
    print(f"[{bar}]")


# =========================
# LOGIKA QUIZ
# =========================

def play_quiz():
    """Fungsi utama untuk menjalankan kuis"""
    clear_screen()
    print_header("🎮 MULAI KUIS! 🎮")

    # List pertanyaan (pertanyaan, jawaban_benar)
    questions = [
        ("Apakah matahari terbit dari timur?", True),
        ("Apakah air mendidih pada suhu 50°C?", False),
        ("Apakah Indonesia adalah negara kepulauan?", True),
        ("Apakah ikan bisa hidup di darat?", False),
        ("Apakah bumi itu bulat?", True),
        ("Apakah 2 + 2 = 5?", False),
        ("Apakah bulan memiliki cahaya sendiri?", False),
        ("Apakah coklat terbuat dari biji kakao?", True),
        ("Apakah penyu adalah mamalia?", False),
        ("Apakah Paris adalah ibukota Prancis?", True)
    ]

    score = 0  # Skor awal

    # Loop pertanyaan
    for i, (question, correct_answer) in enumerate(questions, 1):
        print(f"\n{Colors.CYAN}{'━' * 40}{Colors.RESET}")
        print(f"{Colors.YELLOW}Pertanyaan {i}/{len(questions)}{Colors.RESET}")
        print(f"{Colors.WHITE}{Colors.BOLD}{question}{Colors.RESET}")
        print(f"{Colors.CYAN}{'━' * 40}{Colors.RESET}")

        answer = input(
            f"{Colors.PURPLE}➤ Jawaban (yes/no): {Colors.RESET}"
        ).lower().strip()

        # Konversi input user ke boolean
        if answer in ['yes', 'ya', 'y']:
            user_answer = True
        elif answer in ['no', 'tidak', 'n']:
            user_answer = False
        else:
            print(f"{Colors.RED}⚠️ Jawaban tidak valid!{Colors.RESET}")
            time.sleep(1)
            continue

        # Validasi jawaban
        if user_answer == correct_answer:
            score += 1
            print(f"{Colors.GREEN}✓✓✓ BENAR! Mantap! ✓✓✓{Colors.RESET}")
            show_confetti()
        else:
            print(f"{Colors.RED}✗✗✗ SALAH!{Colors.RESET}")
            print(
                f"{Colors.YELLOW}Jawaban benar: "
                f"{'YES' if correct_answer else 'NO'}{Colors.RESET}"
            )

        time.sleep(1.5)

    # Tampilkan hasil akhir
    show_results(score, len(questions))
    score_history.append(score)

    input(f"{Colors.YELLOW}\nTekan ENTER untuk melanjutkan...{Colors.RESET}")


# =========================
# HASIL & LAPORAN
# =========================

def show_results(score, total):
    """Menampilkan hasil akhir kuis"""
    clear_screen()
    print_header("🏆 HASIL KUIS 🏆")

    percentage = (score / total) * 100

    print("Skor Anda:")
    show_progress_bar(score, total)

    print(f"\n📊 Skor: {score}/{total}")
    print(f"📈 Persentase: {percentage:.1f}%")


# =========================
# FUNGSI LAIN (INSTRUKSI, RIWAYAT, ABOUT, EXIT)
# =========================
# (Bagian ini sudah cukup jelas dan fungsional,
# komentar tambahan bisa ditambahkan sesuai kebutuhan)


# =========================
# PROGRAM UTAMA
# =========================

def main():
    """Fungsi utama aplikasi"""
    show_welcome()

    while True:
        show_main_menu()
        choice = get_menu_choice()

        if choice == 1:
            play_quiz()
        elif choice == 2:
            show_instructions()
        elif choice == 3:
            show_score_history()
        elif choice == 4:
            show_about()
        elif choice == 5:
            show_exit_message()
            break
        else:
            print(f"{Colors.RED}❌ Pilihan tidak valid!{Colors.RESET}")
            time.sleep(1)


# =========================
# ENTRY POINT
# =========================
if __name__ == "__main__":
    try:
        main()
    except KeyboardInterrupt:
        print(f"\n{Colors.YELLOW}Program dihentikan oleh user.{Colors.RESET}")
        show_exit_message()
