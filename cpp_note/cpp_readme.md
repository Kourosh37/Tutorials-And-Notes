# 📘 C++ Programming Basics – Functions, Random Numbers, Enums & Examples

A complete beginner‑friendly README for **Programming Fundamentals (C++).**

Organized in this order:
1️⃣ Function Lesson (with emphasis on return types and pass-by-value/reference differences)
2️⃣ Random Number Generation
3️⃣ Enums
4️⃣ Full Examples & Practice Programs

---

# 🟦 1. FUNCTIONS IN C++

Functions help organize code, avoid repetition, and make programs cleaner.

## ✅ What is a Function?

A function is a block of code that performs a specific task.

```cpp
return_type function_name(parameters) {
    // function code
}
```

---

## 🎯 Function Return Types

Most common return types:

| Return Type | Meaning           |
| ----------- | ----------------- |
| void        | no value returned |
| int         | integer value     |
| double      | decimal number    |
| char        | single character  |
| string      | text              |

### Example

```cpp
int add(int a, int b) {
    return a + b;
}
```

---

## 🎯 Function Parameters

Parameters allow us to send data into a function.

```cpp
void printSum(int x, int y) {
    cout << x + y;
}
```

---

# 🔄 Pass by Value

* Makes a **copy** of the variable
* Original variable does **NOT** change

```cpp
#include <iostream>
using namespace std;

void changeValue(int x) {
    x = 100;  // only the copy changes
    cout << "Inside function: " << x << endl;  // 100
}

int main() {
    int num = 5;
    changeValue(num);
    cout << "Outside function: " << num << endl;  // 5 (unchanged)
    return 0;
}
```

**Output:**

```
Inside function: 100
Outside function: 5
```

### 💡 Key Points:

* Safer because it doesn't affect original data
* Suitable for small data
* More memory usage due to copying

---

# 🔄 Pass by Reference (&)

* Function works directly on the **original variable**
* Changes are **permanent**

```cpp
#include <iostream>
using namespace std;

void changeReference(int &x) {
    x = 100;  // original variable changes
    cout << "Inside function: " << x << endl;  // 100
}

int main() {
    int num = 5;
    changeReference(num);
    cout << "Outside function: " << num << endl;  // 100 (changed)
    return 0;
}
```

**Output:**

```
Inside function: 100
Outside function: 100
```

---

# 📊 Pass by Value vs Pass by Reference Comparison

| Feature                   | Pass by Value      | Pass by Reference   |
| ------------------------- | ------------------ | ------------------- |
| Affects original variable | ❌ No               | ✅ Yes               |
| Memory usage              | Higher             | Lower               |
| Safety                    | ✅ Higher           | ❌ Lower             |
| Efficiency for large data | ❌ Lower            | ✅ Higher            |
| Syntax                    | `void func(int x)` | `void func(int &x)` |

---

# 🎯 Practical Example: Swapping Two Numbers

```cpp
#include <iostream>
using namespace std;

// ❌ Unsuccessful - Pass by Value
void swapFail(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
}

// ✅ Successful - Pass by Reference
void swapSuccess(int &a, int &b) {
    int temp = a;
    a = b;
    b = temp;
}

int main() {
    int x = 5, y = 10;

    cout << "Before swap: x = " << x << ", y = " << y << endl;

    swapFail(x, y);
    cout << "After swapFail: x = " << x << ", y = " << y << endl;

    swapSuccess(x, y);
    cout << "After swapSuccess: x = " << x << ", y = " << y << endl;

    return 0;
}
```

---

# 🌍 Local, Global, Static Variables

## Local Variable

```cpp
void test() {
    int x = 5;  // only accessible in this function
}
```

## Global Variable

```cpp
int score = 0;  // accessible throughout the program
```

## Static Variable

```cpp
void counter() {
    static int c = 0;  // persists between calls
    c++;
    cout << c << endl;
}
```

---

# 🎲 2. RANDOM NUMBER GENERATION

C++ uses `<cstdlib>` and `<ctime>`.

## ⚙️ Steps:

1. `srand(time(0));` → makes randomness different each run
2. `rand()` → generates number
3. `%` → limits the range

### Example: Random number between 1–100

```cpp
#include <iostream>
#include <cstdlib>
#include <ctime>
using namespace std;

int main() {
    srand(time(0));
    int r = rand() % 100 + 1;
    cout << "Random number: " << r;
    return 0;
}
```

### Other ranges

```cpp
int dice = rand() % 6 + 1;        // 1–6
int _0to99 = rand() % 100;        // 0–99
int _10to20 = rand() % 11 + 10;   // 10–20
```

---

# 🎨 3. ENUMS IN C++

Enums create a list of **named constants**.

## Basic Enum

```cpp
enum Difficulty {
    Easy = 1,
    Medium = 2,
    Hard = 3
};
```

