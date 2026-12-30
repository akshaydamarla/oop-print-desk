public class PrintDeskTest {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("quote mismatch");
    }

    public static void main(String[] args) {
        var odd = PrintDesk.Job.parse("Notes,5,2,DUPLEX,MONO");
        var color = PrintDesk.Job.parse("Diagrams,4,1,SINGLE,COLOR");
        var standard = new PrintDesk.Standard();
        check(odd.sheets() == 6 && odd.impressions() == 10);
        check(standard.paise(odd) == 650);
        check(standard.paise(color) == 1300);
        check(new PrintDesk.Bound(standard).paise(odd) == 3650);
        PrintDesk.Pricing sponsored = job -> 0L;
        check(PrintDesk.quote(odd, new PrintDesk.Bound(sponsored)).equals("Rs 30.00"));
        try {
            PrintDesk.Job.parse("Bad order,0,1,DUPLEX,MONO");
            throw new AssertionError("accepted zero pages");
        } catch (IllegalArgumentException expected) {
            System.out.println("All print desk checks passed");
        }
    }
}
