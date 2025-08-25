import java.util.HashMap;
import java.util.Map;

public class DoctorSlotStorage {
    private Map<String, String[][]> doctorSlots; // Map of doctor ID to 2D array of available slots (day x time slots)

    public DoctorSlotStorage(doctorlist docList) {
        doctorSlots = new HashMap<>();
        initializeDoctorSlots(docList);
    }

    // Helper method to add ":00" if minutes are missing (e.g., "9 AM" -> "9:00 AM")
    private String normalizeTime(String time) {
        if (!time.contains(":")) {
            return time.replace(" ", ":00 ");
        }
        return time;
    }

    // Helper method to generate time slots as strings without using DateTime or LocalTime
    private String[][] generateTimeSlots(String startTimeStr, String endTimeStr, String[] daysArray) {
        int dayCount = daysArray.length;
        String[][] slots = new String[dayCount][];

        for (int day = 0; day < dayCount; day++) {
            slots[day] = createTimeSlotsForDay(startTimeStr, endTimeStr);
        }
        return slots;
    }

    // Helper method to create 30-minute interval time slots for a single day
    private String[] createTimeSlotsForDay(String startTime, String endTime) {
        int slotCount = calculateSlotCount(startTime, endTime);
        String[] slots = new String[slotCount];

        String currentTime = startTime;
        for (int i = 0; i < slotCount; i++) {
            String nextTime = addThirtyMinutes(currentTime);
            slots[i] = currentTime + " - " + nextTime;
            currentTime = nextTime;
        }
        return slots;
    }

    // Calculates the number of 30-minute slots between start and end times
    private int calculateSlotCount(String startTime, String endTime) {
        String[] startParts = startTime.split(" ");
        String[] endParts = endTime.split(" ");

        // Assuming "AM" or "PM" is at the end of time strings
        int startHour = Integer.parseInt(startParts[0].split(":")[0]);
        int endHour = Integer.parseInt(endParts[0].split(":")[0]);

        // Account for AM/PM shifts and calculate slot count
        if (startParts[1].equals("PM") && startHour != 12) {
            startHour += 12;
        }
        if (endParts[1].equals("PM") && endHour != 12) {
            endHour += 12;
        }

        int totalStartMinutes = startHour * 60;
        int totalEndMinutes = endHour * 60;

        return (totalEndMinutes - totalStartMinutes) / 30;
    }

    // Adds 30 minutes to the time in "h:mm AM/PM" format
    private String addThirtyMinutes(String time) {
        String[] parts = time.split(" ");
        String amPm = parts[1];
        String[] timeParts = parts[0].split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);

        minute += 30;
        if (minute >= 60) {
            minute -= 60;
            hour += 1;
        }

        if (hour == 12) {
            amPm = amPm.equals("AM") ? "PM" : "AM";
        } else if (hour > 12) {
            hour -= 12;
        }

        return String.format("%d:%02d %s", hour, minute, amPm);
    }

    // Initialize the slot storage for each doctor based on availability
    private void initializeDoctorSlots(doctorlist docList) {
        for (Doctor doctor : docList.getDoctorList()) {
            String availability = doctor.getAvailability();

            if (availability == null || !availability.contains(" ")) {
                System.err.println("Invalid availability format for doctor: " + doctor.getName() + ", availability: " + availability);
                continue;
            }

            // Split into days and times
            String[] availabilityParts = availability.split(" ", 2);
            if (availabilityParts.length < 2) {
                System.err.println("Invalid availability format for doctor: " + doctor.getName() + ", availability: " + availability);
                continue;
            }

            String days = availabilityParts[0]; // e.g., "Mon-Fri"
            String timeRange = availabilityParts[1]; // e.g., "9 AM - 5 PM"

            // Check if time range is valid (i.e., has both start and end times)
            String[] timeRangeParts = timeRange.split(" - ");
            if (timeRangeParts.length < 2) {
                System.err.println("Invalid time range format for doctor: " + doctor.getName() + ", availability: " + availability);
                continue;
            }

            // Normalize start and end times
            String startTime = normalizeTime(timeRangeParts[0].trim());
            String endTime = normalizeTime(timeRangeParts[1].trim());

            // Handle case where multiple days are given, e.g., "Mon-Fri"
            String[] daysArray = handleDayRange(days);  // Split and handle ranges like "Mon-Fri"
            int dayCount = daysArray.length;

            // Generate slots based on the normalized start and end times
            String[][] slots = generateTimeSlots(startTime, endTime, daysArray);
            doctorSlots.put(doctor.getDoctorID(), slots);
        }
    }

    // Helper method to handle day ranges like "Mon-Fri"
    private String[] handleDayRange(String days) {
        if (days.contains("-")) {
            String[] parts = days.split("-");
            String startDay = parts[0].trim();
            String endDay = parts[1].trim();

            // Assuming we're working with only a few predefined days (Mon, Tue, Wed, etc.)
            String[] weekDays = {"Mon", "Tue", "Wed", "Thu", "Fri"};
            int startIdx = -1;
            int endIdx = -1;

            // Find the indexes of start and end days in the weekDays array
            for (int i = 0; i < weekDays.length; i++) {
                if (weekDays[i].equals(startDay)) {
                    startIdx = i;
                }
                if (weekDays[i].equals(endDay)) {
                    endIdx = i;
                }
            }

            // If both start and end days were found, return the days in range
            if (startIdx >= 0 && endIdx >= 0 && startIdx <= endIdx) {
                String[] daysInRange = new String[endIdx - startIdx + 1];
                System.arraycopy(weekDays, startIdx, daysInRange, 0, daysInRange.length);
                return daysInRange;
            }
        }
        return days.split(","); // If no range, split by commas for single days (e.g., "Mon, Wed, Fri")
    }

    // Get available time slots for a doctor on a specific day
    public String[] getAvailableSlots(String doctorID, int dayIndex) {
        String[][] slots = doctorSlots.get(doctorID);
        if (slots != null && dayIndex < slots.length) {
            return slots[dayIndex];
        }
        return new String[0];
    }

    // Book a slot for a doctor on a specific day and time slot index
    public void bookSlot(String doctorID, int dayIndex, int timeSlotIndex) {
        String[][] slots = doctorSlots.get(doctorID);
        if (slots != null && dayIndex < slots.length && timeSlotIndex < slots[dayIndex].length) {
            slots[dayIndex][timeSlotIndex] = null; // Mark the slot as booked
        }
    }
}
