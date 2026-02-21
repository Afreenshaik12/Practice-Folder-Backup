"""
Health & Well-being Tracker
--------------------------------------
A menu-driven program that helps users track BMI, water intake,
and sleep hours to support SDG 3: Good Health and Well-being.
Author: [Your Name]
Date: November 2025
"""

# ----------------- MODULE 1: BMI Calculation -----------------
def calculate_bmi():
    """Calculate and display BMI and health category."""
    print("\n--- BMI Calculator ---")
    weight = float(input("Enter your weight (in kg): "))
    height = float(input("Enter your height (in meters): "))
    bmi = weight / (height ** 2)

    print(f"Your BMI is: {bmi:.2f}")

    # Determine BMI category
    if bmi < 18.5:
        print("Category: Underweight. Consider a balanced diet to gain healthy weight.")
    elif 18.5 <= bmi < 24.9:
        print("Category: Normal weight. Keep maintaining a healthy lifestyle!")
    elif 25 <= bmi < 29.9:
        print("Category: Overweight. Try increasing your physical activity.")
    else:
        print("Category: Obese. Consider consulting a healthcare provider.")
    
    return bmi


# ----------------- MODULE 2: Water Intake Tracker -----------------
def track_water_intake():
    """Track and assess user's daily water intake."""
    print("\n--- Water Intake Tracker ---")
    goal = 8  # glasses per day
    consumed = int(input("Enter number of glasses of water you drank today: "))

    print(f"You drank {consumed} glasses today.")
    if consumed >= goal:
        print("✅ Great job! You've met your daily hydration goal.")
    else:
        print(f"⚠️ You need {goal - consumed} more glasses to reach your goal.")
    
    return consumed


# ----------------- MODULE 3: Sleep Tracker -----------------
def track_sleep():
    """Track user's sleep and give advice."""
    print("\n--- Sleep Tracker ---")
    sleep_hours = float(input("Enter hours of sleep you had last night: "))

    if sleep_hours < 6:
        print("⚠️ You should try to sleep more. Aim for at least 7–8 hours.")
    elif 6 <= sleep_hours <= 9:
        print("✅ Great! You’re getting a healthy amount of sleep.")
    else:
        print("😴 Too much sleep can also affect energy levels.")
    
    return sleep_hours


# ----------------- MODULE 4: Summary -----------------
def show_summary(bmi, water, sleep):
    """Display a daily summary of all health parameters."""
    print("\n====== DAILY HEALTH SUMMARY ======")
    print(f"BMI: {bmi:.2f}")
    print(f"Water Intake: {water} glasses")
    print(f"Sleep Duration: {sleep} hours")
    print("===================================")
    print("Keep up your good work towards better health!")
    print("===================================\n")


# ----------------- MODULE 5: Main Menu -----------------
def main_menu():
    """Main menu for user interaction."""
    bmi = 0
    water = 0
    sleep = 0

    while True:
        print("\n----- Health & Well-being Tracker -----")
        print("1. Calculate BMI")
        print("2. Track Water Intake")
        print("3. Track Sleep")
        print("4. Show Daily Summary")
        print("5. Exit")

        choice = input("Enter your choice (1-5): ")

        if choice == '1':
            bmi = calculate_bmi()
        elif choice == '2':
            water = track_water_intake()
        elif choice == '3':
            sleep = track_sleep()
        elif choice == '4':
            show_summary(bmi, water, sleep)
        elif choice == '5':
            print("Thank you for using the Health & Well-being Tracker!")
            print("Stay healthy and happy! 🌿")
            break
        else:
            print("Invalid choice! Please enter a number between 1 and 5.")


# ----------------- PROGRAM ENTRY POINT -----------------
if __name__ == "__main__":
    main_menu()
