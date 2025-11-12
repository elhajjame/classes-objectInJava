public class Rating {
//    7. Movie Rating
//
//    Goal: Constructor with conditions and printing logic.
//    Instructions:
//
//    Class Movie with attributes: title, rating
//
//    Constructor to set values
//
//    Method displayRating() → prints a message based on rating:
//
//    rating > 8 → “Excellent”
//
//            5 ≤ rating ≤ 8 → “Good”
//
//    rating < 5 → “Poor”

    String title;
    double rating;

    public Rating(String title, float rating) {
        this.title = title;
        this.rating = rating;
    }

    void displayRating() {
        if (rating > 8) {
            System.out.println("excellent");
        } else if (rating >= 5 || rating <= 8) {
            System.out.println("good");
        } else System.out.println("poor");
    }
}
