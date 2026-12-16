package middle.task.three;

import middle.task.three.SupportHandler.Category;

public class Main {
    public static void main(String[] args) {
        var technical = new SupportHandler(Category.TECHNICAL, "Техническая поддержка", null);
        var billing = new SupportHandler(Category.BILLING, "Расчётный отдел", technical);
        for (Category category : Category.values()) {
            System.out.println(category + ": " + billing.handle(category).orElse("Обработчик не найден"));
        }
    }
}
