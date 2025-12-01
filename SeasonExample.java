enum Season {
    Winter("Cold Season"),
    Spring("Flowering Season"),
    Summer("Hot Season"),
    Rainy("Rainy Season");

    private final String message;

    Season(String message) {
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }
}

public class SeasonExample {
    public static void main(String[] args) {
        for (Season season : Season.values()) {
            System.out.println(season.name() + ": " + season.getMessage());
        }
    }
}
