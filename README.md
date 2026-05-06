# CSC521 Project 4 — Stack-Based Calculator
**Course:** CSC521  
**Authors:** Mohammed, Mmojekwu, Haouchine  
**Language:** Java  
**Topic:** Expression Evaluation Using a Stack-Based Calculator

---

## 📋 Project Overview

This project implements a stack-based arithmetic calculator for **8-bit signed integers (-128 to 127)**.

The program:
1. Accepts an arithmetic expression in **infix notation** from the user (e.g. `3+4*5=`)
2. Converts it to **prefix notation** using a stack-based algorithm
3. Evaluates the prefix expression using a **stack**
4. Detects and reports **8-bit signed integer overflow**
5. ⭐ **EXTRA CREDIT:** Detects and reports **unbalanced parentheses**

---

## 📁 File Structure
CSC521_Mohammed_Mmojekwu_Haouchine_proj4/
├── Calculator.java        → Main program, user input loop, extra credit parenthesis check
├── Tokenizer.java         → Breaks infix string into tokens, handles unary minus
├── InfixToPrefix.java     → Converts infix token list to prefix string using a stack
├── PrefixEvaluator.java   → Evaluates prefix expression using a stack, detects overflow
├── StackImpl.java         → Custom generic stack implementation using an array
├── README.md              → This file
└── screenshots/
├── Basic_Tests_Operator_Precedence.png
├── Overflow_Tests.png
├── Division_Negative_Tests.png
├── Extra_Credit_Parenthesis_Check.png
└── all_test.png

---

## ⚙️ How to Compile

Make sure Java is installed:
```bash
java -version
```

Navigate to the project folder:
```bash
cd CSC521_Mohammed_Mmojekwu_Haouchine_proj4
```

Compile all Java files:
```bash
javac StackImpl.java Tokenizer.java InfixToPrefix.java PrefixEvaluator.java Calculator.java
```

No output means compilation was successful.

---

## ▶️ How to Run

```bash
java Calculator
```

- Enter any arithmetic expression ending with `=`
- The program prints the **prefix notation** and the **result**
- If overflow occurs, it prints `*** overflow occurs! ***`
- Type `quit` to exit the program

---

## 💡 Usage Examples
Enter expression: 3+4*5=
Prefix notation : + 3 * 4 5
Result          : 23
Enter expression: 80+80=
Prefix notation : + 80 80
*** overflow occurs! ***
Result          : -96
Enter expression: -70/3=
Prefix notation : / ^70 3
Result          : -23
Enter expression: (3+5))*2=
*** EXTRA CREDIT: Unbalanced parentheses detected! ***

---

## 🔢 Supported Operators

| Operator | Description              | Precedence |
|----------|--------------------------|------------|
| `*`      | Multiplication           | High       |
| `/`      | Division (truncate zero) | High       |
| `+`      | Addition                 | Low        |
| `-`      | Subtraction              | Low        |
| `( )`    | Grouping parentheses     | Override   |

- Operands must be integers between **-128 and 127**
- Among equal-precedence operators, **left-to-right** association is used
- Example: `4*a*c` means `((4*a)*c)`

---

## 🔣 Unary Minus Rules

- Unary minus allowed **only** at start OR right after `(`
- Valid: `-33*3=` `-50+20=` `-(1+2)=` `-(-(-(1)))=`
- NOT allowed: `1--2=` `1+-2=`

---

## 🧮 Algorithms

### Infix to Prefix Conversion
1. **Reverse** the infix token list
2. **Swap** `(` with `)` and vice versa
3. Apply **infix-to-postfix** with right-associativity
4. **Reverse** the result → prefix

### Prefix Evaluation (Right-to-Left Scan)
- Scan prefix from **right to left**
- **Operand** → push onto stack
- **Operator** → pop LEFT, pop RIGHT, compute `LEFT op RIGHT`, push result
- Final answer = only item left on stack

### Negative Numbers in Prefix
- `-50` → `^50` in prefix notation
- `^` is treated as part of the number, not an operator

---

## 💥 Overflow Handling (8-bit Signed)

