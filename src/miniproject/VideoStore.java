package miniproject;

public class VideoStore {

    private Video[] inventory;
    private int count;

    public VideoStore() {
        inventory = new Video[10];
        count = 0;
    }

    public void addVideo(String name) {

        inventory[count] = new Video(name);
        count++;

        System.out.println("Video \"" + name + "\" added successfully.");
    }

    public void doCheckout(String name) {

        for (int i = 0; i < count; i++) {

            if (inventory[i].getName().equalsIgnoreCase(name)) {

                inventory[i].doCheckout();

                System.out.println("Video \"" + name + "\" checked out successfully.");

                return;
            }
        }

        System.out.println("Video not found.");
    }

    public void doReturn(String name) {

        for (int i = 0; i < count; i++) {

            if (inventory[i].getName().equalsIgnoreCase(name)) {

                inventory[i].doReturn();

                System.out.println("Video \"" + name + "\" returned successfully.");

                return;
            }
        }

        System.out.println("Video not found.");
    }

    public void receiveRating(String name, int rating) {

        for (int i = 0; i < count; i++) {

            if (inventory[i].getName().equalsIgnoreCase(name)) {

                inventory[i].receiveRating(rating);

                System.out.println("Rating \"" + rating
                        + "\" has been mapped to the Video \"" + name + "\".");

                return;
            }
        }

        System.out.println("Video not found.");
    }

    public void listInventory() {

        System.out.println("-----------------------------------------------");
        System.out.printf("%-20s %-20s %-10s%n",
                "Video Name", "Checkout Status", "Rating");
        System.out.println("-----------------------------------------------");

        for (int i = 0; i < count; i++) {

            System.out.printf("%-20s %-20b %-10d%n",
                    inventory[i].getName(),
                    inventory[i].getCheckout(),
                    inventory[i].getRating());
        }

        System.out.println("-----------------------------------------------");
    }
}