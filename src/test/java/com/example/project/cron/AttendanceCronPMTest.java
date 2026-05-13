```java
package com.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    private static final Logger log = LoggerFactory.getLogger(AttendanceCronPMTest.class);

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    void testSendDailyEmail() {
        // Arrange
        doNothing().when(attendanceController).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
    }

    @Test
    void testSendDailyEmailException() {
        // Arrange
        doThrow(new RuntimeException()).when(attendanceController).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
    }

    @Test
    void testSendWeeklyEmail() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.withDayOfWeek(1);
        LocalDate previousMonday = currentMonday.minusWeeks(1);
        doReturn(currentMonday).when(weeklyReportService).getWeekStartMonday(today);
        doNothing().when(attendanceController).sendWeeklyAttendanceEmailHtml(anyString(), anyString());

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(previousMonday.toString(), "Cron");
    }

    @Test
    void testSendWeeklyEmailException() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.withDayOfWeek(1);
        doReturn(currentMonday).when(weeklyReportService).getWeekStartMonday(today);
        doThrow(new RuntimeException()).when(attendanceController).sendWeeklyAttendanceEmailHtml(anyString(), anyString());

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(anyString(), anyString());
    }
}
```