🌡️ Overall Concept
🔹 1. Data Collection (Like a Sensor)
The program collects 24 temperature readings (one for each hour of a day).
These values are stored in an array.
Input is validated to avoid wrong data.

👉 This simulates how a real IoT device records data continuously.

🔹 2. Real-Time Monitoring & Alerts

While taking input, the system immediately checks for abnormal conditions:

❄️ Low Temperature Alert
If temperature goes below 13°C
The system:
Shows alert message
Plays alarm sound
🔥 High Temperature Alert
If two consecutive readings > 38.5°C
This avoids false alarms (only triggers if problem persists)

👉 This mimics smart monitoring systems used in hospitals, weather stations, etc.

🔹 3. Alarm System (Parallel Execution)
Alarm runs using a separate thread
It keeps beeping until user stops it

👉 Concept:

Main program → continues work
Alarm → runs independently

This is similar to real systems where alerts run without stopping the main process.

🔹 4. Data Analysis

After collecting all readings, the program:

Counts total high alerts
Counts total low alerts
Finds maximum temperature

👉 This is basic data analytics on collected sensor data.

🔹 5. Search Functionality

User can interact with stored data:

🔍 Find temperature by time
🔍 Find time by temperature

👉 This simulates data retrieval from logs/database

🧠 Big Picture (Very Important)

Your code combines 4 main ideas:

1. Data Acquisition

→ Taking hourly inputs

2. Real-Time Decision Making

→ Detecting abnormal conditions instantly

3. Concurrent Processing

→ Alarm runs using threads

4. Data Storage & Retrieval

→ Array + search operations

🏭 Real-World Equivalent

Your program is similar to systems used in:

🏥 Patient monitoring (body temperature alerts)
🌦️ Weather monitoring stations
🏭 Industrial safety systems
🌱 Smart agriculture (crop temperature monitoring)
