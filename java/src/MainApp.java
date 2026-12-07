import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Student student = new Student("MHS01", "Andi Pratama", 2, "Teknik Informatika");
        student.addPassedCourse("IF101");

        PlannerManager manager = new PlannerManager(student);

        Course if101 = new MandatoryCourse("IF101", "Pemrograman Dasar", 3, 1, "SELASA", 8, 10, 2026);

        Course if102 = new ElectiveCourse("IF102", "Matematika Diskrit", 3, 1, "RABU", 10, 12, "math");

        Course if201 = new MandatoryCourse("IF201", "Pemrograman Lanjut", 3, 2, "SENIN", 8, 10, 2026);
        if201.addPrerequisite("IF101");

        Course if205 = new MandatoryCourse("IF205", "Sistem Basis Data", 3, 2, "SENIN", 9, 11, 2026);
        if205.addPrerequisite("IF101");

        Course if202 = new ElectiveCourse("IF202", "Pengantar Kecerdasan Buatan", 3, 2, "KAMIS", 13, 15, "ai");
        if202.addPrerequisite("IF102");

        Course if301 = new ElectiveCourse("IF301", "Machine Learning", 3, 3, "RABU", 10, 12, "ai");
        if301.addPrerequisite("IF101");
        if301.addPrerequisite("IF201");

        manager.registerCourse(if101);
        manager.registerCourse(if102);
        manager.registerCourse(if201);
        manager.registerCourse(if205);
        manager.registerCourse(if202);
        manager.registerCourse(if301);
        manager.registerCourse(new MandatoryCourse("IF206", "Struktur Data & Algoritma", 4, 2, "RABU", 8, 10, 2024));
        manager.registerCourse(new MandatoryCourse("IF207", "Jaringan Komputer", 4, 2, "JUMAT", 8, 10, 2024));
        manager.registerCourse(new ElectiveCourse("IF208", "Pemrograman Web", 4, 2, "JUMAT", 13, 15, "programming"));

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("============================================================");
        System.out.println("       SMART ACADEMIC COURSE PLANNER (SACP) - MAHASISWA     ");
        System.out.println("============================================================");
        System.out.println("NIM / Nama    : " + student.getStudentId() + " - " + student.getName());
        System.out.println("Semester      : " + student.getCurrentSemester());
        System.out.println("Program Studi : " + student.getStudyProgram());
        System.out.println("Sudah Lulus   : " + student.getPassedCourses());

        while (running) {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Lihat & Filter Katalog Mata Kuliah");
            System.out.println("2. Ambil Mata Kuliah ke Draf KRS");
            System.out.println("3. Hapus Mata Kuliah dari Draf KRS");
            System.out.println("4. Lihat Ringkasan Draf KRS & Total SKS");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[PERINGATAN] Input harus berupa angka (0-4). Silakan coba lagi.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Masukkan semester yang ingin difilter (ketik 0 untuk semua): ");
                    try {
                        int sem = Integer.parseInt(scanner.nextLine().trim());
                        List<Course> results = (sem == 0)
                                ? manager.getAllCourses()
                                : manager.filterBySemester(sem);

                        System.out.println("\n--- DAFTAR KATALOG MATA KULIAH ---");
                        if (results.isEmpty()) {
                            System.out.println("Tidak ada mata kuliah untuk semester tersebut.");
                        } else {
                            results.forEach(System.out::println);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("[PERINGATAN] Semester harus berupa angka.");
                    }
                    break;

                case 2:
                    System.out.print("Masukkan kode mata kuliah (contoh: IF201): ");
                    String addCode = scanner.nextLine().trim();
                    try {
                        manager.enrollCourse(addCode);
                        System.out.println("[SUKSES] Mata kuliah " + addCode.toUpperCase()
                                + " berhasil ditambahkan (Total SKS: "
                                + manager.getCurrentPlan().getTotalCredits() + "/" + StudyPlan.MAX_CREDITS + ").");
                    } catch (CreditLimitExceededException | ScheduleConflictException | IllegalArgumentException e) {
                        System.out.println("[ERROR] Gagal menambahkan " + addCode.toUpperCase() + ": " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Masukkan kode mata kuliah yang akan dihapus: ");
                    String delCode = scanner.nextLine().trim();
                    if (manager.dropCourse(delCode)) {
                        System.out.println("[SUKSES] Mata kuliah " + delCode.toUpperCase()
                                + " dihapus dari KRS (Total SKS: "
                                + manager.getCurrentPlan().getTotalCredits() + "/" + StudyPlan.MAX_CREDITS + ").");
                    } else {
                        System.out.println("[PERINGATAN] Kode " + delCode.toUpperCase() + " tidak ada di dalam draf KRS.");
                    }
                    break;

                case 4:
                    StudyPlan plan = manager.getCurrentPlan();
                    List<Course> taken = plan.getSelectedCourses();
                    System.out.println("\n--- RINGKASAN DRAF KRS (" + student.getStudentId() + ") ---");
                    if (taken.isEmpty()) {
                        System.out.println("Draf KRS masih kosong.");
                    } else {
                        taken.forEach(System.out::println);
                    }
                    System.out.println("------------------------------------------------------------");
                    System.out.println("Total SKS Diambil: " + plan.getTotalCredits() + " / " + StudyPlan.MAX_CREDITS + " SKS");
                    break;

                case 0:
                    running = false;
                    System.out.println("Terima kasih telah menggunakan Smart Academic Course Planner.");
                    break;

                default:
                    System.out.println("[PERINGATAN] Pilihan menu tidak valid. Pilih angka 0-4.");
            }
        }
        scanner.close();
    }
}