package dev.pressworks.templates;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.servlet.support.RequestDataValueProcessor;

/**
 * Gives every form in the Veriport pages the hidden fields Spring Security checks.
 *
 * <p>The FreeMarker and JTE pages print a {@code csrf} map of hidden fields inside every form
 * that posts. This puts that map in every model. With Spring Security it holds the CSRF token,
 * so the forms are accepted. Without it the map is empty and the forms are unchanged. The
 * Thymeleaf pages get the same fields from {@code th:action}.
 *
 * <p>It also holds each page until the page is complete, in every edition. Without that, somebody
 * whose first visit is to a long page would see it stop at its first form.
 *
 * <p>Keep it when you delete {@code VeriportPreviewController}. Your own controllers need it too.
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
		// Looked up when a page prints a form, not on every request. Asking for the token
		// starts a session, and a request whose page has no form should not get one.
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

	// Enough for any page here with room for your own data. Raise it if a page of yours is longer.
	private static final int WHOLE_PAGE = 64 * 1024;

	// The server sends the start of a page after 8 KB. Spring Security cannot start a session after
	// that, and these pages ask for one at their first form. So nothing is sent until the page is
	// done. An application without Spring Security has no processor and is left alone.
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
