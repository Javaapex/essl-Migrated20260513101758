```java
package com.example.project.soap;

import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.MessageFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private SOAPConnection soapConnection;

    @Mock
    private MessageFactory messageFactory;

    @InjectMocks
    private SoapClient soapClient;

    @Test
    public void testCallSoap() throws Exception {
        // Arrange
        SOAPMessage request = buildRequest("2022-01-01", "2022-01-31");
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
        when(messageFactory.createMessage()).thenReturn(request);

        // Act
        SOAPMessage response = soapClient.callSoap("2022-01-01", "2022-01-31");

        // Assert
        assertEquals(request, response);
    }

    @Test
    public void testCallSoap_InvalidFromDate() {
        // Arrange
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
        when(messageFactory.createMessage()).thenThrow(new Exception("Invalid from date"));

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap("Invalid date", "2022-01-31"));
    }

    @Test
    public void testBuildRequest() throws Exception {
        // Arrange
        SOAPMessage message = messageFactory.createMessage();
        SOAPEnvelope envelope = message.getSOAPPart().getEnvelope();
        SOAPBody body = envelope.getBody();
        SOAPElement method = body.addChildElement("GetTransactionsLog", "tem");

        // Act
        SOAPMessage request = soapClient.buildRequest("2022-01-01", "2022-01-31");

        // Assert
        assertEquals(message, request);
    }

    @Test
    public void testBuildRequest_InvalidToDateTime() {
        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.buildRequest("2022-01-01", "Invalid date"));
    }

    private SOAPMessage buildRequest(String from, String to) throws Exception {
        return soapClient.buildRequest(from, to);
    }
}
```