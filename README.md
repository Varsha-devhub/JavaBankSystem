# JavaBankingSystem

A multithreaded banking system that demonstrates synchronized deposit/withdraw, wait/notify, and file logging.

## Features
- Multiple users (threads) on one shared account
- `synchronized` methods prevent race conditions
- `wait()` on low balance, `notifyAll()` on deposit
- Transactions logged to `transactions.txt`

## How to Run
```bash
javac BankSimulator.java
java BankSimulator
