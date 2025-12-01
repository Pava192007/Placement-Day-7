enum Season {
    WINTER("Cold Season"),
    SPRING("Flower Blooming Season"),
    SUMMER("Hot Season"),
    RAINY("Rainy Season");

    private final String message;

    Season(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

public class SeasonExample {
    public static void main(String[] args) {
        for (Season s : Season.values()) {
            System.out.println(s.name() + " : " + s.getMessage());
        }
    }
}
