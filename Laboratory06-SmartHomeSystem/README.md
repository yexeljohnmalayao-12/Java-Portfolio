# Laboratory 6 – Smart Home Control System

## About This Lab

In this lab, we are making a **smart home system** in Java.  
The program models different devices like air conditioners, lamps, televisions, and microwaves.  
Each device can be turned on or off and has its own properties like temperature, brightness, or volume.

---

## What I Learned

- How to use **inheritance and method overriding** so each device behaves differently
- How to use **polymorphism** to manage different devices through a common parent class
- How to use **encapsulation** to protect device data
- How to store multiple objects in an **array or list** and control them together

---

## How the Program Works

1. Create a base class `Device` with power status and common methods.
2. Create subclasses for each device type:
   - `AirConditioner` (fan speed, temperature)
   - `LampShade` (brightness, light color)
   - `Television` (channel, volume)
   - `Microwave` (timer, temperature)
3. Each subclass overrides methods to show its own status.
4. In the main program (`SmartHomeSystem.java`):
   - Create instances of each device
   - Turn devices on and off using a single method that works for all devices
   - Display how many devices are powered on

---

## Files in the Project

Laboratory06-SmartHome/
├── src/
│ └── SmartHomeSystem.java
└── README.md

---

- **Device Class** – Parent class for all devices
- **AirConditioner, LampShade, Television, Microwave Class** – Subclasses with device-specific properties and methods
- **SmartHomeSystem.java** – Main program to create devices, turn them on/off, and display status

---

## How to Run

1. Open all `.java` files in your Java IDE.
2. Run `SmartHomeSystem.java`.
3. Watch the devices turn on/off and see their properties updated on the console.

---

## Notes

- Each device shows its own status even when controlled through the parent class
- Polymorphism lets you write one method to control many devices
- Encapsulation keeps device data safe and makes it easy to update properties
- You can add more devices later without changing the main method
