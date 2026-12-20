package university;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Название университета: ");
        University uni = new University(in.nextLine());
        System.out.print("Название факультета: ");
        Faculty faculty = uni.addFaculty(in.nextLine());
        System.out.print("Название кафедры: ");
        String instName = in.nextLine();
        System.out.print("Адрес кафедры: ");
        Institute institute = faculty.addInstitute(instName, in.nextLine());

        System.out.print("Имя декана: ");
        String deanName = in.nextLine();
        System.out.print("E-mail декана: ");
        Employee dean = new ResearchAssociate(1001, deanName, in.nextLine(), "Управление");
        faculty.assignDean(dean);

        System.out.print("Имя преподавателя: ");
        String lecName = in.nextLine();
        System.out.print("E-mail преподавателя: ");
        String lecMail = in.nextLine();
        System.out.print("Область исследований: ");
        Lecturer lecturer = new Lecturer(1002, lecName, lecMail, in.nextLine());
        lecturer.joinInstitute(institute);

        System.out.print("Название курса: ");
        String courseName = in.nextLine();
        System.out.print("Часов в неделю: ");
        Course course = new Course(1, courseName, Float.parseFloat(in.nextLine().trim()));
        lecturer.teach(course);

        System.out.print("Название проекта: ");
        Project project = new Project(in.nextLine(), LocalDate.of(2026, 9, 1), LocalDate.of(2027, 6, 30));
        System.out.print("Часов в проекте: ");
        lecturer.participate(project, Integer.parseInt(in.nextLine().trim()));

        Employee clerk = new AdministrativeEmployee(1003, "Администратор", "admin@uni.example");

        System.out.println("\n=== Результат ===");
        uni.printStructure();
        System.out.println(course + ", ведёт: " + course.getLecturers());
        System.out.println(project);
        for (Participation p : project.getParticipations())
            System.out.println("  участник: " + p.getAssociate().getName() + ", часов: " + p.getHours());
        System.out.println(clerk.getInfo());
        System.out.println("Всего сотрудников: " + Employee.getCounter());
    }
}
