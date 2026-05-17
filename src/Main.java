import java.math.BigInteger;

public class Main {

    public static BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public static void main(String[] args) {

        int totalStudents = 20;
        int supervisors = 5;

        // Перевірка на можливість рівного розподілу
        if (totalStudents % supervisors != 0) {
            System.out.println("Неможливо розподілити студентів порівну!");
            return;
        }

        int studentsPerSupervisor = totalStudents / supervisors;

        BigInteger numerator = factorial(totalStudents);

        BigInteger baseFactorial = factorial(studentsPerSupervisor);

        BigInteger denominator = baseFactorial.pow(supervisors);

        BigInteger totalWays = numerator.divide(denominator);

        // Вивід результатів
        System.out.println("--- Розподіл дипломників ---");
        System.out.println("Загальна кількість студентів: " + totalStudents);
        System.out.println("Кількість керівників: " + supervisors);
        System.out.println("Студентів на одного керівника: " + studentsPerSupervisor);
        System.out.println("----------------------------");
        System.out.println("Кількість способів розподілу: " + totalWays);
    }
}