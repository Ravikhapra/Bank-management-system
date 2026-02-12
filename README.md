🏦 Bank Management System (Java)
A console-based banking application built with Java, demonstrating core Object-Oriented Programming principles and file handling for persistent data storage. This project simulates essential banking operations through an interactive command-line interface, making it an ideal learning resource for beginners exploring OOP concepts in Java.
✨ Features
Table
Copy
Feature	Description
📝 Create Account	Open new accounts with unique account numbers and customer details
💰 Deposit Funds	Add money to existing accounts with amount validation
💸 Withdraw Money	Withdraw funds with real-time balance checking to prevent overdrafts
📊 Check Balance	View current account balance instantly
💾 Data Persistence	All account data saved locally to accounts.txt for permanent storage
🛠️ Technologies Used
Java — Core programming language
OOP Principles — Classes, Objects, Encapsulation
File I/O — Persistent data storage using text files
CLI — Command-line user interface
📂 Project Structure
plain
Copy
Bank-Management-System-Java/
├── Main.java          # Entry point with menu system and user interaction
├── Account.java       # Account class: holds name, account number, balance
├── Bank.java          # Bank logic: create, deposit, withdraw, check balance
├── accounts.txt       # Data storage file (auto-generated)
└── README.md          # Project documentation
🚀 Getting Started
Prerequisites
Java Development Kit (JDK) installed
Command line or terminal access
Installation & Run
bash
Copy
# Clone the repository
git clone https://github.com/gahnavishnani/Bank-Management-System-Java.git

# Navigate to project folder
cd Bank-Management-System-Java

# Compile the program
javac Main.java

# Run the application
java Main
📖 How to Use
Launch the application — the main menu appears automatically
Select options by entering corresponding numbers (1-5)
Follow prompts to enter account details or transaction amounts
Data auto-saves — no manual saving required
Exit anytime — your data persists in accounts.txt
🎯 Learning Outcomes
This project reinforces essential Java programming concepts:
✅ Class Design — Creating reusable, modular code structures
✅ Encapsulation — Protecting data with private fields and public methods
✅ File I/O Operations — Reading from and writing to external files
✅ Input Validation — Handling user errors gracefully
✅ Console Interaction — Building intuitive text-based interfaces
🔮 Future Enhancements
[ ] Transaction history tracking
[ ] Interest calculation functionality
[ ] Multiple account types (Savings, Current)
[ ] PIN-based authentication system
[ ] GUI version using JavaFX or Swing
🤝 Contributing
Contributions are welcome! Feel free to fork this repository and submit pull requests for improvements or additional features.
📄 License
This project is open-source and available for educational purposes.
