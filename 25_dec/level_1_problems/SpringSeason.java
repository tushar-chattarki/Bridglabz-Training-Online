public class SpringSeason {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java SpringSeason <month> <day>");
            return;
        }
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        final int march = 3, april = 4, may = 5, june = 6;
        final int boundaryDay = 20;
        boolean isSpring = (month == march && day >= boundaryDay && day <= 31)
                || (month == april && day >= 1 && day <= 30)
                || (month == may && day >= 1 && day <= 31)
                || (month == june && day >= 1 && day <= boundaryDay);

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
