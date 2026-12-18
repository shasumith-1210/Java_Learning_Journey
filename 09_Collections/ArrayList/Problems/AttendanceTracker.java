// Topic - 4 : Attendance Tracker

/*
 * ATTENDANCE TRACKER
 *
 * Maintain student attendance statuses and calculate attendance percentage.
 */

import java.util.ArrayList;

public class AttendanceTracker {
    public static void main(String[] args) {
        ArrayList<Boolean> attendance = new ArrayList<>();
        attendance.add(true);
        attendance.add(true);
        attendance.add(false);
        attendance.add(true);
        attendance.add(false);

        int present = 0;
        for (boolean status : attendance) {
            if (status) present++;
        }

        double percentage = (present * 100.0) / attendance.size();
        System.out.println("Attendance records: " + attendance);
        System.out.println("Present: " + present);
        System.out.println("Absent: " + (attendance.size() - present));
        System.out.printf("Attendance: %.2f%%%n", percentage);
    }
}
