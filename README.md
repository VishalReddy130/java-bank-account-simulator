# Bank Account Simulator (Java)

A console-based banking simulator supporting deposits, withdrawals, balance checks, and a full transaction log/statement, with validation for invalid amounts and insufficient funds.

## Requirements

- JDK 8+

## Build & Run

```bash
cd src
javac *.java
java BankSimulator
```

## Usage

```
=== Bank Account Simulator ===
Enter account holder name: Vishal
Enter initial deposit: 1000

1) Deposit
2) Withdraw
3) Check balance
4) Print statement
5) Exit

Choose an option (1-5): 1
Amount to deposit: 500
Deposit successful.

Choose an option (1-5): 2
Amount to withdraw: 2000
Error: Insufficient funds. Current balance: 1500.00

Choose an option (1-5): 4

=== Statement for Vishal ===
  Account opened for Vishal with balance 1000.00
  Deposited 500.00 | New balance: 1500.00
Current balance: 1500.00
```

## Design

- `Account.java` — encapsulates balance, owner name, and a transaction log; throws exceptions on invalid deposits/withdrawals.
- `BankSimulator.java` — console menu loop that drives an `Account`, catching exceptions and re-prompting instead of crashing.
