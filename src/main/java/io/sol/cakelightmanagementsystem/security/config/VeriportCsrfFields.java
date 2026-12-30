package io.sol.cakelightmanagementsystem.security.config;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.servlet.support.RequestDataValueProcessor;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

/**
 * Provides CSRF hidden fields to all JTE views when Spring Security is active.
 * Sets the response buffer size to avoid early commits before CSRF token lookup.
 */
@ControllerAdvice
public class VeriportCsrfFields {

    private final ObjectProvider<RequestDataValueProcessor> fields;

    public VeriportCsrfFields(ObjectProvider<RequestDataValueProcessor> fields) {
        this.fields = fields;
    }

    @ModelAttribute("csrf")
    Map<String, String> csrf(HttpServletRequest request, NativeWebRequest exchange) {
        holdPage(request, exchange.getNativeResponse(HttpServletResponse.class));
        return new AbstractMap<>() {
            private Map<String, String> found;

            @Override
            public Set<Entry<String, String>> entrySet() {
                if (found == null) {
                    RequestDataValueProcessor processor = fields.getIfAvailable();
                    Map<String, String> extra = processor == null ? null : processor.getExtraHiddenFields(request);
                    found = extra == null ? Map.of() : extra;
                }
                return found.entrySet();
            }
        };
    }

    private static final int WHOLE_PAGE = 64 * 1024;

    private void holdPage(HttpServletRequest request, HttpServletResponse response) {
        if (fields.getIfAvailable() == null || response == null || response.isCommitted()
                || request.getDispatcherType() == DispatcherType.ASYNC) {
            return;
        }
        if (response.getBufferSize() < WHOLE_PAGE) {
            response.setBufferSize(WHOLE_PAGE);
        }
    }
}

