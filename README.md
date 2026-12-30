# OOP Lab · Campus print desk

Two copies of a five-page document need six sheets in duplex mode. Dividing ten printed pages by two gives the wrong answer because the second copy would start on the back of the first.

Run with JDK 17+.

```sh
java PrintDesk.java orders.csv
javac PrintDesk.java PrintDeskTest.java && java PrintDeskTest
```

| Order | Sheets | Plain | With binding |
| --- | ---: | ---: | ---: |
| OS notes | 6 | ₹6.50 | ₹36.50 |
| Network diagrams | 4 | ₹13.00 | ₹28.00 |
| Lab report | 33 | ₹39.75 | ₹84.75 |

The sample prices are 50 paise per monochrome impression, 300 per color impression, 25 per sheet and 1500 per bound copy. All arithmetic uses integer paise.

## Where the OOP concepts appear

- **Encapsulation** — the immutable Job record validates orders and owns the sheet-count rule.
- **Abstraction** — Pricing exposes a single operation that returns a cost.
- **Polymorphism** — quote accepts any Pricing implementation. The test supplies a sponsored rate as a lambda.
- **Composition** — Bound wraps an existing pricing policy and adds the binding fee per copy.

Input rows have five unquoted fields in order — title, pages, copies, SINGLE or DUPLEX, MONO or COLOR. Omit the header and avoid commas in titles.

Try implementing a policy that discounts only the printing charge for 50 or more impressions. Wrap that policy in Bound and verify the binding fee stays unchanged.