- Valid range: **-128 to 127**
- Overflow checked for `+`, `-`, `*`
- Result wrapped using Java `(byte)` cast (two's complement)
- Division truncates toward zero, no overflow

| Expression | True Result | 8-bit Result |
|------------|-------------|--------------|
| `80+80` | 160 | **-96** |
| `-50-122` | -172 | **84** |
| `101*61` | 6161 | **17** |
| `-101*61` | -6161 | **-17** |

---

## ⭐ Extra Credit — Parenthesis Balance Check (20 points)

Implemented in `Calculator.java`:
- Increment counter on `(`
- Decrement counter on `)`
- Counter goes negative → too many `)` → **Unbalanced**
- Counter nonzero at end → too many `(` → **Unbalanced**

| Expression | Result |
|------------|--------|
| `(3+5)*2=` | ✅ Valid — Result: 16 |
| `(3+5))*2=` | ❌ Unbalanced detected! |
| `((3+5)*2=` | ❌ Unbalanced detected! |

---

## 📸 Screenshots

### Screenshot 1 — Basic Tests & Operator Precedence
![Basic Tests](screenshots/Basic_Tests_Operator_Precedence.png)

Shows all 5 Java source files and 5 compiled class files.
Test cases covered:
- `3+4*5=` → Prefix: `+ 3 * 4 5` → Result: **23** (operator precedence)
- `40+50=` → Result: **90**
- `45+(-50)=` → Result: **-5** (unary minus)
- `(3+5)*2=` → Result: **16** (parentheses)

---

### Screenshot 2 — Overflow Tests
![Overflow Tests](screenshots/Overflow_Tests.png)

Demonstrates 8-bit signed overflow detection:
- `80+80=` → overflow! Result: **-96**
- `(-36+107)*5=` → overflow! Result: **99**
- `-50-122=` → overflow! Result: **84**
- `101*61=` → overflow! Result: **17**
- `-101*61=` → overflow! Result: **-17**

---

### Screenshot 3 — Division & Negative Tests
![Division Tests](screenshots/Division_Negative_Tests.png)

Demonstrates division and negative number handling:
- `-33*3=` → Result: **-99**
- `-70/3=` → Prefix: `/ ^70 3` → Result: **-23**
- `-120/(-34)=` → Prefix: `/ ^120 ^34` → Result: **3**

---

### Screenshot 4 — Extra Credit Parenthesis Check
![Extra Credit](screenshots/Extra_Credit_Parenthesis_Check.png)

Demonstrates extra credit parenthesis balance checking:
- `(3+5)*2=` → ✅ Valid, Result: **16**
- `(3+5))*2=` → ❌ Unbalanced parentheses detected!
- `((3+5)*2=` → ❌ Unbalanced parentheses detected!

---

### Screenshot 5 — All Tests Complete
![All Tests](screenshots/all_test.png)

All 13 required test cases in one session showing complete program functionality.

---

## ✅ All Tested Cases

| Expression | Prefix Notation | Overflow | Result |
|------------|----------------|----------|--------|
| `3+4*5=` | `+ 3 * 4 5` | No | **23** |
| `40+50=` | `+ 40 50` | No | **90** |
| `45+(-50)=` | `+ 45 ^50` | No | **-5** |
| `80+80=` | `+ 80 80` | ✅ Yes | **-96** |
| `(-36+107)*5=` | `* + ^36 107 5` | ✅ Yes | **99** |
| `-50-122=` | `- ^50 122` | ✅ Yes | **84** |
| `-33*3=` | `* ^33 3` | No | **-99** |
| `101*61=` | `* 101 61` | ✅ Yes | **17** |
| `-101*61=` | `* ^101 61` | ✅ Yes | **-17** |
| `-70/3=` | `/ ^70 3` | No | **-23** |
| `-120/(-34)=` | `/ ^120 ^34` | No | **3** |
| `(3+5)*2=` | `* + 3 5 2` | No | **16** |
| `(3+5))*2=` | — | — | ⭐ Unbalanced |
| `((3+5)*2=` | — | — | ⭐ Unbalanced |

---

## 📌 Important Notes

- Input assumed syntactically correct
- All expressions must end with `=`
- Division by zero prints error and returns 0
- Program loops until user types `quit`
- Operands limited to 8-bit signed integers: **-128 to 127**
