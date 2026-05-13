```java
package com.example.project.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@ExtendWith(MockitoExtension.class)
public class AttendanceRecordTest {

    @Test
    public void testGetSetUserId() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setUserId("testUserId");
        assertEquals("testUserId", attendanceRecord.getUserId());
    }

    @Test
    public void testGetSetUserName() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setUserName("testUserName");
        assertEquals("testUserName", attendanceRecord.getUserName());
    }

    @Test
    public void testGetSetDate() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setDate(LocalDate.now());
        assertEquals(LocalDate.now(), attendanceRecord.getDate());
    }

    @Test
    public void testGetSetInTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.now());
        assertEquals(LocalDateTime.now(), attendanceRecord.getInTime());
    }

    @Test
    public void testGetSetOutTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setOutTime(LocalDateTime.now());
        assertEquals(LocalDateTime.now(), attendanceRecord.getOutTime());
    }

    @Test
    public void testGetDuration() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.of(2022, 1, 1, 8, 0));
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 14, 30));
        assertEquals("6h 30m", attendanceRecord.getDuration());
    }

    @Test
    public void testGetDurationNullInTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 14, 30));
        assertNull(attendanceRecord.getDuration());
    }

    @Test
    public void testGetDurationNullOutTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.of(2022, 1, 1, 8, 0));
        assertNull(attendanceRecord.getDuration());
    }

    @Test
    public void testUpdateDuration() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.of(2022, 1, 1, 8, 0));
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 14, 30));
        assertEquals("6h 30m", attendanceRecord.getDuration());
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 15, 0));
        assertEquals("7h 0m", attendanceRecord.getDuration());
    }
}
```