## Example Program

```cpp
#include <iostream>
using namespace std;

enum Difficulty { Easy = 1, Medium = 2, Hard = 3 };

void startGame(Difficulty d) {
    if(d == Easy) cout << "Easy mode";
    else if(d == Medium) cout << "Medium mode";
    else cout << "Hard mode";
}

int main() {
    int choice;
    cin >> choice;
    startGame((Difficulty)choice);
}
```

---

# 🧪 4. PRACTICE (7 EXAMPLES)

Below are **7 practice-friendly** C++ programs.

## 1️⃣ Reverse an Integer

```cpp
#include <iostream>
using namespace std;

int reverseNumber(int n) {
    int reversed = 0;
    while(n != 0) {
        reversed = reversed * 10 + (n % 10);
        n /= 10;
    }
    return reversed;
}

int main() {
    int number;
    cin >> number;
    cout << reverseNumber(number);
}
```

---

## 2️⃣ Swap Numbers (Reference)

```cpp
#include <iostream>
using namespace std;

void swapNumbers(int &a, int &b) {
    int temp = a;
    a = b;
    b = temp;
}

int main() {
    int x=5, y=10;
    swapNumbers(x, y);
    cout << x << " " << y;
}
```

---

## 3️⃣ Factorial (Recursion)

```cpp
#include <iostream>
using namespace std;

int factorial(int n) {
    if(n <= 1) return 1;
    return n * factorial(n - 1);
}

int main() {
    int n;
    cin >> n;
    cout << factorial(n);
}
```

---

## 4️⃣ Largest Digit

```cpp
#include <iostream>
using namespace std;

int findMaxDigit(int n) {
    n = abs(n);
    int maxDigit = 0;

    while(n > 0) {
        int digit = n % 10;
        maxDigit = max(maxDigit, digit);
        n /= 10;
    }

    return maxDigit;
}

int main() {
    int n;
    cin >> n;
    cout << findMaxDigit(n);
}
```

---


## 5️⃣ Prime Checker (continued)
```cpp
#include <iostream>
using namespace std;

bool isPrime(int n) {
    if(n <= 1) return false;
    if(n == 2) return true;
    if(n % 2 == 0) return false;

    for(int i = 3; i * i <= n/2; i += 2) {
        if(n % i == 0)
            return false;
    }
    return true;
}

int main() {
    int number;
    cout << "Enter a number: ";
    cin >> number;

    if(isPrime(number))
        cout << number << " is a prime number." << endl;
    else
        cout << number << " is not a prime number." << endl;

    return 0;
}
```

---

## 6️⃣ Random Guessing Game

```cpp
#include <iostream>
#include <cstdlib>
#include <ctime>
using namespace std;

int main() {
    srand(time(0));
    int secret = rand() % 50 + 1;
    int guess, attempts = 0;

    cout << "🎯 Guess the Number Game!" << endl;
    cout << "I'm thinking of a number between 1 and 50..." << endl;

    while(true) {
        cout << "Enter your guess: ";
        cin >> guess;
        attempts++;

        if(guess == secret) {
            cout << "🎉 Correct! You found it in " << attempts << " attempts!" << endl;
            break;
        }
        else if(guess > secret)
            cout << "📉 Too high! Try again." << endl;
        else
            cout << "📈 Too low! Try again." << endl;
    }

    return 0;
}
```

---

## 7️⃣ Enum‑Based Difficulty Program

```cpp
#include <iostream>
using namespace std;

enum GameMode { Easy = 1, Medium = 2, Hard = 3, Expert = 4 };

void displayGameSettings(GameMode mode) {
    switch(mode) {
        case Easy:
            cout << "🔰 Easy Mode:
   - 5 Lives
   - Slow enemies
   - Bonus time" << endl;
            break;
        case Medium:
            cout << "⚡ Medium Mode:
   - 3 Lives
   - Normal enemies
   - Standard time" << endl;
            break;
        case Hard:
            cout << "🔥 Hard Mode:
   - 1 Life
   - Fast enemies
   - Limited time" << endl;
            break;
        case Expert:
            cout << "💀 Expert Mode:
   - No extra lives
   - Super fast enemies
   - Time attack mode" << endl;
            break;
    }
}

int main() {
    int choice;

    cout << "🎮 Select Game Difficulty:" << endl;
    cout << "1. Easy" << endl;
    cout << "2. Medium" << endl;
    cout << "3. Hard" << endl;
    cout << "4. Expert" << endl;
    cout << "Your choice: ";
    cin >> choice;

    if(choice >= 1 && choice <= 4) {
        GameMode selected = (GameMode)choice;
        displayGameSettings(selected);
    } else {
        cout << "❌ Invalid choice!" << endl;
    }

    return 0;
}
```
