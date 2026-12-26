# DCIT201 Assignment 1 - Object-Oriented Programming

**Full name:** Emmanuel Yeboah Agyei  
**Student ID:** 22487735  
**GitHub repository:** https://github.com/EmmanuelYeboahAgyei/dcit201-assignment1-java-22487735

## Run the programs

Each question is self-contained in its own folder.

```text
cd q1-encapsulation
javac *.java
java WalletTest

cd ../q2-inheritance
javac *.java
java VehicleTest

cd ../q3-polymorphism
javac *.java
java PayrollTest

cd ../q4-abstraction
javac *.java
java NotificationTest
```

## Question 1 output

```text
Deposit 8000: true
Deposit -50: false
Withdraw, wrong PIN: false
Withdraw 500: true
Transfer 300: true
Transfer to self: false
Transfer to null: false
Withdraw more than balance: false
Break daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Caught: Phone number must be 10 digits starting with 0
Transactions: 3, 1
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****321): GHS 300.00
```

## Question 1 - In your README

`MoMoWallet` has no `setBalance()` and no `getPin()` because these operations expose or allow uncontrolled changes to sensitive wallet state. All balance changes must pass through validated deposit, withdrawal and transfer methods, while the PIN must stay private and be used only for validation.

If `balance` were public, any code could assign it directly, bypass validation, create negative balances or unlimited funds, and make transaction and limit tracking unreliable.

## Question 2 output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Accra-Circle | Fare: GHS 21.00
Reg: GT-2222-20 | Capacity: 4 | A/C: Yes | Fare: GHS 45.60
Reg: AS-3000-21 | Capacity: 45 | Company: STC | Fare: GHS 50.00
Reg: VR-4444-22 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes | Fare: GHS 82.50
```

## Question 2 - In your README

Class hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Attempting to override `getRegistrationNumber()` in `Taxi` produces:

```text
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

The method is declared `public final` in `Vehicle`, so subclasses cannot replace or hide it. This protects the registration-number implementation and keeps that behavior consistent for every vehicle type.

## Question 3 output

```text
STF001, Ama Mensah, Salaried, GHS 5000.00
STF002, Kofi Boateng, Hourly, GHS 5250.00
STF003, Esi Doe, Commission, GHS 5000.00
INT001, Yaw Owusu, Intern, GHS 1200.00
Total payroll: GHS 16450.00
10% bonus for first employee: GHS 500.00
15% bonus for first employee: GHS 750.00
Ama Mensah receives a fixed amount.
Kofi Boateng worked 170.0 hours.
Esi Doe sold GHS 50000.00.
Yaw Owusu receives a fixed amount.
```

## Question 3 - In your README

Compile-time polymorphism is shown by overloads of `calculateBonus`: `calculateBonus(Employee)` and `calculateBonus(Employee, double)`. The compiler chooses the appropriate method signature from the arguments supplied.

Run-time polymorphism occurs when `Employee[]` contains subclass objects and calls are made to `calculatePay()`, `getRole()` and `toString()`. The JVM dispatches each call to the implementation belonging to the actual object.

Although the array is declared `Employee[]`, each element points to a subclass object. `toString()` dynamically calls that object's overridden `getRole()` and `calculatePay()`, so each employee prints the correct role and pay.

## Question 4 output

```text
SMS to 0241234567: This is a long SMS notificatio... | Cost: GHS 0.10
Email to student@ug.edu.gh: Exam schedule attached. | Cost: GHS 0.00
Push to tok_device12345: New grade available. | Cost: GHS 0.00
FAILED: Invalid recipient for SMS
Total cost: GHS 0.10
Scheduling:
Scheduled SMS to 0241234567 at 2026-01-10 09:00
Scheduled Email to student@ug.edu.gh at 2026-01-10 09:00
```

## Question 4 - In your README

The following code cannot compile:

```java
Notification notification = new Notification("0241234567", "Hello");
```

Compiler error:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is abstract because it represents a general notification and leaves channel-specific recipient validation, channel names and cost rules to subclasses. It also declares required abstract methods. `Schedulable` is an interface because scheduling is an optional capability that may be implemented by SMS and email notifications; push notifications do not implement it.

## AI tool use

I used an AI coding assistant to help implement the Java classes and test programs, organize the question folders, run the compiler, and draft this README. I reviewed and can explain the resulting code.
