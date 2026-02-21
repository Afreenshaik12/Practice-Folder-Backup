"""
Smart Daily Living Assistant
-----------------------------------------
A menu-driven program that helps users track daily energy, transport,
and waste habits to promote SDG 11: Sustainable Cities and Communities.
Author: [Your Name]
Date: November 2025
"""

# ---------------- MODULE 1: Energy Consumption Tracker ----------------
def log_energy_usage():
    """Log user's daily electricity consumption and provide feedback."""
    print("\n--- Energy Consumption Tracker ---")
    units = float(input("Enter today's electricity usage (in kWh): "))

    print(f"You used {units:.2f} kWh today.")
    if units <= 5:
        print("✅ Excellent! You're conserving energy effectively.")
    elif 5 < units <= 10:
        print("⚠️ Moderate usage. Consider turning off unused appliances.")
    else:
        print("🚨 High energy usage! Try switching to LED bulbs or smart timers.")
    
    return units


# ---------------- MODULE 2: Transportation Tracker ----------------
def log_transport():
    """Log user's transport choice and estimate CO₂ emissions."""
    print("\n--- Transportation Tracker ---")
    print("Choose your primary mode of transport today:")
    print("1. Walking or Cycling")
    print("2. Public Transport (Bus/Train)")
    print("3. Personal Vehicle (Car/Bike)")

    choice = input("Enter choice (1-3): ")
    co2 = 0

    if choice == '1':
        co2 = 0
        print("🚶‍♀️ Great! Zero emissions today.")
    elif choice == '2':
        co2 = 2.5
        print("🚍 Efficient choice! Approx. 2.5 kg CO₂ emitted.")
    elif choice == '3':
        co2 = 7.0
        print("🚗 Personal vehicles emit more CO₂ (~7 kg). Consider carpooling next time.")
    else:
        print("Invalid choice. Defaulting to 0 emissions.")
    
    return co2


# ---------------- MODULE 3: Waste Tracker ----------------
def log_waste():
    """Track daily waste output and give recycling suggestions."""
    print("\n--- Waste Tracker ---")
    organic = float(input("Enter amount of organic waste (in kg): "))
    recyclable = float(input("Enter amount of recyclable waste (in kg): "))
    non_recyclable = float(input("Enter amount of non-recyclable waste (in kg): "))

    total_waste = organic + recyclable + non_recyclable
    recycle_rate = (recyclable / total_waste) * 100 if total_waste > 0 else 0

    print(f"Total waste generated: {total_waste:.2f} kg")
    print(f"Recycling rate: {recycle_rate:.2f}%")

    if recycle_rate >= 50:
        print("✅ Great! You're doing well with waste segregation.")
    else:
        print("♻️ Try to recycle more items and compost organic waste.")

    return total_waste, recycle_rate


# ---------------- MODULE 4: Summary ----------------
def show_summary(energy, co2, waste, recycle_rate):
    """Display a sustainability summary for the day."""
    print("\n====== SMART LIVING DAILY SUMMARY ======")
    print(f"Electricity Used: {energy:.2f} kWh")
    print(f"CO₂ Emissions (Transport): {co2:.2f} kg")
    print(f"Total Waste: {waste:.2f} kg (Recycling: {recycle_rate:.2f}%)")
    print("========================================")
    print("💡 Sustainability Tip: Small daily changes lead to a greener future!")
    print("========================================\n")


# ---------------- MODULE 5: Main Menu ----------------
def main_menu():
    """Main menu to navigate smart living options."""
    energy = 0
    co2 = 0
    waste = 0
    recycle_rate = 0

    while True:
        print("\n----- Smart Daily Living Assistant -----")
        print("1. Log Electricity Consumption")
        print("2. Log Transportation Mode")
        print("3. Log Waste Generation")
        print("4. Show Daily Summary")
        print("5. Exit")

        choice = input("Enter your choice (1-5): ")

        if choice == '1':
            energy = log_energy_usage()
        elif choice == '2':
            co2 = log_transport()
        elif choice == '3':
            waste, recycle_rate = log_waste()
        elif choice == '4':
            show_summary(energy, co2, waste, recycle_rate)
        elif choice == '5':
            print("Thank you for using the Smart Daily Living Assistant!")
            print("Keep building sustainable habits for a smarter tomorrow 🌱")
            break
        else:
            print("Invalid input. Please enter a number between 1 and 5.")


# ---------------- PROGRAM ENTRY POINT ----------------
if __name__ == "__main__":
    main_menu()
