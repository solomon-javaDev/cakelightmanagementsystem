package dev.pressworks.templates;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Your first real page: Oxbow's category page, served by your own controller with your own
 * data, instead of by {@code OxbowPreviewController}. The guide beside this file walks through
 * it, and {@code frameworks/PAGES.md} lists what every other page reads.
 *
 * <p>Every value here is still the sample's, so the page looks exactly as it did. Replace them one
 * at a time with yours: from your repository, your service, the signed-in user.
 */
@Controller
public class OxbowPages {

	/** What every page shows, set once. Each page's method starts from this. */
	private OxbowModel.Builder everyPage() {
		OxbowModel sample = OxbowModel.sample();
		return OxbowModel.from(sample)
				.brand(sample.brand())                      // the shop's name in the header and the title
				.legalName(sample.legalName())              // the footer
				.address(sample.address());                 // the footer
	}

	// The page also answers on its own file name, category.html, because the pages link to each
	// other that way. Keep both while you build, and every link on it keeps working.
	@GetMapping({ "/oxbow/category", "/oxbow/category.html" })
	String category(Model model) {
		OxbowModel sample = OxbowModel.sample();
		OxbowModel page = everyPage()
				.cartCount(sample.cartCount())              // yours: String
				.categoryName(sample.categoryName())        // yours: String
				.categoryIntro(sample.categoryIntro())      // yours: String
				.origins(sample.origins())                  // yours: List<Filter>
				.roasts(sample.roasts())                    // yours: List<Filter>
				.sorts(sample.sorts())                      // yours: List<Filter>
				.coffee(sample.coffee())                    // yours: List<Product>
				.pageRange(sample.pageRange())              // yours: String
				.pages(sample.pages())                      // yours: List<Filter>
				.nextPage(sample.nextPage())                // yours: String
				.build();
		model.addAttribute("model", page);           // JTE reads the whole model by this name
		page.asMap().forEach(model::addAttribute);   // Thymeleaf and FreeMarker read each field by name
		return "oxbow/category";
	}
}
