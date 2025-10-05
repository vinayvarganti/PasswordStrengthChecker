# Java Password Strength Checker

## Description
A Java desktop application that checks password strength using length, character diversity, and dictionary checks. Provides visual feedback using color codes (Weak, Medium, Strong).

## Features
- Length, uppercase, lowercase, digits, special character checks
- Dictionary attack check against common passwords
- GUI with color-coded strength indicator
- Easy to extend with entropy scoring or breach check

## How to Run
1. Open in IDE (IntelliJ/Eclipse/VS Code with Java support)
2. Ensure `resources/common_passwords.txt` is in place
3. Run `Main.java`
4. Enter password and click "Check Strength"

## Optional Enhancements
- Add entropy calculation
- Connect to `HaveIBeenPwned` API
- Improve GUI with progress bar
