import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class PrintDesk {
    enum Sides { SINGLE, DUPLEX }
    enum Ink { MONO, COLOR }

    record Job(String title, int pages, int copies, Sides sides, Ink ink) {
        Job {
            if (title == null || title.isBlank() || pages <= 0 || copies <= 0
                    || sides == null || ink == null)
                throw new IllegalArgumentException("invalid print job");
        }

        long impressions() { return (long) pages * copies; }

        long sheets() {
            // Every copy begins on a fresh sheet, even after an odd final page.
            long perCopy = sides == Sides.DUPLEX ? (pages + 1L) / 2 : pages;
            return perCopy * copies;
        }

        static Job parse(String row) {
            String[] c = row.split(",", -1);
            if (c.length != 5) throw new IllegalArgumentException("expected five columns");
            return new Job(c[0], Integer.parseInt(c[1]), Integer.parseInt(c[2]),
                    Sides.valueOf(c[3]), Ink.valueOf(c[4]));
        }
    }

    interface Pricing {
        long paise(Job job);
    }

    static final class Standard implements Pricing {
        public long paise(Job job) {
            long inkCost = job.ink() == Ink.MONO ? 50 : 300;
            return Math.addExact(Math.multiplyExact(job.impressions(), inkCost),
                    Math.multiplyExact(job.sheets(), 25L));
        }
    }

    record Bound(Pricing base) implements Pricing {
        Bound { java.util.Objects.requireNonNull(base); }
        public long paise(Job job) {
            return Math.addExact(base.paise(job), 1500L * job.copies());
        }
    }

    static String money(long paise) {
        return String.format(Locale.ROOT, "Rs %d.%02d", paise / 100, paise % 100);
    }

    static String quote(Job job, Pricing policy) {
        return money(policy.paise(job));
    }

    public static void main(String[] args) throws Exception {
        Pricing standard = new Standard();
        Pricing bound = new Bound(standard);
        for (String line : Files.readAllLines(Path.of(args[0]))) {
            Job job = Job.parse(line);
            System.out.printf("%s | %d sheets | plain %s | bound %s%n",
                    job.title(), job.sheets(), quote(job, standard), quote(job, bound));
        }
    }
}
