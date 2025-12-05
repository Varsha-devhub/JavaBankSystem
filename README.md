# JavaBankingSystem

A multithreaded banking system that demonstrates synchronized deposit/withdraw, wait/notify, and file logging.

## Features
- Multiple users (threads) on one shared account
- `synchronized` methods prevent race conditions
- `wait()` on low balance, `notifyAll()` on deposit
- Transactions logged to `transactions.txt`

## Project Structure

JavaBankSystem/

├── BankSimulator.java

├── BankAccount.java

├── transactions.txt

└── README.md

## Sample Output

Alice deposited 1000. Balance = 1000

Bob withdrew 500. Balance = 500

Alice withdrew 1500. Waiting...

Bob deposited 2000. Balance = 2500

Alice completed withdrawal. Balance = 1000

## Tech Stack

Java 8+

Multithreading

synchronized / wait / notify

File I/O

## License
This project is open-source. Feel free to use or modify.

## How to Run
```bash
javac BankSimulator.java
java BankSimulator




