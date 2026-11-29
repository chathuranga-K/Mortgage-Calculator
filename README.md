# Mortgage Calculator

A command-line Java program that calculates your **monthly mortgage payment** from the loan amount, annual interest rate and loan period.

## Features

- Interactive command-line prompts
- Input range checks that ask again when a number is out of range
- Monthly payment calculated with the standard fixed-rate amortization formula
- Result formatted as currency based on your system's locale
- No external libraries

## Requirements

- [JDK 25](https://www.oracle.com/java/technologies/downloads/)
- Git, to clone the repository
- Optional: [IntelliJ IDEA](https://www.jetbrains.com/idea/) (a version that supports JDK 25)

Check your Java version:

```bash
java -version
javac -version
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/chathuranga-K/Mortgage-Calculator.git
cd Mortgage-Calculator
```

### 2. Run the program

**Option A: Terminal**

```bash
javac -d out MortgageCalculator/src/MortgageCalculator.java
java -cp out MortgageCalculator
```

**Option B: IntelliJ IDEA**

1. Select **Open** and choose the inner `MortgageCalculator` folder.
2. Set the project SDK to JDK 25 under **File → Project Structure → Project**.
3. Open `src/MortgageCalculator.java`.
4. Click the **Run** icon next to the `main` method.

## Usage

The program asks for three values:

| Prompt | Description | Accepted values |
|---|---|---|
| `Amount` | Total loan amount (principal) | Whole number from 1,000 to 1,000,000 |
| `Annual Interest Rate` | Yearly rate as a percentage (enter `6` for 6%) | Greater than 0, up to 30; decimals allowed (see [Known Limitations](#known-limitations) for `0`) |
| `Period (annual installments)` | Loan term in years; payments are calculated monthly | Whole number from 1 to 30 |

### Example

Output with a US locale:

```text
Amount: 100000
Annual Interest Rate: 6
Period (annual installments): 30
Mortgage: $599.55
```

`Mortgage` is the amount to pay **each month**.

### Out-of-range input

If a number is outside the allowed range, the program shows a message and asks for that value again:

```text
Amount: 500
The Minimum & Maximum Loan amount should be ($1000 - $1M)
Amount: 100000
Annual Interest Rate: 31
Annual Interest Rate should be (1-30)
Annual Interest Rate: 6
Period (annual installments): 0
Periods should be between 1 and 30
Period (annual installments): 30
Mortgage: $599.55
```

## How It Works

The monthly payment is calculated as:

$$M = P \times \frac{r(1 + r)^n}{(1 + r)^n - 1}$$

| Symbol | Meaning | Variable in code |
|---|---|---|
| `M` | Monthly payment | `mortgage` |
| `P` | Loan amount | `totalAmount` |
| `r` | Monthly interest rate: annual rate ÷ 100 ÷ 12 | `monthlyInterest` |
| `n` | Number of monthly payments: years × 12 | `numberOfPayments` |

For the example above: `P = 100000`, `r = 0.005` and `n = 360`, so `M ≈ 599.55`.

### Program flow

1. `main()` reads each input and repeats the prompt until the number is within range.
2. It converts the annual rate to a monthly rate and the years to a number of monthly payments.
3. `calculate()` applies the formula, formats the result with `NumberFormat` and prints it.

## Project Structure

Main files (IDE settings are omitted):

```text
Mortgage-Calculator/
├── MortgageCalculator/
│   ├── src/
│   │   └── MortgageCalculator.java   # Application source code
│   ├── .gitignore
│   └── MortgageCalculator.iml        # IntelliJ IDEA module file
├── .gitignore
├── LICENSE
└── README.md
```

## Known Limitations

- **0% interest does not work:** `0` passes validation, but the formula divides zero by zero and prints `Mortgage: NaN`.
- **Inconsistent error message:** it gives the interest range as `1-30`, while the code accepts values from `0` to `30`.
- **Invalid input can stop the program:** text such as `abc`, a currency symbol such as `$5000`, or a decimal loan amount or period causes an `InputMismatchException`. So does a period too large for Java's `byte` type, such as `200`.
- **Locale-dependent formatting:** the system locale determines the currency symbol and which decimal separator is accepted. No currency conversion is performed, and the amount error message always shows `$`.
- **Principal and interest only:** property taxes, insurance, fees and down payments are not included. Results are estimates, not a loan offer.

## Future Improvements

These are ideas that are **not yet implemented**:

- [ ] Calculate 0% loans as `loan amount ÷ number of payments`
- [ ] Correct the interest rate error message
- [ ] Handle non-numeric input and ask again instead of stopping
- [ ] Use `BigDecimal` for more precise money calculations
- [ ] Show total payment and total interest
- [ ] Print an amortization schedule
- [ ] Add unit tests
- [ ] Build a graphical or web interface

## 👤 Author

GitHub: [@chathuranga-K](https://github.com/chathuranga-K)

I built this project to practise core Java programming, covering user input with Scanner, input validation with loops, reusable methods, calculations with the Math class and currency formatting with NumberFormat.

<p align="center">
  <a href="https://www.linkedin.com/in/chathurang" target="_blank">
    <img src="https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn"/>
  </a>
  <a href="https://github.com/chathuranga-K" target="_blank">
    <img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
  </a>
