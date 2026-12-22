package gg.jte.generated.ondemand.oxbow;
@SuppressWarnings("unchecked")
@javax.annotation.processing.Generated("gg.jte.TemplateEngine")
public final class JtecategoryGenerated {
	public static final String JTE_NAME = "oxbow/category.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,0,0,6,6,6,6,6,6,13,13,13,25,25,25,43,43,43,45,45,45,46,46,46,52,52,53,53,53,53,53,53,53,53,53,53,53,53,53,53,53,53,53,53,53,53,54,54,60,60,61,61,61,61,61,61,61,61,61,61,61,61,61,61,61,61,61,61,61,61,62,62,68,68,69,69,69,69,69,69,69,69,69,69,69,69,69,69,69,69,69,69,69,69,70,70,75,75,76,76,76,76,76,76,76,77,77,77,77,77,77,77,77,77,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,78,79,79,79,79,80,80,80,80,81,81,81,82,82,82,82,82,82,82,83,83,83,83,83,83,83,83,83,83,83,83,83,86,86,89,89,89,91,91,92,92,92,92,92,92,92,92,92,92,92,92,92,92,92,92,92,92,92,92,93,93,94,94,94,94,94,94,94,94,94,101,101,101,101,101,101,112,0,0,0,0,0,0};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, io.sol.cakelightmanagementsystem.OxbowModel model) {
		jteOutput.writeContent("<!DOCTYPE html>\n<html lang=\"en\">\n  <head>\n    <meta charset=\"utf-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n    <title>");
		jteOutput.setContext("title", null);
		jteOutput.writeUserContent(model.categoryName());
		jteOutput.writeContent(" · ");
		jteOutput.setContext("title", null);
		jteOutput.writeUserContent(model.brand());
		jteOutput.writeContent("</title>\n    <link rel=\"stylesheet\" href=\"oxbow/oxbow.css\">\n  </head>\n  <body>\n    <a class=\"skip\" href=\"#main\">Skip to content</a>\n    <header class=\"site-header\">\n      <div class=\"header-inner\">\n        <a class=\"logo\" href=\"index.html\">");
		jteOutput.setContext("a", null);
		jteOutput.writeUserContent(model.brand());
		jteOutput.writeContent("</a>\n        <nav class=\"site-nav\" aria-label=\"Shop\">\n          <ul class=\"nav-list\">\n            <li><a class=\"nav-link\" href=\"category.html\" aria-current=\"page\">Cakes</a></li>\n            <li><a class=\"nav-link\" href=\"index.html\">Other Products</a></li>\n          </ul>\n        </nav>\n        <form class=\"site-search\" aria-label=\"Site\" action=\"search.html\" method=\"get\" role=\"search\">\n          <label class=\"visually-hidden\" for=\"search-top\">Search cakes and confectionery</label>\n          <input class=\"field\" id=\"search-top\" type=\"search\" name=\"q\" placeholder=\"Search\">\n        </form>\n        <p class=\"header-account\"><a class=\"nav-link\" href=\"sign-in.html\">Account</a></p>\n        <a class=\"cart-link\" href=\"cart.html\">Cart (<span class=\"cart-count\">");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.cartCount());
		jteOutput.writeContent("</span>)</a>\n        <button class=\"menu-button\" type=\"button\" popovertarget=\"menu\">Menu</button>\n      </div>\n      <nav class=\"menu\" id=\"menu\" popover aria-label=\"Menu\">\n        <button class=\"menu-close\" type=\"button\" popovertarget=\"menu\" popovertargetaction=\"hide\">Close</button>\n        <ul class=\"menu-list\">\n          <li><a class=\"nav-link\" href=\"category.html\" aria-current=\"page\">Coffee</a></li>\n          <li><a class=\"nav-link\" href=\"index.html#gear\">Brewing gear</a></li>\n          <li><a class=\"nav-link\" href=\"sign-in.html\">Account</a></li>\n        </ul>\n        <form class=\"menu-search\" aria-label=\"Menu\" action=\"search.html\" method=\"get\" role=\"search\">\n          <label class=\"visually-hidden\" for=\"search-menu\">Search coffee and gear</label>\n          <input class=\"field\" id=\"search-menu\" type=\"search\" name=\"q\" placeholder=\"Search coffee and gear\">\n        </form>\n      </nav>\n    </header>\n\n    <main class=\"page\" id=\"main\">\n      <nav class=\"breadcrumb\" aria-label=\"Breadcrumb\"><a href=\"index.html\">Shop</a> / <span>");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.categoryName());
		jteOutput.writeContent("</span></nav>\n      <header class=\"page-head\">\n        <h1 class=\"page-title\">");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(model.categoryName());
		jteOutput.writeContent("</h1>\n        <p class=\"page-lede\">");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(model.categoryIntro());
		jteOutput.writeContent("</p>\n      </header>\n      <nav class=\"filters\" aria-label=\"Filter and sort\">\n        <div class=\"filter-group\">\n          <p class=\"filter-label\">Origin</p>\n          <ul class=\"chips\">\n            ");
		for (var f : model.origins()) {
			jteOutput.writeContent("\n              <li><a class=\"chip\"");
			var __jte_html_attribute_0 = f.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : f.url();
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_0)) {
				jteOutput.writeContent(" href=\"");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(__jte_html_attribute_0);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			var __jte_html_attribute_1 = !f.current() ? null : "true";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_1)) {
				jteOutput.writeContent(" aria-current=\"");
				jteOutput.setContext("a", "aria-current");
				jteOutput.writeUserContent(__jte_html_attribute_1);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">");
			jteOutput.setContext("a", null);
			jteOutput.writeUserContent(f.label());
			jteOutput.writeContent("</a></li>\n            ");
		}
		jteOutput.writeContent("\n          </ul>\n        </div>\n        <div class=\"filter-group\">\n          <p class=\"filter-label\">Roast</p>\n          <ul class=\"chips\">\n            ");
		for (var f : model.roasts()) {
			jteOutput.writeContent("\n              <li><a class=\"chip\"");
			var __jte_html_attribute_2 = f.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : f.url();
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_2)) {
				jteOutput.writeContent(" href=\"");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(__jte_html_attribute_2);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			var __jte_html_attribute_3 = !f.current() ? null : "true";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_3)) {
				jteOutput.writeContent(" aria-current=\"");
				jteOutput.setContext("a", "aria-current");
				jteOutput.writeUserContent(__jte_html_attribute_3);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">");
			jteOutput.setContext("a", null);
			jteOutput.writeUserContent(f.label());
			jteOutput.writeContent("</a></li>\n            ");
		}
		jteOutput.writeContent("\n          </ul>\n        </div>\n        <div class=\"filter-group\">\n          <p class=\"filter-label\">Sort</p>\n          <ul class=\"chips\">\n            ");
		for (var f : model.sorts()) {
			jteOutput.writeContent("\n              <li><a class=\"chip\"");
			var __jte_html_attribute_4 = f.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : f.url();
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_4)) {
				jteOutput.writeContent(" href=\"");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(__jte_html_attribute_4);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			var __jte_html_attribute_5 = !f.current() ? null : "true";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_5)) {
				jteOutput.writeContent(" aria-current=\"");
				jteOutput.setContext("a", "aria-current");
				jteOutput.writeUserContent(__jte_html_attribute_5);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">");
			jteOutput.setContext("a", null);
			jteOutput.writeUserContent(f.label());
			jteOutput.writeContent("</a></li>\n            ");
		}
		jteOutput.writeContent("\n          </ul>\n        </div>\n      </nav>\n      <ul class=\"product-grid\" aria-label=\"Coffee\">\n        ");
		for (var p : model.coffee()) {
			jteOutput.writeContent("\n          <li class=\"product-card");
			jteOutput.setContext("li", "class");
			jteOutput.writeUserContent(p.soldOut() ? " product-card-sold-out" : "");
			jteOutput.setContext("li", null);
			jteOutput.setContext("li", "class");
			jteOutput.writeUserContent(p.onSale() ? " product-card-sale" : "");
			jteOutput.setContext("li", null);
			jteOutput.writeContent("\">\n            <a class=\"product-link\"");
			var __jte_html_attribute_6 = p.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : p.url();
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_6)) {
				jteOutput.writeContent(" href=\"");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(__jte_html_attribute_6);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">\n              ");
			if (!p.photo().isEmpty()) {
				jteOutput.writeContent("<span class=\"product-photo\"><img");
				var __jte_html_attribute_7 = p.photo();
				if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_7)) {
					jteOutput.writeContent(" src=\"");
					jteOutput.setContext("img", "src");
					jteOutput.writeUserContent(__jte_html_attribute_7);
					jteOutput.setContext("img", null);
					jteOutput.writeContent("\"");
				}
				var __jte_html_attribute_8 = p.photoAlt();
				if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_8)) {
					jteOutput.writeContent(" alt=\"");
					jteOutput.setContext("img", "alt");
					jteOutput.writeUserContent(__jte_html_attribute_8);
					jteOutput.setContext("img", null);
					jteOutput.writeContent("\"");
				}
				jteOutput.writeContent(" width=\"800\" height=\"1000\" loading=\"lazy\"></span>");
			} else {
				jteOutput.writeContent("<span class=\"product-photo product-photo-none\"><span class=\"no-photo\">No photo yet</span></span>");
			}
			jteOutput.writeContent("\n              ");
			if (p.soldOut()) {
				jteOutput.writeContent("<span class=\"badge badge-sold-out\">Sold out</span>");
			}
			jteOutput.writeContent("\n              ");
			if (p.onSale()) {
				jteOutput.writeContent("<span class=\"badge badge-sale\">Sale</span>");
			}
			jteOutput.writeContent("\n              <span class=\"product-name\">");
			jteOutput.setContext("span", null);
			jteOutput.writeUserContent(p.name());
			jteOutput.writeContent("</span>\n              ");
			if (!p.notes().isEmpty()) {
				jteOutput.writeContent("<span class=\"product-notes\">");
				jteOutput.setContext("span", null);
				jteOutput.writeUserContent(p.notes());
				jteOutput.writeContent("</span>");
			}
			jteOutput.writeContent("\n              <span class=\"product-price\">");
			if (!p.wasPrice().isEmpty()) {
				jteOutput.writeContent("<s class=\"was\"><span class=\"visually-hidden\">Was </span>");
				jteOutput.setContext("s", null);
				jteOutput.writeUserContent(p.wasPrice());
				jteOutput.writeContent("</s> ");
			}
			if (p.fromPrice()) {
				jteOutput.writeContent("from ");
			}
			jteOutput.writeContent("<span class=\"money\">");
			jteOutput.setContext("span", null);
			jteOutput.writeUserContent(p.price());
			jteOutput.writeContent("</span></span>\n            </a>\n          </li>\n        ");
		}
		jteOutput.writeContent("\n      </ul>\n      <nav class=\"pager\" aria-label=\"Pages\">\n        <p class=\"pager-count\">");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(model.pageRange());
		jteOutput.writeContent("</p>\n        <ul class=\"pager-list\">\n          ");
		for (var pg : model.pages()) {
			jteOutput.writeContent("\n            <li><a class=\"pager-link\"");
			var __jte_html_attribute_9 = pg.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : pg.url();
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_9)) {
				jteOutput.writeContent(" href=\"");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(__jte_html_attribute_9);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			var __jte_html_attribute_10 = !pg.current() ? null : "page";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_10)) {
				jteOutput.writeContent(" aria-current=\"");
				jteOutput.setContext("a", "aria-current");
				jteOutput.writeUserContent(__jte_html_attribute_10);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">");
			jteOutput.setContext("a", null);
			jteOutput.writeUserContent(pg.label());
			jteOutput.writeContent("</a></li>\n          ");
		}
		jteOutput.writeContent("\n          <li><a class=\"pager-link pager-next\"");
		var __jte_html_attribute_11 = model.nextPage().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : model.nextPage();
		if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_11)) {
			jteOutput.writeContent(" href=\"");
			jteOutput.setContext("a", "href");
			jteOutput.writeUserContent(__jte_html_attribute_11);
			jteOutput.setContext("a", null);
			jteOutput.writeContent("\"");
		}
		jteOutput.writeContent(">Next page</a></li>\n        </ul>\n      </nav>\n    </main>\n\n    <footer class=\"site-footer\">\n      <div class=\"footer-inner\">\n        <p class=\"footer-address\"><span>");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.legalName());
		jteOutput.writeContent("</span> · <span>");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(model.address());
		jteOutput.writeContent("</span></p>\n        <ul class=\"footer-links\">\n          <li><a>Shipping</a></li>\n          <li><a>Returns</a></li>\n          <li><a>Contact</a></li>\n        </ul>\n        <p class=\"footer-currency\">Prices in Ugandan Shillings UGX</p>\n      </div>\n    </footer>\n  </body>\n</html>\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		io.sol.cakelightmanagementsystem.OxbowModel model = (io.sol.cakelightmanagementsystem.OxbowModel)params.get("model");
		render(jteOutput, jteHtmlInterceptor, model);
	}
}
