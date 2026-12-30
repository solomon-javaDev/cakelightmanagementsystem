package gg.jte.generated.ondemand.veriport;
import io.sol.cakelightmanagementsystem.order.controller.OrderController;
@SuppressWarnings("unchecked")
@javax.annotation.processing.Generated("gg.jte.TemplateEngine")
public final class JteordersGenerated {
	public static final String JTE_NAME = "veriport/orders.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,0,0,0,8,8,8,15,15,15,15,15,15,22,22,22,23,23,23,23,23,23,30,30,30,30,30,30,31,31,31,42,42,42,46,46,48,48,50,50,50,51,51,51,53,53,55,55,65,65,70,70,72,72,73,73,73,73,73,73,73,73,73,73,73,73,73,73,73,73,73,74,74,89,89,91,91,91,91,91,91,91,92,92,92,93,93,93,94,94,94,95,95,95,96,96,96,96,96,96,96,96,96,96,96,96,97,97,97,97,99,99,104,104,108,108,108,108,108,108,114,114,115,115,115,115,115,115,115,115,115,115,115,115,115,115,115,115,115,116,116,124,0,0,1,2,0,0,0};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel model, java.util.Map<String, String> csrf) {
		jteOutput.writeContent("<!DOCTYPE html>\r\n<html lang=\"en\">\r\n  <head>\r\n    <meta charset=\"utf-8\">\r\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\r\n    <title>Orders — ");
		jteOutput.setContext("title", null);
		jteOutput.writeUserContent(model.brand());
		jteOutput.writeContent("</title>\r\n    <link rel=\"stylesheet\" href=\"/veriport/veriport.css\">\r\n  </head>\r\n  <body>\r\n    <a class=\"skip\" href=\"#main\">Skip to content</a>\r\n    <div class=\"app\">\r\n      <div class=\"sidebar\" role=\"banner\">\r\n        <a class=\"brand\" href=\"/orders\"><span class=\"mark\" aria-hidden=\"true\">");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.brandMark());
		jteOutput.writeContent("</span><span>");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.brand());
		jteOutput.writeContent("</span></a>\r\n        <nav class=\"nav\" aria-label=\"Main\">\r\n          <a href=\"/orders\" aria-current=\"page\"><span>Orders</span></a>\r\n          <a href=\"/products/list\"><span>Catalogue</span></a>\r\n        </nav>\r\n        <div class=\"side-foot\">\r\n          <button class=\"side-user\" type=\"button\" popovertarget=\"user-menu\">\r\n            <span class=\"avatar\" aria-hidden=\"true\">");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.userInitials());
		jteOutput.writeContent("</span>\r\n            <span class=\"side-user-text\"><strong>");
		jteOutput.setContext("strong", null);
		jteOutput.writeUserContent(model.userName());
		jteOutput.writeContent("</strong><span>");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.userRole());
		jteOutput.writeContent("</span></span>\r\n            <span class=\"caret\" aria-hidden=\"true\">▴</span>\r\n          </button>\r\n        </div>\r\n      </div>\r\n      <div class=\"main\">\r\n        <div class=\"topbar-mobile\">\r\n          <a class=\"brand\" href=\"/orders\"><span class=\"mark\" aria-hidden=\"true\">");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.brandMark());
		jteOutput.writeContent("</span><span>");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.brand());
		jteOutput.writeContent("</span></a>\r\n          <button class=\"avatar\" type=\"button\" popovertarget=\"user-menu\" aria-label=\"Account menu\">");
		jteOutput.setContext("button", null);
		jteOutput.writeUserContent(model.userInitials());
		jteOutput.writeContent("</button>\r\n        </div>\r\n        <nav class=\"nav-strip\" aria-label=\"Main\">\r\n          <ul>\r\n            <li><a href=\"/orders\" aria-current=\"page\">Orders</a></li>\r\n            <li><a href=\"/products/list\">Catalogue</a></li>\r\n          </ul>\r\n        </nav>\r\n        <main id=\"main\">\r\n          <div class=\"topbar\">\r\n            <h1>Orders</h1>\r\n            <span class=\"muted tabular\">");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.recordCount());
		jteOutput.writeContent("</span>\r\n            <div class=\"grow\"><a class=\"btn btn-primary\" href=\"/orders/new\">Add order</a></div>\r\n          </div>\r\n\r\n          ");
		if (model.stats() != null && !model.stats().isEmpty()) {
			jteOutput.writeContent("\r\n            <div class=\"stat-grid\" style=\"display: grid; grid-template-columns: repeat(auto-fit, minmax(140px, 1fr)); gap: 1rem; margin-bottom: 1.5rem;\">\r\n              ");
			for (var stat : model.stats()) {
				jteOutput.writeContent("\r\n                <div class=\"card\" style=\"padding: 1rem; border: 1px solid var(--border, #e2e8f0); border-radius: var(--radius, 6px); background: var(--bg-surface, #ffffff);\">\r\n                  <div class=\"muted\" style=\"font-size: 0.8125rem; font-weight: 500; margin-bottom: 0.25rem;\">");
				jteOutput.setContext("div", null);
				jteOutput.writeUserContent(stat.label());
				jteOutput.writeContent("</div>\r\n                  <div style=\"font-size: 1.5rem; font-weight: 700; line-height: 1;\">");
				jteOutput.setContext("div", null);
				jteOutput.writeUserContent(stat.count());
				jteOutput.writeContent("</div>\r\n                </div>\r\n              ");
			}
			jteOutput.writeContent("\r\n            </div>\r\n          ");
		}
		jteOutput.writeContent("\r\n\r\n          <form class=\"toolbar\" action=\"/orders\" method=\"get\">\r\n            <input type=\"search\" name=\"q\" placeholder=\"Filter by customer name or phone\" aria-label=\"Filter by customer name or phone\">\r\n            <div class=\"filters\">\r\n              <a class=\"filter\" href=\"/orders\">All Statuses <span class=\"caret\" aria-hidden=\"true\">▾</span></a>\r\n            </div>\r\n            <a class=\"link-quiet push-right\" href=\"/orders\">Reset</a>\r\n          </form>\r\n\r\n          ");
		if (model.orders().isEmpty()) {
			jteOutput.writeContent("\r\n            <div class=\"card\" style=\"padding: 2.5rem; text-align: center; border: 1px dashed var(--border, #cbd5e1); border-radius: 6px; margin-top: 1rem;\">\r\n              <p class=\"muted\" style=\"margin-bottom: 1rem;\">No orders found in the system.</p>\r\n              <a class=\"btn btn-primary\" href=\"/orders/new\">Create First Order</a>\r\n            </div>\r\n          ");
		} else {
			jteOutput.writeContent("\r\n            <form action=\"#\" method=\"post\">\r\n              ");
			for (var field : csrf.entrySet()) {
				jteOutput.writeContent("\r\n                <input type=\"hidden\"");
				var __jte_html_attribute_0 = field.getKey();
				if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_0)) {
					jteOutput.writeContent(" name=\"");
					jteOutput.setContext("input", "name");
					jteOutput.writeUserContent(__jte_html_attribute_0);
					jteOutput.setContext("input", null);
					jteOutput.writeContent("\"");
				}
				var __jte_html_attribute_1 = field.getValue();
				if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_1)) {
					jteOutput.writeContent(" value=\"");
					jteOutput.setContext("input", "value");
					jteOutput.writeUserContent(__jte_html_attribute_1);
					jteOutput.setContext("input", null);
					jteOutput.writeContent("\"");
				}
				jteOutput.writeContent(">\r\n              ");
			}
			jteOutput.writeContent("\r\n              <div class=\"table-scroll\">\r\n                <table class=\"data\">\r\n                  <thead>\r\n                    <tr>\r\n                      <th class=\"pin\" scope=\"col\">Order ID</th>\r\n                      <th scope=\"col\">Customer Name</th>\r\n                      <th scope=\"col\">Contact Phone</th>\r\n                      <th scope=\"col\">Order Date</th>\r\n                      <th scope=\"col\">Delivery Date</th>\r\n                      <th scope=\"col\">Status</th>\r\n                      <th scope=\"col\" style=\"text-align: right;\">Actions</th>\r\n                    </tr>\r\n                  </thead>\r\n                  <tbody>\r\n                    ");
			for (var o : model.orders()) {
				jteOutput.writeContent("\r\n                      <tr class=\"data-row\">\r\n                        <td class=\"pin\"><a class=\"record\" href=\"/orders/");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(o.id());
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\">#");
				jteOutput.setContext("a", null);
				jteOutput.writeUserContent(o.id());
				jteOutput.writeContent("</a></td>\r\n                        <td><strong>");
				jteOutput.setContext("strong", null);
				jteOutput.writeUserContent(o.customerName());
				jteOutput.writeContent("</strong></td>\r\n                        <td class=\"muted\">");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(o.contactPhone());
				jteOutput.writeContent("</td>\r\n                        <td class=\"muted tabular\">");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(o.orderDateFormatted());
				jteOutput.writeContent("</td>\r\n                        <td class=\"muted tabular\">");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(o.deliveryDateFormatted());
				jteOutput.writeContent("</td>\r\n                        <td><span");
				var __jte_html_attribute_2 = o.statusBadgeClass();
				if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_2)) {
					jteOutput.writeContent(" class=\"");
					jteOutput.setContext("span", "class");
					jteOutput.writeUserContent(__jte_html_attribute_2);
					jteOutput.setContext("span", null);
					jteOutput.writeContent("\"");
				}
				jteOutput.writeContent(">");
				jteOutput.setContext("span", null);
				jteOutput.writeUserContent(o.statusDisplayName());
				jteOutput.writeContent("</span></td>\r\n                        <td style=\"text-align: right;\"><a class=\"btn btn-secondary\" style=\"padding: 0.25rem 0.625rem; font-size: 0.8125rem;\" href=\"/orders/");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(o.id());
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\">View</a></td>\r\n                      </tr>\r\n                    ");
			}
			jteOutput.writeContent("\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </form>\r\n          ");
		}
		jteOutput.writeContent("\r\n        </main>\r\n      </div>\r\n      <nav class=\"layer user-menu\" id=\"user-menu\" popover aria-label=\"Account\">\r\n        <div class=\"user-menu-head\"><strong>");
		jteOutput.setContext("strong", null);
		jteOutput.writeUserContent(model.userName());
		jteOutput.writeContent("</strong><span class=\"trunc\">");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.userRole());
		jteOutput.writeContent("</span></div>\r\n        <ul class=\"user-menu-list\">\r\n          <li><a href=\"/orders\">Orders</a></li>\r\n          <li><a href=\"/products/list\">Catalogue</a></li>\r\n        </ul>\r\n        <form class=\"user-menu-foot\" action=\"/logout\" method=\"post\">\r\n          ");
		for (var field : csrf.entrySet()) {
			jteOutput.writeContent("\r\n            <input type=\"hidden\"");
			var __jte_html_attribute_3 = field.getKey();
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_3)) {
				jteOutput.writeContent(" name=\"");
				jteOutput.setContext("input", "name");
				jteOutput.writeUserContent(__jte_html_attribute_3);
				jteOutput.setContext("input", null);
				jteOutput.writeContent("\"");
			}
			var __jte_html_attribute_4 = field.getValue();
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_4)) {
				jteOutput.writeContent(" value=\"");
				jteOutput.setContext("input", "value");
				jteOutput.writeUserContent(__jte_html_attribute_4);
				jteOutput.setContext("input", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">\r\n          ");
		}
		jteOutput.writeContent("\r\n          <button type=\"submit\">Sign out</button>\r\n        </form>\r\n      </nav>\r\n    </div>\r\n  </body>\r\n</html>\r\n\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel model = (io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel)params.get("model");
		java.util.Map<String, String> csrf = (java.util.Map<String, String>)params.getOrDefault("csrf",  java.util.Map.of());
		render(jteOutput, jteHtmlInterceptor, model, csrf);
	}
}
