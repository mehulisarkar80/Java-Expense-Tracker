import java.time.LocalDate;

public class Expense {
    private int id;
    private String title;
    private String category;
    private double amount;
    private LocalDate date;

    public Expense(int id, String title, String category, double amount, LocalDate date) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String toCSV() {
        return id + "," + title.replace(",", " ") + "," + category.replace(",", " ") + "," + amount + "," + date;
    }

    public static Expense fromCSV(String line) {
        String[] parts = line.split(",");
        return new Expense(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            Double.parseDouble(parts[3]),
            LocalDate.parse(parts[4])
        );
    }

    @Override
    public String toString() {
        return String.format("ID: %-3d | %-18s | %-12s | Rs. %8.2f | %s",
                id, title, category, amount, date);
    }
}