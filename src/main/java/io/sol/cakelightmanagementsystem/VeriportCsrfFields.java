package io.sol.cakelightmanagementsystem;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.support.RequestDataValueProcessor;

/**
 * Gives every form in the Veriport pages the hidden fields Spring Security checks.
 *
 * <p>The FreeMarker and JTE pages print a {@code csrf} map of hidden fields inside every form
 * that posts. This puts that map in every model. With Spring Security it holds the CSRF token,
 * so the forms are accepted. Without it the map is empty and the forms are unchanged. The
 * Thymeleaf pages do not need this class: {@code th:action} asks Spring for the same fields.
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
	Map<String, String> csrf(HttpServletRequest request) {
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
}
