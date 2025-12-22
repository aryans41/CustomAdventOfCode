public class HotelStringGenerator {
    public static void main(String[] args) {

        for (int i = 0; i < 10; i++) {

            //Character 1: Room Type (S or N)
            String roomType;
            if ((int)(Math.random() * 2) + 1 == 1) {
                roomType = "S";
            } else {
                roomType = "N";
            }

            //Character 2: Central Park View (Y or N)
            String parkView;
            if ((int)(Math.random() * 2) + 1 == 1) {
                parkView = "Y";
            } else {
                parkView = "N";
            }

            //Character 3: Christmas Tree (Y or N)
            String tree;
            if ((int)(Math.random() * 2) + 1 == 1) {
                tree = "Y";
            } else {
                tree = "N";
            }

            //Character 4: Guest Type (* or .)
            String guestType;
            if ((int)(Math.random() * 2) + 1 == 1) {
                guestType = "*";
            } else {
                guestType = ".";
            }

            //Characters 5–6: Nights (01–20)
            int nights = (int)(Math.random() * 20) + 1;
            String nightsStr = String.format("%02d", nights);

            //Characters 7–10: Extra Expenses (0000–9999)
            int expense = (int)(Math.random() * 10000);
            String expenseStr = String.format("%04d", expense);

            String result = roomType + parkView + tree + guestType + nightsStr + expenseStr;

            System.out.println(result);
        }
    }
}