package io.sol.cakelightmanagementsystem;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

/**
 * Shows every page of Oxbow in your own application, with the sample data in it.
 *
 * <p><b>This is a viewer, not an application.</b> Nothing is saved and no button changes
 * anything. A button that submits a form opens the page the form names, so you can click
 * through all 23 pages. Delete this class once your own controllers serve them.
 *
 * <p>How to install it is in the README beside this file. Then open
 * {@code http://localhost:8080/oxbow/}, which is the index page.
 */
@Controller
public class OxbowPreviewController {

	/** Read off disk when this file was generated, so it matches the pages you have. */
	private static final List<String> PAGES = List.of(
			"cart",
			"cart-changed",
			"cart-code-rejected",
			"cart-empty",
			"category",
			"checkout",
			"checkout-delivery",
			"checkout-not-paid",
			"checkout-rejected",
			"checkout-review",
			"forgot-password",
			"index",
			"not-found",
			"order",
			"order-confirmed",
			"orders",
			"product",
			"product-added",
			"product-sold-out",
			"register",
			"search",
			"search-empty",
			"sign-in");

	/** What {@code /oxbow/} opens. */
	private static final String LANDING = "index";

	@GetMapping("/oxbow/")
	String index(Model model) {
		return page(LANDING, model);
	}

	/**
	 * Without the slash, every link on the page would resolve one folder too high.
	 */
	@GetMapping("/oxbow")
	String withoutSlash() {
		return "redirect:/oxbow/";
	}

	/**
	 * Every page, with or without the .html suffix.
	 *
	 * <p>The suffix matters: the pages link to each other as {@code suppliers.html} so the plain
	 * HTML edition is clickable straight from a folder, and those links keep working once a
	 * template engine is serving them.
	 *
	 * <p>The pattern excludes a dot deliberately. Without it this mapping also matches
	 * {@code /oxbow/oxbow.css}, answers 404 because that is not a page, and the stylesheet
	 * never reaches the static handler. The symptom is every page rendering as unstyled text,
	 * which looks like the stylesheet is in the wrong place and is not.
	 *
	 * <p>The pages sit in a {@code oxbow/} folder of their own, so they never overwrite a
	 * {@code login.html} or a {@code 404.html} your application already has.
	 */
	@GetMapping({"/oxbow/{page:[a-z0-9-]+}", "/oxbow/{page:[a-z0-9-]+}.html"})
	String page(@PathVariable String page, Model model) {
		requireKnown(page);
		OxbowModel sample = OxbowModel.sample();
		model.addAttribute("model", sample);           // JTE binds @param by name
		sample.asMap().forEach(model::addAttribute);   // Thymeleaf and FreeMarker read by name
		return "oxbow/" + page;
	}

	/**
	 * A button that submits a form. Sign out, save, add and delete all post. Nothing is saved:
	 * the browser is sent to the page the form names, the way an application redirects after
	 * a post. Without this every one of those buttons answers 405 Method Not Allowed.
	 */
	@PostMapping({"/oxbow/{page:[a-z0-9-]+}", "/oxbow/{page:[a-z0-9-]+}.html"})
	String submit(@PathVariable String page) {
		requireKnown(page);
		return "redirect:/oxbow/" + page;
	}

	private static void requireKnown(String page) {
		if (!PAGES.contains(page)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No page called " + page);
		}
	}
}
