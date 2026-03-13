public class Feedback {
    private String firstName;
    private String lastName;
    private String email;
    private String completeFeedback;
    private String reviewID;
    private boolean longFeedback;

    public Feedback(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public void analyseFeedback(boolean useConcat, String... sentences) {
        if (useConcat) {
            this.completeFeedback = sentences[0] + sentences[1] + sentences[2] + sentences[3] + sentences[4];
        } else {
            StringBuilder sb = new StringBuilder();
            for (String s : sentences) sb.append(s);
            this.completeFeedback = sb.toString();
        }
        this.longFeedback = this.completeFeedback.length() > 500;
        String namePart = (firstName + lastName).substring(2, 6).toUpperCase();
        String feedbackPart = completeFeedback.substring(10, 15).toLowerCase();
        String lengthPart = completeFeedback.length() + "_";
        String time = String.valueOf(System.currentTimeMillis());
        this.reviewID = (namePart + feedbackPart + lengthPart + time).replace(" ", "");
    }

    @Override
    public String toString() {
        return "User: " + firstName + " " + lastName +
                "\nEmail: " + email +
                "\nFeedback: " + completeFeedback +
                "\nLong Feedback: " + longFeedback +
                "\nReview ID: " + reviewID;
    }

    public static void main(String[] args) {
        String s1 = "I was very satisfied with the service.";
        String s2 = "The e-Bike is quite comfortable to ride.";
        String s3 = "The battery life of the e-Bike is impressive.";
        String s4 = "The customer support was helpful and responsive.";
        String s5 = "I would recommend this e-Bike to my friends and family.";

        Feedback fb = new Feedback("Li", "Hua", "lihua@test.com");
        fb.analyseFeedback(false, s1, s2, s3, s4, s5);
        System.out.println(fb);
    }
}