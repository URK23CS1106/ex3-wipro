package miniproject;

public class Video {

    private String videoName;
    private boolean checkout;
    private int rating;

    public Video(String name)
    {
        videoName = name;
        checkout = false;
        rating = 0;
    }

    public void doCheckout()
    {
        checkout = true;
    }

    public void doReturn()
    {
        checkout = false;
    }

    public void receiveRating(int rating)
    {
        this.rating = rating;
    }

    public String getName()
    {
        return videoName;
    }

    public boolean getCheckout()
    {
        return checkout;
    }

    public int getRating()
    {
        return rating;
    }

}
