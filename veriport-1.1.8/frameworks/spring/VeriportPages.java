package dev.pressworks.templates;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Your first real page: Veriport's suppliers page, served by your own controller with your own
 * data, instead of by {@code VeriportPreviewController}. The guide beside this file walks through
 * it, and {@code frameworks/PAGES.md} lists what every other page reads.
 *
 * <p>Every value here is still the sample's, so the page looks exactly as it did. Replace them one
 * at a time with yours: from your repository, your service, the signed-in user.
 */
@Controller
public class VeriportPages {

	/** What every page shows, set once. Each page's method starts from this. */
	private VeriportModel.Builder everyPage() {
		VeriportModel sample = VeriportModel.sample();
		return VeriportModel.from(sample)
				.brand(sample.brand())
				.brandMark(sample.brandMark());
	}

	// The page also answers on its own file name, suppliers.html, because the pages link to each
	// other that way. Keep both while you build, and every link on it keeps working.
	@GetMapping({ "/veriport/suppliers", "/veriport/suppliers.html" })
	String suppliers(Model model) {
		VeriportModel sample = VeriportModel.sample();
		VeriportModel page = everyPage()
				.suppliers(sample.suppliers())              // yours: List<Supplier>
				.userName(sample.userName())                // yours: String
				.userRole(sample.userRole())                // yours: String
				.userInitials(sample.userInitials())        // yours: String
				.recordCount(sample.recordCount())          // yours: String
				.pageRange(sample.pageRange())              // yours: String
				.documentsDue(sample.documentsDue())        // yours: String
				.build();
		model.addAttribute("model", page);           // JTE reads the whole model by this name
		page.asMap().forEach(model::addAttribute);   // Thymeleaf and FreeMarker read each field by name
		return "veriport/suppliers";
	}
}
