package com.test.employees.test.employess.filter;


import jakarta.servlet.FilterChain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(OutputCaptureExtension.class)
class RequestLoggingFilterTest {

    private final RequestLoggingFilter filter =
            new RequestLoggingFilter();

    @Test
    void shouldLogRequestHeaders(CapturedOutput output)
            throws Exception {

        MockHttpServletRequest request =     new MockHttpServletRequest("GET", "/api/employees");

        MockHttpServletResponse response =   new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        request.addHeader("Content-Type", "application/json");
        request.addHeader("User-Agent", "Employee-Test");
        request.addHeader("X-Correlation-ID", "EMP-001");

        filter.doFilter(request, response, chain);

        assertTrue(output.getAll().contains("HTTP Method: GET"));
        assertTrue(output.getAll().contains("Request URI: /api/employees"));
        assertTrue(output.getAll().contains("Content-Type: application/json"));
        assertTrue(output.getAll().contains("User-Agent: Employee-Test"));
        assertTrue(output.getAll().contains("X-Correlation-ID: EMP-001"));

        verify(chain).doFilter(request, response);
    }

    @Test
    void shouldHandleMissingHeaders(CapturedOutput output)
            throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/employees");

        MockHttpServletResponse response = new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        assertTrue(output.getAll().contains("Content-Type: N/A"));
        assertTrue(output.getAll().contains("User-Agent: N/A"));
        assertTrue(output.getAll().contains("X-Correlation-ID: N/A"));

        verify(chain).doFilter(request, response);
    }

    @Test
    void shouldNotLogSensitiveHeaders(CapturedOutput output)
            throws Exception {

        MockHttpServletRequest request =  new MockHttpServletRequest("GET", "/api/employees");

        MockHttpServletResponse response =   new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        request.addHeader("Authorization", "Bearer test-secret-token");
        request.addHeader("Cookie", "session=test-secret-cookie");

        filter.doFilter(request, response, chain);

        assertFalse(output.getAll().contains("test-secret-token"));
        assertFalse(output.getAll().contains("test-secret-cookie"));

        verify(chain).doFilter(request, response);
    }

    @Test
    void shouldSanitizeHeaderValues(CapturedOutput output)
            throws Exception {

        MockHttpServletRequest request =  new MockHttpServletRequest("GET", "/api/employees");

        MockHttpServletResponse response =  new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        request.addHeader("X-Correlation-ID", "EMP\n001");
        request.addHeader("User-Agent", "A".repeat(300));

        filter.doFilter(request, response, chain);

        assertTrue(output.getAll().contains("X-Correlation-ID: EMP_001"));
        assertTrue(output.getAll().contains("User-Agent: " + "A".repeat(256)));
        assertFalse(output.getAll().contains("A".repeat(257)));

        verify(chain).doFilter(request, response);
    }

    @Test
    void shouldLogResponseStatus(CapturedOutput output)
            throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest("POST", "/api/employees");

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        doAnswer(invocation -> {
            response.setStatus(201);
            return null;
        }).when(chain).doFilter(request, response);

        filter.doFilter(request, response, chain);

        assertTrue(output.getAll().contains("HTTP Status: 201"));

        verify(chain).doFilter(request, response);
    }


    @Test
    void shouldLogResponseContentType(CapturedOutput output)
            throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest("GET", "/api/employees");

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        doAnswer(invocation -> {
            response.setContentType("application/json");
            return null;
        }).when(chain).doFilter(request, response);

        filter.doFilter(request, response, chain);

        assertTrue(output.getAll().contains(
                "Response Content-Type: application/json"));

        verify(chain).doFilter(request, response);
    }

    @Test
    void shouldLogExecutionTime(CapturedOutput output)
            throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest("GET", "/api/employees");

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        filter.doFilter(request, response, chain);

        assertTrue(output.getAll().matches(
                "(?s).*Execution Time: \\d+ ms.*"));

        verify(chain).doFilter(request, response);
    }
}