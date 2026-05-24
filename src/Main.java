public class Main {
    public static void main(String[] args) {
        BmiService bmiService = new BmiService();
        int bmi1 = bmiService.calculate(98, 1.87);
        System.out.println("BMI для веса 98 кг и роста 1.87 м:" + bmi1);
        int bmi2 = bmiService.calculate(70, 1.75);
        System.out.println("BMI для веса 70 кг и роста 1.75 м:" + bmi2);
        int bmi3 = bmiService.calculate(65, 1.70);
        System.out.println("BMI для веса 65 кг и роста 1.70 м:" + bmi3);
        int bmi4 = bmiService.calculate(80, 1.80);
        System.out.println("BMI для веса 80 кг и роста 1.80 м:" + bmi4);

    }
}
