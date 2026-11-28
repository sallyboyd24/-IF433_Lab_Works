package oop_142140_SallyZahara.Week12

class BankAccount (var balance: Double) {
    fun withdraw(amount: Double) {
        if (amount < 0) {
            throw IllegalArgumentException("Amount must be positive")
        }
        if (amount > balance) {
            throw InsufficientFundsException(amount, balance)
        }
        balance = amount
        println("Withdrawal successful. Remaining balance : $balance")
    }
}

