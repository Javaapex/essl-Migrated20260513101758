```java
package com.example.project.controller;

import com.example.project.model.AttendanceRecord;
import com.example.project.model.AttendanceSoapData;
import com.example.project.model.AttendanceReportLog;
import com.example.project.service.AttendanceService;
import com.example.project.service.EmailService;
import com.example.project.service.WeeklyAttendanceReportService;
import com.example.project.service.AttendanceReportLogService;
import com.example.project.soap.SoapClient;
import com.example.project.soap.SoapParser;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceControllerTest {

    @Mock
    private AttendanceService attendanceService;

    @Mock
    private SoapClient soapClient;

    @Mock
    private EmailService emailService;

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceReportLogService reportLogService;

    @InjectMocks
    private AttendanceController attendanceController;

    @BeforeEach
    void setup() {
        attendanceController = new AttendanceController(attendanceService, soapClient, emailService, weeklyReportService, reportLogService);
    }

    @Test
    void testFetchAttendance() throws Exception {
        // Arrange
        String date = LocalDate.now().toString();
        SOAPMessage response = mock(SOAPMessage.class);
        List<AttendanceSoapData> rawData = new ArrayList<>();
        when(soapClient.callSoap(any(), any())).thenReturn(response);
        when(SoapParser.parse(any())).thenReturn(rawData);
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> result = attendanceController.fetchAttendance(date);

        // Assert
        assertNotNull(result);
        verify(soapClient, times(1)).callSoap(date, date);
        verify(SoapParser.parse(response), times(1));
        verify(attendanceService, times(1)).processSoapData(rawData);
    }

    @Test
    void testGetAttendanceDaily() {
        // Arrange
        String date = LocalDate.now().toString();
        SOAPMessage response = mock(SOAPMessage.class);
        List<AttendanceSoapData> rawData = new ArrayList<>();
        when(soapClient.callSoap(any(), any())).thenReturn(response);
        when(SoapParser.parse(any())).thenReturn(rawData);
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance(date, "daily");

        // Assert
        assertNotNull(result);
        assertEquals(200, result.getStatusCodeValue());
        verify(soapClient, times(1)).callSoap(date, date);
        verify(SoapParser.parse(response), times(1));
        verify(attendanceService, times(1)).processSoapData(rawData);
    }

    @Test
    void testGetAttendanceWeekly() {
        // Arrange
        String date = LocalDate.now().toString();
        SOAPMessage response = mock(SOAPMessage.class);
        List<AttendanceSoapData> rawData = new ArrayList<>();
        when(soapClient.callSoap(any(), any())).thenReturn(response);
        when(SoapParser.parse(any())).thenReturn(rawData);
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now());

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance(date, "weekly");

        // Assert
        assertNotNull(result);
        assertEquals(200, result.getStatusCodeValue());
        verify(soapClient, times(7)).callSoap(any(), any());
        verify(SoapParser.parse(response), times(7));
        verify(attendanceService, times(7)).processSoapData(rawData);
    }

    @Test
    void testSendEmail() {
        // Arrange
        AttendanceController.EmailRequest req = new AttendanceController.EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("test@example.com");
        req.subject = "Test Email";
        req.htmlBody = "Test Email Body";

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.sendEmail(req);

        // Assert
        assertNotNull(result);
        assertEquals(200, result.getStatusCodeValue());
        verify(emailService, times(1)).sendHtmlEmail(any(), any(), any(), any(), any());
    }

    @Test
    void testGetHistory() {
        // Arrange
        List<AttendanceReportLog> logs = new ArrayList<>();
        when(reportLogService.findAll()).thenReturn(logs);

        // Act
        ResponseEntity<List<AttendanceController.HistoryEntry>> result = attendanceController.getHistory();

        // Assert
        assertNotNull(result);
        assertEquals(200, result.getStatusCodeValue());
        verify(reportLogService, times(1)).findAll();
    }

    @Test
    void testBuildSummary() {
        // Act
        String result = attendanceController.buildSummary(1, "Manual");

        // Assert
        assertNotNull(result);
        assertEquals("1 Employee (Manual)", result);
    }
}
```