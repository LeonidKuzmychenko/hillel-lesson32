package lk.tech.example;

public record Courier(
        long id,
        String name,
        boolean available,
        double rating
) {
}