package io.sol.cakelightmanagementsystem;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Everything the Oxbow pages show, in one object, with sample values.
 *
 * <p>Every page reads this model. The sample is what the pages show as they ship: replace it with
 * your own data, a page at a time. {@code frameworks/PAGES.md} lists what each page reads, and
 * {@link #from} starts a copy you change one field at a time. Every record has {@code with}
 * methods that do the same for it, so changing one value never means retyping the rest.
 *
 * <p>Two rules keep every engine working. Everything displayed is a String, formatted the way it
 * should read, because FreeMarker formats a raw number for the reader's locale and the others do
 * not. And nothing is null: pass "" or an empty list instead, because FreeMarker stops on a null.
 *
 * <p>Oxbow is a shop: the shelves, one product, the cart and checkout, and the orders afterwards.
 * Some pages show the same thing in another state: the product with an option sold out, the cart
 * after it changed, the address form after it was rejected. Each state has its own field here,
 * because every page renders from this one model.
 *
 * <p>Every field is a value at least one page shows, and these are the pages:
 * <ul>
 * <li>{@code brand}: every page, the shop's name in the header and the title</li>
 * <li>{@code legalName}: every page, the footer</li>
 * <li>{@code address}: every page, the footer</li>
 * <li>{@code cartCount}: the header, on every page with something in the cart</li>
 * <li>{@code emptyCartCount}: the header on cart-empty and after the order; deliberately "0"</li>
 * <li>{@code featuredHeadline}: index, the hero</li>
 * <li>{@code featuredCoffee}: index</li>
 * <li>{@code featuredGear}: index</li>
 * <li>{@code categoryName}: category</li>
 * <li>{@code categoryIntro}: category</li>
 * <li>{@code origins}: category</li>
 * <li>{@code roasts}: category</li>
 * <li>{@code sorts}: category</li>
 * <li>{@code coffee}: category, its first page</li>
 * <li>{@code featured}: index, the product in the hero</li>
 * <li>{@code pageRange}: category</li>
 * <li>{@code pages}: category, the numbered page links</li>
 * <li>{@code nextPage}: category, the link to the next page</li>
 * <li>{@code query}: search</li>
 * <li>{@code resultCount}: search</li>
 * <li>{@code results}: search</li>
 * <li>{@code emptyQuery}: search-empty</li>
 * <li>{@code emptyAdvice}: search-empty, a line on what to try instead</li>
 * <li>{@code popular}: search-empty</li>
 * <li>{@code product}: product and product-added</li>
 * <li>{@code soldOutProduct}: product-sold-out, the same product with its 1 kg bag sold out</li>
 * <li>{@code added}: product-added</li>
 * <li>{@code cart}: cart, cart-code-rejected and every checkout page</li>
 * <li>{@code codeEntry}: cart and cart-changed, the discount code box</li>
 * <li>{@code rejectedCode}: cart-code-rejected</li>
 * <li>{@code thisMonth}: cart-empty</li>
 * <li>{@code changedCart}: cart-changed</li>
 * <li>{@code changes}: cart-changed, what changed and how</li>
 * <li>{@code addressForm}: checkout</li>
 * <li>{@code rejectedAddress}: checkout-rejected</li>
 * <li>{@code contactEmail}: checkout-delivery, checkout-review and checkout-not-paid</li>
 * <li>{@code shipTo}: checkout-delivery, checkout-review and checkout-not-paid</li>
 * <li>{@code deliveryOptions}: checkout-delivery</li>
 * <li>{@code delivery}: checkout-review, the chosen delivery in a sentence</li>
 * <li>{@code paymentProblem}: checkout-not-paid</li>
 * <li>{@code customerFirstName}: order-confirmed</li>
 * <li>{@code customerEmail}: order-confirmed and orders</li>
 * <li>{@code orders}: orders, newest first</li>
 * <li>{@code placed}: order-confirmed, the order just placed</li>
 * <li>{@code shipped}: order, one order on its way</li>
 * <li>{@code gone}: not-found, the product no longer sold</li>
 * <li>{@code nearest}: not-found</li>
 * <li>{@code signIn}: sign-in</li>
 * <li>{@code registration}: register</li>
 * <li>{@code resetRequest}: forgot-password</li>
 * </ul>
 */
public record OxbowModel(
		String brand,
		String legalName,
		String address,
		String cartCount,
		String emptyCartCount,
		String featuredHeadline,
		List<Product> featuredCoffee,
		List<Product> featuredGear,
		String categoryName,
		String categoryIntro,
		List<Filter> origins,
		List<Filter> roasts,
		List<Filter> sorts,
		List<Product> coffee,
		Product featured,
		String pageRange,
		List<Filter> pages,
		String nextPage,
		String query,
		String resultCount,
		List<Product> results,
		String emptyQuery,
		String emptyAdvice,
		List<Product> popular,
		ProductDetail product,
		ProductDetail soldOutProduct,
		Addition added,
		Cart cart,
		Field codeEntry,
		Field rejectedCode,
		List<Product> thisMonth,
		Cart changedCart,
		List<Change> changes,
		AddressForm addressForm,
		AddressForm rejectedAddress,
		String contactEmail,
		Address shipTo,
		List<DeliveryOption> deliveryOptions,
		String delivery,
		Notice paymentProblem,
		String customerFirstName,
		String customerEmail,
		List<Order> orders,
		Order placed,
		Order shipped,
		String gone,
		List<Product> nearest,
		SignInForm signIn,
		RegisterForm registration,
		ResetForm resetRequest) {

	/** A product as a card on a shelf, in a grid or in search results. */
	public record Product(
			String name,
			String url, // its page
			String photo, // the picture's address, or empty when it has none
			String photoAlt,
			String notes, // origin and tasting notes, or empty
			boolean fromPrice, // the price is the smallest size's, so it reads "from"
			String price,
			String wasPrice, // the price before a sale, or empty
			boolean onSale,
			boolean soldOut) {

		/** A copy with {@code name} changed. */
		public Product withName(String name) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code url} changed. */
		public Product withUrl(String url) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code photo} changed. */
		public Product withPhoto(String photo) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code photoAlt} changed. */
		public Product withPhotoAlt(String photoAlt) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code notes} changed. */
		public Product withNotes(String notes) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code fromPrice} changed. */
		public Product withFromPrice(boolean fromPrice) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code price} changed. */
		public Product withPrice(String price) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code wasPrice} changed. */
		public Product withWasPrice(String wasPrice) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code onSale} changed. */
		public Product withOnSale(boolean onSale) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}

		/** A copy with {@code soldOut} changed. */
		public Product withSoldOut(boolean soldOut) {
			return new Product(name, url, photo, photoAlt, notes, fromPrice, price, wasPrice, onSale, soldOut);
		}
	}

	/** One link in a row of filters, sorts or page numbers. */
	public record Filter(
			String label,
			String url,
			boolean current) {

		/** A copy with {@code label} changed. */
		public Filter withLabel(String label) {
			return new Filter(label, url, current);
		}

		/** A copy with {@code url} changed. */
		public Filter withUrl(String url) {
			return new Filter(label, url, current);
		}

		/** A copy with {@code current} changed. */
		public Filter withCurrent(boolean current) {
			return new Filter(label, url, current);
		}
	}

	/** One product on its own page. */
	public record ProductDetail(
			String name,
			String category, // the breadcrumb
			String categoryUrl,
			String meta, // origin, process and roast in one line
			String price, // the smallest size's
			String unit, // what that price buys
			List<Photo> photos,
			List<Choice> weights,
			List<Choice> grinds,
			String blocked, // why the chosen options cannot go in the cart, or empty
			String soldOutTitle, // the sold-out notice's heading, or empty
			String soldOutText,
			String notifyLabel,
			String dispatch, // when it ships, or empty when the chosen option cannot
			String description,
			String pairing, // a line on what it suits
			List<Fact> details) {

		/** A copy with {@code name} changed. */
		public ProductDetail withName(String name) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code category} changed. */
		public ProductDetail withCategory(String category) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code categoryUrl} changed. */
		public ProductDetail withCategoryUrl(String categoryUrl) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code meta} changed. */
		public ProductDetail withMeta(String meta) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code price} changed. */
		public ProductDetail withPrice(String price) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code unit} changed. */
		public ProductDetail withUnit(String unit) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code photos} changed. */
		public ProductDetail withPhotos(List<Photo> photos) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code weights} changed. */
		public ProductDetail withWeights(List<Choice> weights) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code grinds} changed. */
		public ProductDetail withGrinds(List<Choice> grinds) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code blocked} changed. */
		public ProductDetail withBlocked(String blocked) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code soldOutTitle} changed. */
		public ProductDetail withSoldOutTitle(String soldOutTitle) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code soldOutText} changed. */
		public ProductDetail withSoldOutText(String soldOutText) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code notifyLabel} changed. */
		public ProductDetail withNotifyLabel(String notifyLabel) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code dispatch} changed. */
		public ProductDetail withDispatch(String dispatch) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code description} changed. */
		public ProductDetail withDescription(String description) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code pairing} changed. */
		public ProductDetail withPairing(String pairing) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}

		/** A copy with {@code details} changed. */
		public ProductDetail withDetails(List<Fact> details) {
			return new ProductDetail(name, category, categoryUrl, meta, price, unit, photos, weights, grinds, blocked, soldOutTitle, soldOutText, notifyLabel, dispatch, description, pairing, details);
		}
	}

	/** One picture in a product's gallery. */
	public record Photo(
			String id, // the anchor its thumbnail links to
			String src,
			String alt) {

		/** A copy with {@code id} changed. */
		public Photo withId(String id) {
			return new Photo(id, src, alt);
		}

		/** A copy with {@code src} changed. */
		public Photo withSrc(String src) {
			return new Photo(id, src, alt);
		}

		/** A copy with {@code alt} changed. */
		public Photo withAlt(String alt) {
			return new Photo(id, src, alt);
		}
	}

	/** One option a product comes in: a weight or a grind. */
	public record Choice(
			String value,
			String label,
			String price, // empty where the option does not change the price
			String status, // a word on its availability, or empty
			boolean chosen,
			boolean soldOut) {

		/** A copy with {@code value} changed. */
		public Choice withValue(String value) {
			return new Choice(value, label, price, status, chosen, soldOut);
		}

		/** A copy with {@code label} changed. */
		public Choice withLabel(String label) {
			return new Choice(value, label, price, status, chosen, soldOut);
		}

		/** A copy with {@code price} changed. */
		public Choice withPrice(String price) {
			return new Choice(value, label, price, status, chosen, soldOut);
		}

		/** A copy with {@code status} changed. */
		public Choice withStatus(String status) {
			return new Choice(value, label, price, status, chosen, soldOut);
		}

		/** A copy with {@code chosen} changed. */
		public Choice withChosen(boolean chosen) {
			return new Choice(value, label, price, status, chosen, soldOut);
		}

		/** A copy with {@code soldOut} changed. */
		public Choice withSoldOut(boolean soldOut) {
			return new Choice(value, label, price, status, chosen, soldOut);
		}
	}

	/** One line in a product's details. */
	public record Fact(
			String label,
			String value) {

		/** A copy with {@code label} changed. */
		public Fact withLabel(String label) {
			return new Fact(label, value);
		}

		/** A copy with {@code value} changed. */
		public Fact withValue(String value) {
			return new Fact(label, value);
		}
	}

	/** What "Add to cart" just added. */
	public record Addition(
			String quantity,
			String name,
			String options,
			String total,
			String cartItems, // how many items the cart has now
			String cartSubtotal) {

		/** A copy with {@code quantity} changed. */
		public Addition withQuantity(String quantity) {
			return new Addition(quantity, name, options, total, cartItems, cartSubtotal);
		}

		/** A copy with {@code name} changed. */
		public Addition withName(String name) {
			return new Addition(quantity, name, options, total, cartItems, cartSubtotal);
		}

		/** A copy with {@code options} changed. */
		public Addition withOptions(String options) {
			return new Addition(quantity, name, options, total, cartItems, cartSubtotal);
		}

		/** A copy with {@code total} changed. */
		public Addition withTotal(String total) {
			return new Addition(quantity, name, options, total, cartItems, cartSubtotal);
		}

		/** A copy with {@code cartItems} changed. */
		public Addition withCartItems(String cartItems) {
			return new Addition(quantity, name, options, total, cartItems, cartSubtotal);
		}

		/** A copy with {@code cartSubtotal} changed. */
		public Addition withCartSubtotal(String cartSubtotal) {
			return new Addition(quantity, name, options, total, cartItems, cartSubtotal);
		}
	}

	/** The cart, as the cart page and every checkout page show it. */
	public record Cart(
			List<CartLine> lines,
			String count, // how many items, for the phone's checkout summary
			Totals totals,
			String freeShippingGap, // how far from free shipping, or empty once there
			String nextStep, // what a changed cart needs before checkout, or empty
			String blocked) { // why checkout is off, or empty

		/** A copy with {@code lines} changed. */
		public Cart withLines(List<CartLine> lines) {
			return new Cart(lines, count, totals, freeShippingGap, nextStep, blocked);
		}

		/** A copy with {@code count} changed. */
		public Cart withCount(String count) {
			return new Cart(lines, count, totals, freeShippingGap, nextStep, blocked);
		}

		/** A copy with {@code totals} changed. */
		public Cart withTotals(Totals totals) {
			return new Cart(lines, count, totals, freeShippingGap, nextStep, blocked);
		}

		/** A copy with {@code freeShippingGap} changed. */
		public Cart withFreeShippingGap(String freeShippingGap) {
			return new Cart(lines, count, totals, freeShippingGap, nextStep, blocked);
		}

		/** A copy with {@code nextStep} changed. */
		public Cart withNextStep(String nextStep) {
			return new Cart(lines, count, totals, freeShippingGap, nextStep, blocked);
		}

		/** A copy with {@code blocked} changed. */
		public Cart withBlocked(String blocked) {
			return new Cart(lines, count, totals, freeShippingGap, nextStep, blocked);
		}
	}

	/** One product in a cart or an order. */
	public record CartLine(
			String id, // what the line's buttons post
			String name,
			String url,
			String photo, // or empty
			String photoAlt,
			String options,
			String wasPrice, // the price before it went up, or empty
			String unitPrice,
			String note, // what changed about it, or empty
			String fewer, // the quantity the minus button asks for
			String quantity,
			String more, // the quantity the plus button asks for
			String total,
			boolean priceUp,
			boolean soldOut) {

		/** A copy with {@code id} changed. */
		public CartLine withId(String id) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code name} changed. */
		public CartLine withName(String name) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code url} changed. */
		public CartLine withUrl(String url) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code photo} changed. */
		public CartLine withPhoto(String photo) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code photoAlt} changed. */
		public CartLine withPhotoAlt(String photoAlt) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code options} changed. */
		public CartLine withOptions(String options) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code wasPrice} changed. */
		public CartLine withWasPrice(String wasPrice) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code unitPrice} changed. */
		public CartLine withUnitPrice(String unitPrice) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code note} changed. */
		public CartLine withNote(String note) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code fewer} changed. */
		public CartLine withFewer(String fewer) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code quantity} changed. */
		public CartLine withQuantity(String quantity) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code more} changed. */
		public CartLine withMore(String more) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code total} changed. */
		public CartLine withTotal(String total) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code priceUp} changed. */
		public CartLine withPriceUp(boolean priceUp) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}

		/** A copy with {@code soldOut} changed. */
		public CartLine withSoldOut(boolean soldOut) {
			return new CartLine(id, name, url, photo, photoAlt, options, wasPrice, unitPrice, note, fewer, quantity, more, total, priceUp, soldOut);
		}
	}

	/** The sums under a cart or an order. */
	public record Totals(
			String subtotal,
			String shippingLabel,
			String shipping,
			String taxLabel,
			String tax,
			String total,
			String currency) {

		/** A copy with {@code subtotal} changed. */
		public Totals withSubtotal(String subtotal) {
			return new Totals(subtotal, shippingLabel, shipping, taxLabel, tax, total, currency);
		}

		/** A copy with {@code shippingLabel} changed. */
		public Totals withShippingLabel(String shippingLabel) {
			return new Totals(subtotal, shippingLabel, shipping, taxLabel, tax, total, currency);
		}

		/** A copy with {@code shipping} changed. */
		public Totals withShipping(String shipping) {
			return new Totals(subtotal, shippingLabel, shipping, taxLabel, tax, total, currency);
		}

		/** A copy with {@code taxLabel} changed. */
		public Totals withTaxLabel(String taxLabel) {
			return new Totals(subtotal, shippingLabel, shipping, taxLabel, tax, total, currency);
		}

		/** A copy with {@code tax} changed. */
		public Totals withTax(String tax) {
			return new Totals(subtotal, shippingLabel, shipping, taxLabel, tax, total, currency);
		}

		/** A copy with {@code total} changed. */
		public Totals withTotal(String total) {
			return new Totals(subtotal, shippingLabel, shipping, taxLabel, tax, total, currency);
		}

		/** A copy with {@code currency} changed. */
		public Totals withCurrency(String currency) {
			return new Totals(subtotal, shippingLabel, shipping, taxLabel, tax, total, currency);
		}
	}

	/** One text field: what is in it, and what is wrong with it. */
	public record Field(
			String value,
			String error) { // empty when the value is fine

		/** A copy with {@code value} changed. */
		public Field withValue(String value) {
			return new Field(value, error);
		}

		/** A copy with {@code error} changed. */
		public Field withError(String error) {
			return new Field(value, error);
		}
	}

	/** One thing that changed in the cart since it was last seen. */
	public record Change(
			String name,
			String text) {

		/** A copy with {@code name} changed. */
		public Change withName(String name) {
			return new Change(name, text);
		}

		/** A copy with {@code text} changed. */
		public Change withText(String text) {
			return new Change(name, text);
		}
	}

	/** The address form, as checkout fills it in and as it comes back rejected. */
	public record AddressForm(
			List<Problem> problems, // one link per bad field, in page order
			Field email,
			Field name,
			Field street,
			Field street2,
			Field city,
			Options state,
			Field zip,
			Field phone) {

		/** A copy with {@code problems} changed. */
		public AddressForm withProblems(List<Problem> problems) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}

		/** A copy with {@code email} changed. */
		public AddressForm withEmail(Field email) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}

		/** A copy with {@code name} changed. */
		public AddressForm withName(Field name) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}

		/** A copy with {@code street} changed. */
		public AddressForm withStreet(Field street) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}

		/** A copy with {@code street2} changed. */
		public AddressForm withStreet2(Field street2) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}

		/** A copy with {@code city} changed. */
		public AddressForm withCity(Field city) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}

		/** A copy with {@code state} changed. */
		public AddressForm withState(Options state) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}

		/** A copy with {@code zip} changed. */
		public AddressForm withZip(Field zip) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}

		/** A copy with {@code phone} changed. */
		public AddressForm withPhone(Field phone) {
			return new AddressForm(problems, email, name, street, street2, city, state, zip, phone);
		}
	}

	/** A select's choices, and what is wrong with the one chosen. */
	public record Options(
			List<Option> items,
			String error) { // empty when the choice is fine

		/** A copy with {@code items} changed. */
		public Options withItems(List<Option> items) {
			return new Options(items, error);
		}

		/** A copy with {@code error} changed. */
		public Options withError(String error) {
			return new Options(items, error);
		}
	}

	/** One choice in a select. */
	public record Option(
			String value,
			String label,
			boolean chosen) {

		/** A copy with {@code value} changed. */
		public Option withValue(String value) {
			return new Option(value, label, chosen);
		}

		/** A copy with {@code label} changed. */
		public Option withLabel(String label) {
			return new Option(value, label, chosen);
		}

		/** A copy with {@code chosen} changed. */
		public Option withChosen(boolean chosen) {
			return new Option(value, label, chosen);
		}
	}

	/** A link from the error summary to the field that needs correcting. */
	public record Problem(
			String target, // the id of the field to jump to
			String label) {

		/** A copy with {@code target} changed. */
		public Problem withTarget(String target) {
			return new Problem(target, label);
		}

		/** A copy with {@code label} changed. */
		public Problem withLabel(String label) {
			return new Problem(target, label);
		}
	}

	/** Where an order goes. */
	public record Address(
			String name,
			String street,
			String street2, // or empty
			String cityLine
	) { // city, state and ZIP code

		/** A copy with {@code name} changed. */
		public Address withName(String name) {
			return new Address(name, street, street2, cityLine);
		}

		/** A copy with {@code street} changed. */
		public Address withStreet(String street) {
			return new Address(name, street, street2, cityLine);
		}

		/** A copy with {@code street2} changed. */
		public Address withStreet2(String street2) {
			return new Address(name, street, street2, cityLine);
		}

		/** A copy with {@code cityLine} changed. */
		public Address withCityLine(String cityLine) {
			return new Address(name, street, street2, cityLine);
		}
	}

	/** One way to get the order. */
	public record DeliveryOption(
			String value,
			String name,
			String when,
			String price,
			boolean chosen) {

		/** A copy with {@code value} changed. */
		public DeliveryOption withValue(String value) {
			return new DeliveryOption(value, name, when, price, chosen);
		}

		/** A copy with {@code name} changed. */
		public DeliveryOption withName(String name) {
			return new DeliveryOption(value, name, when, price, chosen);
		}

		/** A copy with {@code when} changed. */
		public DeliveryOption withWhen(String when) {
			return new DeliveryOption(value, name, when, price, chosen);
		}

		/** A copy with {@code price} changed. */
		public DeliveryOption withPrice(String price) {
			return new DeliveryOption(value, name, when, price, chosen);
		}

		/** A copy with {@code chosen} changed. */
		public DeliveryOption withChosen(boolean chosen) {
			return new DeliveryOption(value, name, when, price, chosen);
		}
	}

	/** An unhappy page's three answers. */
	public record Notice(
			String happened,
			String meansNow,
			String whatToDo) {

		/** A copy with {@code happened} changed. */
		public Notice withHappened(String happened) {
			return new Notice(happened, meansNow, whatToDo);
		}

		/** A copy with {@code meansNow} changed. */
		public Notice withMeansNow(String meansNow) {
			return new Notice(happened, meansNow, whatToDo);
		}

		/** A copy with {@code whatToDo} changed. */
		public Notice withWhatToDo(String whatToDo) {
			return new Notice(happened, meansNow, whatToDo);
		}
	}

	/** An order, as a row in the history and on its own page. */
	public record Order(
			String number,
			String url,
			String placedOn,
			String itemCount,
			String status,
			String statusClass, // the badge colour
			String note, // a word on a refund or a cancellation, or empty
			String summary, // where it is, in a sentence, or empty
			List<Event> events,
			List<CartLine> lines,
			Totals totals,
			String paidWith, // the card's last four digits
			String paidOn, // or empty
			Address shipTo,
			String shipping,
			String returnsBy) { // the day the return window closes, or empty

		/** A copy with {@code number} changed. */
		public Order withNumber(String number) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code url} changed. */
		public Order withUrl(String url) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code placedOn} changed. */
		public Order withPlacedOn(String placedOn) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code itemCount} changed. */
		public Order withItemCount(String itemCount) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code status} changed. */
		public Order withStatus(String status) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code statusClass} changed. */
		public Order withStatusClass(String statusClass) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code note} changed. */
		public Order withNote(String note) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code summary} changed. */
		public Order withSummary(String summary) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code events} changed. */
		public Order withEvents(List<Event> events) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code lines} changed. */
		public Order withLines(List<CartLine> lines) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code totals} changed. */
		public Order withTotals(Totals totals) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code paidWith} changed. */
		public Order withPaidWith(String paidWith) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code paidOn} changed. */
		public Order withPaidOn(String paidOn) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code shipTo} changed. */
		public Order withShipTo(Address shipTo) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code shipping} changed. */
		public Order withShipping(String shipping) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}

		/** A copy with {@code returnsBy} changed. */
		public Order withReturnsBy(String returnsBy) {
			return new Order(number, url, placedOn, itemCount, status, statusClass, note, summary, events, lines, totals, paidWith, paidOn, shipTo, shipping, returnsBy);
		}
	}

	/** One step in an order's life. */
	public record Event(
			String date,
			String text,
			String tracking, // a tracking number, or empty
			String trackingUrl,
			boolean done,
			boolean current) {

		/** A copy with {@code date} changed. */
		public Event withDate(String date) {
			return new Event(date, text, tracking, trackingUrl, done, current);
		}

		/** A copy with {@code text} changed. */
		public Event withText(String text) {
			return new Event(date, text, tracking, trackingUrl, done, current);
		}

		/** A copy with {@code tracking} changed. */
		public Event withTracking(String tracking) {
			return new Event(date, text, tracking, trackingUrl, done, current);
		}

		/** A copy with {@code trackingUrl} changed. */
		public Event withTrackingUrl(String trackingUrl) {
			return new Event(date, text, tracking, trackingUrl, done, current);
		}

		/** A copy with {@code done} changed. */
		public Event withDone(boolean done) {
			return new Event(date, text, tracking, trackingUrl, done, current);
		}

		/** A copy with {@code current} changed. */
		public Event withCurrent(boolean current) {
			return new Event(date, text, tracking, trackingUrl, done, current);
		}
	}

	/** The sign-in form, as it first shows and as it comes back. */
	public record SignInForm(
			String notice, // a line above the form, like the reset link just sent, or empty
			String problem, // why the email and password did not sign in, or empty
			Field email,
			String passwordError) { // empty when the password is fine; a password is never sent back

		/** A copy with {@code notice} changed. */
		public SignInForm withNotice(String notice) {
			return new SignInForm(notice, problem, email, passwordError);
		}

		/** A copy with {@code problem} changed. */
		public SignInForm withProblem(String problem) {
			return new SignInForm(notice, problem, email, passwordError);
		}

		/** A copy with {@code email} changed. */
		public SignInForm withEmail(Field email) {
			return new SignInForm(notice, problem, email, passwordError);
		}

		/** A copy with {@code passwordError} changed. */
		public SignInForm withPasswordError(String passwordError) {
			return new SignInForm(notice, problem, email, passwordError);
		}
	}

	/** The form that creates an account, as it first shows and as it comes back. */
	public record RegisterForm(
			List<Problem> problems, // one link per bad field, in page order
			Field name,
			Field email,
			String passwordError, // empty when the password is fine; a password is never sent back
			boolean news) { // ticked to get the roast of the month by email

		/** A copy with {@code problems} changed. */
		public RegisterForm withProblems(List<Problem> problems) {
			return new RegisterForm(problems, name, email, passwordError, news);
		}

		/** A copy with {@code name} changed. */
		public RegisterForm withName(Field name) {
			return new RegisterForm(problems, name, email, passwordError, news);
		}

		/** A copy with {@code email} changed. */
		public RegisterForm withEmail(Field email) {
			return new RegisterForm(problems, name, email, passwordError, news);
		}

		/** A copy with {@code passwordError} changed. */
		public RegisterForm withPasswordError(String passwordError) {
			return new RegisterForm(problems, name, email, passwordError, news);
		}

		/** A copy with {@code news} changed. */
		public RegisterForm withNews(boolean news) {
			return new RegisterForm(problems, name, email, passwordError, news);
		}
	}

	/** The form that asks for a reset link. */
	public record ResetForm(
			Field email) {

		/** A copy with {@code email} changed. */
		public ResetForm withEmail(Field email) {
			return new ResetForm(email);
		}
	}

	public static OxbowModel sample() {
		return new OxbowModel(
				// brand
				"Oxbow Coffee",
				// legalName
				"Oxbow Coffee Roasters",
				// address
				"118 Mill St, Portland, OR",
				// cartCount
				"3",
				// emptyCartCount
				"0",
				// featuredHeadline
				"Kiambu AA from Kenya. Blackcurrant and grapefruit.",
				// featuredCoffee
				List.of(
						new Product("House Blend", "product.html", "images/house-blend.svg",
								"A bag of House Blend on white",
								"Brazil & Colombia · milk chocolate, hazelnut", true, "$14.00", "",
								false, false),
						new Product("Kiambu AA", "product.html", "images/kiambu-aa.svg",
								"A bag of Kiambu AA on a dark table",
								"Kenya · blackcurrant, grapefruit", true, "$18.50", "", false,
								false),
						new Product("Finca La Loma", "product.html", "images/finca-la-loma.svg",
								"A bag of Finca La Loma on grass", "Colombia · red apple, caramel",
								true, "$16.00", "", false, false),
						new Product("Sugarcane Decaf", "product.html", "images/sugarcane-decaf.svg",
								"A bag of Sugarcane Decaf", "Peru · cocoa, brown sugar", true,
								"$15.00", "", false, false)),
				// featuredGear
				List.of(
						new Product("Ceramic dripper 02", "product.html",
								"images/ceramic-dripper.svg", "A white ceramic dripper", "", false,
								"$24.00", "", false, false),
						new Product("Hand grinder, steel burrs", "product.html",
								"images/hand-grinder.svg", "A steel hand grinder on grey", "",
								false, "$62.00", "", false, false),
						new Product("Glass carafe 600 ml", "product.html", "", "", "", false,
								"$28.00", "", false, false),
						new Product("Paper filters, pack of 100", "product.html",
								"images/paper-filters.svg", "A fan of paper filters", "", false,
								"$6.50", "", false, false)),
				// categoryName
				"Coffee",
				// categoryIntro
				"Fourteen coffees, all roasted on Tuesdays. Prices are for a 250 g bag. Bigger bags cost less per gram.",
				// origins
				List.of(
						new Filter("All", "category.html", true),
						new Filter("Africa", "category.html", false),
						new Filter("Central America", "category.html", false),
						new Filter("South America", "category.html", false),
						new Filter("Asia", "category.html", false)),
				// roasts
				List.of(
						new Filter("All", "category.html", true),
						new Filter("Light", "category.html", false),
						new Filter("Medium", "category.html", false),
						new Filter("Dark", "category.html", false)),
				// sorts
				List.of(
						new Filter("Newest", "category.html", true),
						new Filter("Price, low to high", "category.html", false),
						new Filter("Price, high to low", "category.html", false)),
				// coffee
				List.of(
						new Product("Kiambu AA", "product.html", "images/kiambu-aa.svg",
								"A bag of Kiambu AA on a dark table",
								"Kenya · blackcurrant, grapefruit", true, "$18.50", "", false,
								false),
						new Product("Guji Hambela", "product.html", "images/guji-hambela.svg",
								"A bag of Guji Hambela", "Ethiopia · peach, jasmine", true,
								"$19.00", "", false, false),
						new Product("Huye Mountain", "product.html", "images/huye-mountain.svg",
								"A bag of Huye Mountain", "Rwanda · red grape, black tea", true,
								"$17.50", "", false, false),
						new Product("Finca El Injerto Pacamara, Huehuetenango microlot",
								"product.html", "images/el-injerto.svg",
								"A bag of Finca El Injerto Pacamara",
								"Guatemala · plum, cacao nib, orange peel", true, "$24.00", "",
								false, false),
						new Product("House Blend", "product.html", "images/house-blend.svg",
								"A bag of House Blend on white",
								"Brazil & Colombia · milk chocolate, hazelnut", true, "$14.00", "",
								false, false),
						new Product("Finca La Loma", "product.html", "images/finca-la-loma.svg",
								"A bag of Finca La Loma on grass", "Colombia · red apple, caramel",
								true, "$16.00", "", false, false),
						new Product("Mill Street Espresso", "product.html",
								"images/mill-street-espresso.svg",
								"A black bag of Mill Street Espresso",
								"Brazil & Ethiopia · dark chocolate, cherry", true, "$15.50", "",
								false, false),
						new Product("Cerrado Natural", "product.html", "images/cerrado-natural.svg",
								"A bag of Cerrado Natural", "Brazil · peanut, brown sugar", true,
								"$12.00", "$15.00", true, false),
						new Product("Tarrazú Honey", "product.html", "images/tarrazu-honey.svg",
								"A bag of Tarrazú Honey", "Costa Rica · honey, apricot", true,
								"$17.00", "", false, true),
						new Product("Sugarcane Decaf", "product.html", "images/sugarcane-decaf.svg",
								"A bag of Sugarcane Decaf", "Peru · cocoa, brown sugar", true,
								"$15.00", "", false, false),
						new Product("Kerinci", "product.html", "", "",
								"Sumatra · cedar, dark chocolate", true, "$16.50", "", false, false),
						new Product("Winter Blend", "product.html", "images/winter-blend.svg",
								"A red bag of Winter Blend", "Seasonal · baked apple, clove", true,
								"$15.00", "", false, false)),
				// featured
				new Product("Kiambu AA", "product.html", "images/kiambu-aa.svg",
						"A bag of Kiambu AA on a dark table", "Kenya · blackcurrant, grapefruit",
						true, "$18.50", "", false, false),
				// pageRange
				"Showing 1 to 12 of 14",
				// pages
				List.of(
						new Filter("1", "category.html", true),
						new Filter("2", "category.html", false)),
				// nextPage
				"category.html",
				// query
				"fruity",
				// resultCount
				"5",
				// results
				List.of(
						new Product("Kiambu AA", "product.html", "images/kiambu-aa.svg",
								"A bag of Kiambu AA on a dark table",
								"Kenya · blackcurrant, grapefruit", true, "$18.50", "", false,
								false),
						new Product("Guji Hambela", "product.html", "images/guji-hambela.svg",
								"A bag of Guji Hambela", "Ethiopia · peach, jasmine", true,
								"$19.00", "", false, false),
						new Product("Huye Mountain", "product.html", "images/huye-mountain.svg",
								"A bag of Huye Mountain", "Rwanda · red grape, black tea", true,
								"$17.50", "", false, false),
						new Product("Finca El Injerto Pacamara, Huehuetenango microlot",
								"product.html", "images/el-injerto.svg",
								"A bag of Finca El Injerto Pacamara",
								"Guatemala · plum, cacao nib, orange peel", true, "$24.00", "",
								false, false),
						new Product("Tarrazú Honey", "product.html", "images/tarrazu-honey.svg",
								"A bag of Tarrazú Honey", "Costa Rica · honey, apricot", true,
								"$17.00", "", false, true)),
				// emptyQuery
				"cold brew concentrate",
				// emptyAdvice
				"We don’t sell ready-made cold brew. To make it at home, steep a coarse grind of House Blend in cold water for 16 hours.",
				// popular
				List.of(
						new Product("Kiambu AA", "product.html", "images/kiambu-aa.svg",
								"A bag of Kiambu AA on a dark table",
								"Kenya · blackcurrant, grapefruit", true, "$18.50", "", false,
								false),
						new Product("House Blend", "product.html", "images/house-blend.svg",
								"A bag of House Blend on white",
								"Brazil & Colombia · milk chocolate, hazelnut", true, "$14.00", "",
								false, false),
						new Product("Ceramic dripper 02", "product.html",
								"images/ceramic-dripper.svg", "A white ceramic dripper", "", false,
								"$24.00", "", false, false),
						new Product("Hand grinder, steel burrs", "product.html",
								"images/hand-grinder.svg", "A steel hand grinder on grey", "",
								false, "$62.00", "", false, false)),
				// product
				new ProductDetail(
						"Kiambu AA",
						"Coffee",
						"category.html",
						"Kenya · Washed · Light roast",
						"$18.50",
						"for 250 g",
						List.of(
								new Photo("photo-1", "images/kiambu-aa.svg",
										"A bag of Kiambu AA on a dark table"),
								new Photo("photo-2", "images/kiambu-aa-beans.svg",
										"Roasted Kiambu AA beans, close up"),
								new Photo("photo-3", "images/kiambu-aa-cup.svg",
										"A cup of Kiambu AA on a tan table")),
						List.of(
								new Choice("250", "250 g", "$18.50", "", true, false),
								new Choice("500", "500 g", "$34.00", "", false, false),
								new Choice("1000", "1 kg", "$64.00", "", false, false)),
						List.of(
								new Choice("whole", "Whole bean", "", "", true, false),
								new Choice("espresso", "Espresso", "", "", false, false),
								new Choice("filter", "Filter", "", "", false, false),
								new Choice("press", "French press", "", "", false, false)),
						"",
						"",
						"",
						"",
						"In stock. Order by Monday 28 September at 6 pm and we roast it on Tuesday and ship it on Wednesday 30 September.",
						"Blackcurrant, grapefruit and brown sugar. SL28 and SL34 grown at 1,700 m by farmers of the Kiambu cooperative, washed and dried on raised beds.",
						"Good for filter and AeroPress. For espresso, try the House Blend.",
						List.of(
								new Fact("Origin", "Kiambu County, Kenya"),
								new Fact("Grown by", "Members of the Kiambu cooperative"),
								new Fact("Variety", "SL28, SL34"),
								new Fact("Altitude", "1,700 m"),
								new Fact("Process", "Washed, dried on raised beds"),
								new Fact("Roast", "Light"))),
				// soldOutProduct
				new ProductDetail(
						"Kiambu AA",
						"Coffee",
						"category.html",
						"Kenya · Washed · Light roast",
						"$18.50",
						"for 250 g",
						List.of(
								new Photo("photo-1", "images/kiambu-aa.svg",
										"A bag of Kiambu AA on a dark table"),
								new Photo("photo-2", "images/kiambu-aa-beans.svg",
										"Roasted Kiambu AA beans, close up"),
								new Photo("photo-3", "images/kiambu-aa-cup.svg",
										"A cup of Kiambu AA on a tan table")),
						List.of(
								new Choice("250", "250 g", "$18.50", "", false, false),
								new Choice("500", "500 g", "$34.00", "", false, false),
								new Choice("1000", "1 kg", "$64.00", "Sold out this week", true,
										true)),
						List.of(
								new Choice("whole", "Whole bean", "", "", true, false),
								new Choice("espresso", "Espresso", "", "", false, false),
								new Choice("filter", "Filter", "", "", false, false),
								new Choice("press", "French press", "", "", false, false)),
						"Choose 250 g or 500 g to add this to your cart.",
						"The 1 kg bag is sold out this week",
						"This week’s roast of Kiambu AA is fully booked in 1 kg bags. The 250 g and 500 g bags are in stock, and ship on Wednesday 30 September. The 1 kg bag is back on Wednesday 7 October, after the next roast.",
						"Email me when the 1 kg bag is back",
						"",
						"Blackcurrant, grapefruit and brown sugar. SL28 and SL34 grown at 1,700 m by farmers of the Kiambu cooperative, washed and dried on raised beds.",
						"Good for filter and AeroPress. For espresso, try the House Blend.",
						List.of(
								new Fact("Origin", "Kiambu County, Kenya"),
								new Fact("Grown by", "Members of the Kiambu cooperative"),
								new Fact("Variety", "SL28, SL34"),
								new Fact("Altitude", "1,700 m"),
								new Fact("Process", "Washed, dried on raised beds"),
								new Fact("Roast", "Light"))),
				// added
				new Addition("2", "Kiambu AA", "250 g, whole bean", "$37.00", "3", "$91.50"),
				// cart
				new Cart(
						List.of(
								new CartLine("kiambu-250-whole", "Kiambu AA", "product.html",
										"images/kiambu-aa.svg",
										"A bag of Kiambu AA on a dark table", "250 g, whole bean",
										"", "$18.50", "", "1", "2", "3", "$37.00", false, false),
								new CartLine("house-1000-filter", "House Blend", "product.html",
										"images/house-blend.svg", "A bag of House Blend on white",
										"1 kg, filter grind", "", "$48.00", "", "0", "1", "2",
										"$48.00", false, false),
								new CartLine("filters-02", "Paper filters, pack of 100",
										"product.html", "images/paper-filters.svg",
										"A fan of paper filters", "Size 02", "", "$6.50", "", "0",
										"1", "2", "$6.50", false, false)),
						"3",
						new Totals("$91.50", "Shipping, standard 3–5 days", "$6.00",
								"Sales tax (8% of items)", "$7.32", "$104.82", "USD"),
						"$8.50",
						"",
						""),
				// codeEntry
				new Field("", ""),
				// rejectedCode
				new Field("WELCOME10",
						"WELCOME10 takes 10% off orders of $100.00 or more, before shipping and tax. Your items come to $91.50. Add $8.50 more, then apply it again. Your total hasn’t changed."),
				// thisMonth
				List.of(
						new Product("Kiambu AA", "product.html", "images/kiambu-aa.svg",
								"A bag of Kiambu AA on a dark table",
								"Kenya · blackcurrant, grapefruit", true, "$18.50", "", false,
								false),
						new Product("Guji Hambela", "product.html", "images/guji-hambela.svg",
								"A bag of Guji Hambela", "Ethiopia · peach, jasmine", true,
								"$19.00", "", false, false),
						new Product("House Blend", "product.html", "images/house-blend.svg",
								"A bag of House Blend on white",
								"Brazil & Colombia · milk chocolate, hazelnut", true, "$14.00", "",
								false, false),
						new Product("Sugarcane Decaf", "product.html", "images/sugarcane-decaf.svg",
								"A bag of Sugarcane Decaf", "Peru · cocoa, brown sugar", true,
								"$15.00", "", false, false)),
				// changedCart
				new Cart(
						List.of(
								new CartLine("kiambu-250-whole", "Kiambu AA", "product.html",
										"images/kiambu-aa.svg",
										"A bag of Kiambu AA on a dark table", "250 g, whole bean",
										"$18.50", "$19.50",
										"The price went up by $1.00 when our new lot arrived on 24 September.",
										"1", "2", "3", "$39.00", true, false),
								new CartLine("house-1000-filter", "House Blend", "product.html",
										"images/house-blend.svg", "A bag of House Blend on white",
										"1 kg, filter grind", "", "$48.00", "", "0", "1", "2",
										"$48.00", false, false),
								new CartLine("tarrazu-500-whole", "Tarrazú Honey", "product.html",
										"images/tarrazu-honey.svg", "A bag of Tarrazú Honey",
										"500 g, whole bean", "", "$30.00",
										"Sold out. It’s back on Wednesday 14 October, but it isn’t in your total now.",
										"", "", "", "", false, true),
								new CartLine("filters-02", "Paper filters, pack of 100",
										"product.html", "images/paper-filters.svg",
										"A fan of paper filters", "Size 02", "", "$6.50", "", "0",
										"1", "2", "$6.50", false, false)),
						"",
						new Totals("$93.50", "Shipping, standard 3–5 days", "$6.00",
								"Sales tax (8% of items)", "$7.48", "$106.98", "USD"),
						"$6.50",
						"Remove the sold-out coffee to check out.",
						"Remove Tarrazú Honey first. Nothing else needs to change."),
				// changes
				List.of(
						new Change("Tarrazú Honey", "sold out, so it’s no longer in your total."),
						new Change("Kiambu AA", "went up from $18.50 to $19.50 a bag.")),
				// addressForm
				new AddressForm(
						List.of(),
						new Field("priya.raman-castellanos@riverbend-architecture.com", ""),
						new Field("Priya Raman-Castellanos", ""),
						new Field("2718 North Kedzie Boulevard", ""),
						new Field("Riverbend Architecture, 3rd floor", ""),
						new Field("Chicago", ""),
						new Options(
								List.of(
										new Option("AL", "Alabama", false),
										new Option("AK", "Alaska", false),
										new Option("AZ", "Arizona", false),
										new Option("IL", "Illinois", true),
										new Option("NY", "New York", false),
										new Option("OR", "Oregon", false),
										new Option("WA", "Washington", false)),
								""),
						new Field("60647", ""),
						new Field("(312) 555-0148", "")),
				// rejectedAddress
				new AddressForm(
						List.of(
								new Problem("email", "The email address is missing its ending"),
								new Problem("street", "We can’t deliver to a PO box"),
								new Problem("zip", "The ZIP code has 4 digits, not 5")),
						new Field("priya.raman-castellanos@riverbend-architecture",
								"This email address is missing its ending, like .com."),
						new Field("Priya Raman-Castellanos", ""),
						new Field("PO Box 1187",
								"We can’t deliver to a PO box, because our carrier can’t leave a parcel there. Use a street address, or choose pickup at the roastery on the next step."),
						new Field("Riverbend Architecture, 3rd floor", ""),
						new Field("Chicago", ""),
						new Options(
								List.of(
										new Option("AL", "Alabama", false),
										new Option("AK", "Alaska", false),
										new Option("AZ", "Arizona", false),
										new Option("IL", "Illinois", true),
										new Option("NY", "New York", false),
										new Option("OR", "Oregon", false),
										new Option("WA", "Washington", false)),
								""),
						new Field("6064", "A ZIP code has 5 digits. This one has 4."),
						new Field("(312) 555-0148", "")),
				// contactEmail
				"priya.raman-castellanos@riverbend-architecture.com",
				// shipTo
				new Address("Priya Raman-Castellanos", "2718 North Kedzie Boulevard",
						"Riverbend Architecture, 3rd floor", "Chicago, IL 60647"),
				// deliveryOptions
				List.of(
						new DeliveryOption("standard", "Standard, 3–5 business days",
								"Arrives Monday 5 October to Wednesday 7 October.", "$6.00", true),
						new DeliveryOption("express", "Express, 1–2 business days",
								"Arrives Thursday 1 October to Friday 2 October.", "$14.00", false),
						new DeliveryOption("pickup", "Pick up at the roastery",
								"118 Mill St, Portland. Ready from Wednesday 30 September at 10 am.",
								"Free", false)),
				// delivery
				"Standard, $6.00. Ships Wednesday 30 September, arrives Monday 5 to Wednesday 7 October.",
				// paymentProblem
				new Notice("Your card was declined on the payment page, so nothing was charged.",
						"Your cart, your address and your delivery choice are all saved. Pay by Monday 28 September at 6 pm and your coffee still makes Tuesday’s roast.",
						"Try again, or use a different card on the next page. If the card should work, your bank can tell you why it was declined."),
				// customerFirstName
				"Priya",
				// customerEmail
				"priya.raman-castellanos@riverbend-architecture.com",
				// orders
				List.of(
						new Order("OX-1184", "order.html", "24 September 2026", "3 items",
								"Processing", "status-processing", "", "", List.of(), List.of(),
								new Totals("", "", "", "", "", "$104.82", ""), "", "",
								new Address("", "", "", ""), "", ""),
						new Order("OX-1161", "order.html", "21 September 2026", "2 items",
								"Shipped", "status-shipped", "", "", List.of(), List.of(),
								new Totals("", "", "", "", "", "$69.72", ""), "", "",
								new Address("", "", "", ""), "", ""),
						new Order("OX-1107", "order.html", "3 September 2026", "1 item",
								"Delivered", "status-delivered", "", "", List.of(), List.of(),
								new Totals("", "", "", "", "", "$57.84", ""), "", "",
								new Address("", "", "", ""), "", ""),
						new Order("OX-1049", "order.html", "20 August 2026", "1 item", "Refunded",
								"status-refunded", "Refunded in full on 28 August", "", List.of(),
								List.of(), new Totals("", "", "", "", "", "$72.96", ""), "", "",
								new Address("", "", "", ""), "", ""),
						new Order("OX-0998", "order.html", "6 August 2026", "1 item", "Cancelled",
								"status-cancelled", "Cancelled before roasting. Not charged.", "",
								List.of(), List.of(), new Totals("", "", "", "", "", "$40.56", ""),
								"", "", new Address("", "", "", ""), "", ""),
						new Order("OX-0951", "order.html", "23 July 2026", "2 items", "Delivered",
								"status-delivered", "", "", List.of(), List.of(),
								new Totals("", "", "", "", "", "$43.26", ""), "", "",
								new Address("", "", "", ""), "", "")),
				// placed
				new Order(
						"OX-1184",
						"order.html",
						"24 September 2026",
						"3 items",
						"Processing",
						"status-processing",
						"",
						"",
						List.of(
								new Event("Tuesday 29 September", "We roast your coffee.", "", "",
										false, false),
								new Event("Wednesday 30 September",
										"We ship it and email you the tracking number.", "", "",
										false, false),
								new Event("Monday 5 to Wednesday 7 October",
										"It arrives by standard shipping.", "", "", false, false)),
						List.of(
								new CartLine("", "Kiambu AA", "", "images/kiambu-aa.svg",
										"A bag of Kiambu AA on a dark table", "250 g, whole bean",
										"", "$18.50", "", "", "2", "", "$37.00", false, false),
								new CartLine("", "House Blend", "", "images/house-blend.svg",
										"A bag of House Blend on white", "1 kg, filter grind", "",
										"$48.00", "", "", "1", "", "$48.00", false, false),
								new CartLine("", "Paper filters, pack of 100", "",
										"images/paper-filters.svg", "A fan of paper filters",
										"Size 02", "", "$6.50", "", "", "1", "", "$6.50", false,
										false)),
						new Totals("$91.50", "Shipping, standard 3–5 days", "$6.00",
								"Sales tax (8% of items)", "$7.32", "$104.82", "USD"),
						"4417",
						"",
						new Address("Priya Raman-Castellanos", "2718 North Kedzie Boulevard",
								"Riverbend Architecture, 3rd floor", "Chicago, IL 60647"),
						"Standard, 3–5 business days",
						""),
				// shipped
				new Order(
						"OX-1161",
						"order.html",
						"21 September 2026",
						"2 items",
						"Shipped",
						"status-shipped",
						"",
						"On its way. It should arrive between Monday 28 and Wednesday 30 September.",
						List.of(
								new Event("Monday 21 September", "Order placed.", "", "", true,
										false),
								new Event("Tuesday 22 September", "Roasted.", "", "", true, false),
								new Event("Wednesday 23 September", "Shipped with USPS.",
										"9400 1118 9922 3045 6781 23", "order.html", true, true),
								new Event("Monday 28 to Wednesday 30 September", "Arrives.", "", "",
										false, false)),
						List.of(
								new CartLine("", "Guji Hambela", "", "images/guji-hambela.svg",
										"A bag of Guji Hambela", "500 g, whole bean", "", "$35.00",
										"", "", "1", "", "$35.00", false, false),
								new CartLine("", "Ceramic dripper 02", "",
										"images/ceramic-dripper.svg", "A white ceramic dripper",
										"White", "", "$24.00", "", "", "1", "", "$24.00", false,
										false)),
						new Totals("$59.00", "Shipping, standard 3–5 days", "$6.00",
								"Sales tax (8% of items)", "$4.72", "$69.72", "USD"),
						"4417",
						"21 September 2026",
						new Address("Priya Raman-Castellanos", "2718 North Kedzie Boulevard",
								"Riverbend Architecture, 3rd floor", "Chicago, IL 60647"),
						"",
						"30 October 2026"),
				// gone
				"Karogoto Peaberry",
				// nearest
				List.of(
						new Product("Kiambu AA", "product.html", "images/kiambu-aa.svg",
								"A bag of Kiambu AA on a dark table",
								"Kenya · blackcurrant, grapefruit", true, "$18.50", "", false,
								false),
						new Product("Guji Hambela", "product.html", "images/guji-hambela.svg",
								"A bag of Guji Hambela", "Ethiopia · peach, jasmine", true,
								"$19.00", "", false, false),
						new Product("Huye Mountain", "product.html", "images/huye-mountain.svg",
								"A bag of Huye Mountain", "Rwanda · red grape, black tea", true,
								"$17.50", "", false, false)),
				// signIn
				new SignInForm("", "", new Field("", ""), ""),
				// registration
				new RegisterForm(List.of(), new Field("", ""), new Field("", ""), "", false),
				// resetRequest
				new ResetForm(new Field("", "")));
	}

	/** The same values as a Map, which is what FreeMarker and Thymeleaf read. */
	public Map<String, Object> asMap() {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("brand", brand);
		m.put("legalName", legalName);
		m.put("address", address);
		m.put("cartCount", cartCount);
		m.put("emptyCartCount", emptyCartCount);
		m.put("featuredHeadline", featuredHeadline);
		m.put("featuredCoffee", featuredCoffee.stream().map(OxbowModel::productMap).toList());
		m.put("featuredGear", featuredGear.stream().map(OxbowModel::productMap).toList());
		m.put("categoryName", categoryName);
		m.put("categoryIntro", categoryIntro);
		m.put("origins", origins.stream().map(OxbowModel::filterMap).toList());
		m.put("roasts", roasts.stream().map(OxbowModel::filterMap).toList());
		m.put("sorts", sorts.stream().map(OxbowModel::filterMap).toList());
		m.put("coffee", coffee.stream().map(OxbowModel::productMap).toList());
		m.put("featured", productMap(featured));
		m.put("pageRange", pageRange);
		m.put("pages", pages.stream().map(OxbowModel::filterMap).toList());
		m.put("nextPage", nextPage);
		m.put("query", query);
		m.put("resultCount", resultCount);
		m.put("results", results.stream().map(OxbowModel::productMap).toList());
		m.put("emptyQuery", emptyQuery);
		m.put("emptyAdvice", emptyAdvice);
		m.put("popular", popular.stream().map(OxbowModel::productMap).toList());
		m.put("product", productDetailMap(product));
		m.put("soldOutProduct", productDetailMap(soldOutProduct));
		m.put("added", additionMap(added));
		m.put("cart", cartMap(cart));
		m.put("codeEntry", fieldMap(codeEntry));
		m.put("rejectedCode", fieldMap(rejectedCode));
		m.put("thisMonth", thisMonth.stream().map(OxbowModel::productMap).toList());
		m.put("changedCart", cartMap(changedCart));
		m.put("changes", changes.stream().map(OxbowModel::changeMap).toList());
		m.put("addressForm", addressFormMap(addressForm));
		m.put("rejectedAddress", addressFormMap(rejectedAddress));
		m.put("contactEmail", contactEmail);
		m.put("shipTo", addressMap(shipTo));
		m.put("deliveryOptions", deliveryOptions.stream().map(OxbowModel::deliveryOptionMap).toList());
		m.put("delivery", delivery);
		m.put("paymentProblem", noticeMap(paymentProblem));
		m.put("customerFirstName", customerFirstName);
		m.put("customerEmail", customerEmail);
		m.put("orders", orders.stream().map(OxbowModel::orderMap).toList());
		m.put("placed", orderMap(placed));
		m.put("shipped", orderMap(shipped));
		m.put("gone", gone);
		m.put("nearest", nearest.stream().map(OxbowModel::productMap).toList());
		m.put("signIn", signInFormMap(signIn));
		m.put("registration", registerFormMap(registration));
		m.put("resetRequest", resetFormMap(resetRequest));
		return m;
	}

	/**
	 * A copy of {@code base} to change one field at a time. Start from {@code sample()}, or
	 * from a model you built for another page, set the fields the page you are serving reads,
	 * and call {@code build()}. {@code frameworks/PAGES.md} says which fields each page reads.
	 * Every field you do not set keeps its value, so nothing is ever null.
	 */
	public static Builder from(OxbowModel base) {
		return new Builder(base);
	}

	/** Changes a OxbowModel one field at a time. {@link #from} makes one. */
	public static final class Builder {

		private String brand;
		private String legalName;
		private String address;
		private String cartCount;
		private String emptyCartCount;
		private String featuredHeadline;
		private List<Product> featuredCoffee;
		private List<Product> featuredGear;
		private String categoryName;
		private String categoryIntro;
		private List<Filter> origins;
		private List<Filter> roasts;
		private List<Filter> sorts;
		private List<Product> coffee;
		private Product featured;
		private String pageRange;
		private List<Filter> pages;
		private String nextPage;
		private String query;
		private String resultCount;
		private List<Product> results;
		private String emptyQuery;
		private String emptyAdvice;
		private List<Product> popular;
		private ProductDetail product;
		private ProductDetail soldOutProduct;
		private Addition added;
		private Cart cart;
		private Field codeEntry;
		private Field rejectedCode;
		private List<Product> thisMonth;
		private Cart changedCart;
		private List<Change> changes;
		private AddressForm addressForm;
		private AddressForm rejectedAddress;
		private String contactEmail;
		private Address shipTo;
		private List<DeliveryOption> deliveryOptions;
		private String delivery;
		private Notice paymentProblem;
		private String customerFirstName;
		private String customerEmail;
		private List<Order> orders;
		private Order placed;
		private Order shipped;
		private String gone;
		private List<Product> nearest;
		private SignInForm signIn;
		private RegisterForm registration;
		private ResetForm resetRequest;

		private Builder(OxbowModel base) {
			this.brand = base.brand();
			this.legalName = base.legalName();
			this.address = base.address();
			this.cartCount = base.cartCount();
			this.emptyCartCount = base.emptyCartCount();
			this.featuredHeadline = base.featuredHeadline();
			this.featuredCoffee = base.featuredCoffee();
			this.featuredGear = base.featuredGear();
			this.categoryName = base.categoryName();
			this.categoryIntro = base.categoryIntro();
			this.origins = base.origins();
			this.roasts = base.roasts();
			this.sorts = base.sorts();
			this.coffee = base.coffee();
			this.featured = base.featured();
			this.pageRange = base.pageRange();
			this.pages = base.pages();
			this.nextPage = base.nextPage();
			this.query = base.query();
			this.resultCount = base.resultCount();
			this.results = base.results();
			this.emptyQuery = base.emptyQuery();
			this.emptyAdvice = base.emptyAdvice();
			this.popular = base.popular();
			this.product = base.product();
			this.soldOutProduct = base.soldOutProduct();
			this.added = base.added();
			this.cart = base.cart();
			this.codeEntry = base.codeEntry();
			this.rejectedCode = base.rejectedCode();
			this.thisMonth = base.thisMonth();
			this.changedCart = base.changedCart();
			this.changes = base.changes();
			this.addressForm = base.addressForm();
			this.rejectedAddress = base.rejectedAddress();
			this.contactEmail = base.contactEmail();
			this.shipTo = base.shipTo();
			this.deliveryOptions = base.deliveryOptions();
			this.delivery = base.delivery();
			this.paymentProblem = base.paymentProblem();
			this.customerFirstName = base.customerFirstName();
			this.customerEmail = base.customerEmail();
			this.orders = base.orders();
			this.placed = base.placed();
			this.shipped = base.shipped();
			this.gone = base.gone();
			this.nearest = base.nearest();
			this.signIn = base.signIn();
			this.registration = base.registration();
			this.resetRequest = base.resetRequest();
		}

		/** every page, the shop's name in the header and the title */
		public Builder brand(String brand) {
			this.brand = brand;
			return this;
		}

		/** every page, the footer */
		public Builder legalName(String legalName) {
			this.legalName = legalName;
			return this;
		}

		/** every page, the footer */
		public Builder address(String address) {
			this.address = address;
			return this;
		}

		/** the header, on every page with something in the cart */
		public Builder cartCount(String cartCount) {
			this.cartCount = cartCount;
			return this;
		}

		/** the header on cart-empty and after the order; deliberately "0" */
		public Builder emptyCartCount(String emptyCartCount) {
			this.emptyCartCount = emptyCartCount;
			return this;
		}

		/** index, the hero */
		public Builder featuredHeadline(String featuredHeadline) {
			this.featuredHeadline = featuredHeadline;
			return this;
		}

		/** index */
		public Builder featuredCoffee(List<Product> featuredCoffee) {
			this.featuredCoffee = featuredCoffee;
			return this;
		}

		/** index */
		public Builder featuredGear(List<Product> featuredGear) {
			this.featuredGear = featuredGear;
			return this;
		}

		/** category */
		public Builder categoryName(String categoryName) {
			this.categoryName = categoryName;
			return this;
		}

		/** category */
		public Builder categoryIntro(String categoryIntro) {
			this.categoryIntro = categoryIntro;
			return this;
		}

		/** category */
		public Builder origins(List<Filter> origins) {
			this.origins = origins;
			return this;
		}

		/** category */
		public Builder roasts(List<Filter> roasts) {
			this.roasts = roasts;
			return this;
		}

		/** category */
		public Builder sorts(List<Filter> sorts) {
			this.sorts = sorts;
			return this;
		}

		/** category, its first page */
		public Builder coffee(List<Product> coffee) {
			this.coffee = coffee;
			return this;
		}

		/** index, the product in the hero */
		public Builder featured(Product featured) {
			this.featured = featured;
			return this;
		}

		/** category */
		public Builder pageRange(String pageRange) {
			this.pageRange = pageRange;
			return this;
		}

		/** category, the numbered page links */
		public Builder pages(List<Filter> pages) {
			this.pages = pages;
			return this;
		}

		/** category, the link to the next page */
		public Builder nextPage(String nextPage) {
			this.nextPage = nextPage;
			return this;
		}

		/** search */
		public Builder query(String query) {
			this.query = query;
			return this;
		}

		/** search */
		public Builder resultCount(String resultCount) {
			this.resultCount = resultCount;
			return this;
		}

		/** search */
		public Builder results(List<Product> results) {
			this.results = results;
			return this;
		}

		/** search-empty */
		public Builder emptyQuery(String emptyQuery) {
			this.emptyQuery = emptyQuery;
			return this;
		}

		/** search-empty, a line on what to try instead */
		public Builder emptyAdvice(String emptyAdvice) {
			this.emptyAdvice = emptyAdvice;
			return this;
		}

		/** search-empty */
		public Builder popular(List<Product> popular) {
			this.popular = popular;
			return this;
		}

		/** product and product-added */
		public Builder product(ProductDetail product) {
			this.product = product;
			return this;
		}

		/** product-sold-out, the same product with its 1 kg bag sold out */
		public Builder soldOutProduct(ProductDetail soldOutProduct) {
			this.soldOutProduct = soldOutProduct;
			return this;
		}

		/** product-added */
		public Builder added(Addition added) {
			this.added = added;
			return this;
		}

		/** cart, cart-code-rejected and every checkout page */
		public Builder cart(Cart cart) {
			this.cart = cart;
			return this;
		}

		/** cart and cart-changed, the discount code box */
		public Builder codeEntry(Field codeEntry) {
			this.codeEntry = codeEntry;
			return this;
		}

		/** cart-code-rejected */
		public Builder rejectedCode(Field rejectedCode) {
			this.rejectedCode = rejectedCode;
			return this;
		}

		/** cart-empty */
		public Builder thisMonth(List<Product> thisMonth) {
			this.thisMonth = thisMonth;
			return this;
		}

		/** cart-changed */
		public Builder changedCart(Cart changedCart) {
			this.changedCart = changedCart;
			return this;
		}

		/** cart-changed, what changed and how */
		public Builder changes(List<Change> changes) {
			this.changes = changes;
			return this;
		}

		/** checkout */
		public Builder addressForm(AddressForm addressForm) {
			this.addressForm = addressForm;
			return this;
		}

		/** checkout-rejected */
		public Builder rejectedAddress(AddressForm rejectedAddress) {
			this.rejectedAddress = rejectedAddress;
			return this;
		}

		/** checkout-delivery, checkout-review and checkout-not-paid */
		public Builder contactEmail(String contactEmail) {
			this.contactEmail = contactEmail;
			return this;
		}

		/** checkout-delivery, checkout-review and checkout-not-paid */
		public Builder shipTo(Address shipTo) {
			this.shipTo = shipTo;
			return this;
		}

		/** checkout-delivery */
		public Builder deliveryOptions(List<DeliveryOption> deliveryOptions) {
			this.deliveryOptions = deliveryOptions;
			return this;
		}

		/** checkout-review, the chosen delivery in a sentence */
		public Builder delivery(String delivery) {
			this.delivery = delivery;
			return this;
		}

		/** checkout-not-paid */
		public Builder paymentProblem(Notice paymentProblem) {
			this.paymentProblem = paymentProblem;
			return this;
		}

		/** order-confirmed */
		public Builder customerFirstName(String customerFirstName) {
			this.customerFirstName = customerFirstName;
			return this;
		}

		/** order-confirmed and orders */
		public Builder customerEmail(String customerEmail) {
			this.customerEmail = customerEmail;
			return this;
		}

		/** orders, newest first */
		public Builder orders(List<Order> orders) {
			this.orders = orders;
			return this;
		}

		/** order-confirmed, the order just placed */
		public Builder placed(Order placed) {
			this.placed = placed;
			return this;
		}

		/** order, one order on its way */
		public Builder shipped(Order shipped) {
			this.shipped = shipped;
			return this;
		}

		/** not-found, the product no longer sold */
		public Builder gone(String gone) {
			this.gone = gone;
			return this;
		}

		/** not-found */
		public Builder nearest(List<Product> nearest) {
			this.nearest = nearest;
			return this;
		}

		/** sign-in */
		public Builder signIn(SignInForm signIn) {
			this.signIn = signIn;
			return this;
		}

		/** register */
		public Builder registration(RegisterForm registration) {
			this.registration = registration;
			return this;
		}

		/** forgot-password */
		public Builder resetRequest(ResetForm resetRequest) {
			this.resetRequest = resetRequest;
			return this;
		}

		public OxbowModel build() {
			return new OxbowModel(
					brand,
					legalName,
					address,
					cartCount,
					emptyCartCount,
					featuredHeadline,
					featuredCoffee,
					featuredGear,
					categoryName,
					categoryIntro,
					origins,
					roasts,
					sorts,
					coffee,
					featured,
					pageRange,
					pages,
					nextPage,
					query,
					resultCount,
					results,
					emptyQuery,
					emptyAdvice,
					popular,
					product,
					soldOutProduct,
					added,
					cart,
					codeEntry,
					rejectedCode,
					thisMonth,
					changedCart,
					changes,
					addressForm,
					rejectedAddress,
					contactEmail,
					shipTo,
					deliveryOptions,
					delivery,
					paymentProblem,
					customerFirstName,
					customerEmail,
					orders,
					placed,
					shipped,
					gone,
					nearest,
					signIn,
					registration,
					resetRequest);
		}
	}

	private static Map<String, Object> productMap(Product x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("name", x.name());
		m.put("url", x.url());
		m.put("photo", x.photo());
		m.put("photoAlt", x.photoAlt());
		m.put("notes", x.notes());
		m.put("fromPrice", x.fromPrice());
		m.put("price", x.price());
		m.put("wasPrice", x.wasPrice());
		m.put("onSale", x.onSale());
		m.put("soldOut", x.soldOut());
		return m;
	}

	private static Map<String, Object> filterMap(Filter x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("label", x.label());
		m.put("url", x.url());
		m.put("current", x.current());
		return m;
	}

	private static Map<String, Object> productDetailMap(ProductDetail x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("name", x.name());
		m.put("category", x.category());
		m.put("categoryUrl", x.categoryUrl());
		m.put("meta", x.meta());
		m.put("price", x.price());
		m.put("unit", x.unit());
		m.put("photos", x.photos().stream().map(OxbowModel::photoMap).toList());
		m.put("weights", x.weights().stream().map(OxbowModel::choiceMap).toList());
		m.put("grinds", x.grinds().stream().map(OxbowModel::choiceMap).toList());
		m.put("blocked", x.blocked());
		m.put("soldOutTitle", x.soldOutTitle());
		m.put("soldOutText", x.soldOutText());
		m.put("notifyLabel", x.notifyLabel());
		m.put("dispatch", x.dispatch());
		m.put("description", x.description());
		m.put("pairing", x.pairing());
		m.put("details", x.details().stream().map(OxbowModel::factMap).toList());
		return m;
	}

	private static Map<String, Object> photoMap(Photo x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("id", x.id());
		m.put("src", x.src());
		m.put("alt", x.alt());
		return m;
	}

	private static Map<String, Object> choiceMap(Choice x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("value", x.value());
		m.put("label", x.label());
		m.put("price", x.price());
		m.put("status", x.status());
		m.put("chosen", x.chosen());
		m.put("soldOut", x.soldOut());
		return m;
	}

	private static Map<String, Object> factMap(Fact x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("label", x.label());
		m.put("value", x.value());
		return m;
	}

	private static Map<String, Object> additionMap(Addition x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("quantity", x.quantity());
		m.put("name", x.name());
		m.put("options", x.options());
		m.put("total", x.total());
		m.put("cartItems", x.cartItems());
		m.put("cartSubtotal", x.cartSubtotal());
		return m;
	}

	private static Map<String, Object> cartMap(Cart x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("lines", x.lines().stream().map(OxbowModel::cartLineMap).toList());
		m.put("count", x.count());
		m.put("totals", totalsMap(x.totals()));
		m.put("freeShippingGap", x.freeShippingGap());
		m.put("nextStep", x.nextStep());
		m.put("blocked", x.blocked());
		return m;
	}

	private static Map<String, Object> cartLineMap(CartLine x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("id", x.id());
		m.put("name", x.name());
		m.put("url", x.url());
		m.put("photo", x.photo());
		m.put("photoAlt", x.photoAlt());
		m.put("options", x.options());
		m.put("wasPrice", x.wasPrice());
		m.put("unitPrice", x.unitPrice());
		m.put("note", x.note());
		m.put("fewer", x.fewer());
		m.put("quantity", x.quantity());
		m.put("more", x.more());
		m.put("total", x.total());
		m.put("priceUp", x.priceUp());
		m.put("soldOut", x.soldOut());
		return m;
	}

	private static Map<String, Object> totalsMap(Totals x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("subtotal", x.subtotal());
		m.put("shippingLabel", x.shippingLabel());
		m.put("shipping", x.shipping());
		m.put("taxLabel", x.taxLabel());
		m.put("tax", x.tax());
		m.put("total", x.total());
		m.put("currency", x.currency());
		return m;
	}

	private static Map<String, Object> fieldMap(Field x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("value", x.value());
		m.put("error", x.error());
		return m;
	}

	private static Map<String, Object> changeMap(Change x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("name", x.name());
		m.put("text", x.text());
		return m;
	}

	private static Map<String, Object> addressFormMap(AddressForm x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("problems", x.problems().stream().map(OxbowModel::problemMap).toList());
		m.put("email", fieldMap(x.email()));
		m.put("name", fieldMap(x.name()));
		m.put("street", fieldMap(x.street()));
		m.put("street2", fieldMap(x.street2()));
		m.put("city", fieldMap(x.city()));
		m.put("state", optionsMap(x.state()));
		m.put("zip", fieldMap(x.zip()));
		m.put("phone", fieldMap(x.phone()));
		return m;
	}

	private static Map<String, Object> optionsMap(Options x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("items", x.items().stream().map(OxbowModel::optionMap).toList());
		m.put("error", x.error());
		return m;
	}

	private static Map<String, Object> optionMap(Option x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("value", x.value());
		m.put("label", x.label());
		m.put("chosen", x.chosen());
		return m;
	}

	private static Map<String, Object> problemMap(Problem x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("target", x.target());
		m.put("label", x.label());
		return m;
	}

	private static Map<String, Object> addressMap(Address x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("name", x.name());
		m.put("street", x.street());
		m.put("street2", x.street2());
		m.put("cityLine", x.cityLine());
		return m;
	}

	private static Map<String, Object> deliveryOptionMap(DeliveryOption x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("value", x.value());
		m.put("name", x.name());
		m.put("when", x.when());
		m.put("price", x.price());
		m.put("chosen", x.chosen());
		return m;
	}

	private static Map<String, Object> noticeMap(Notice x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("happened", x.happened());
		m.put("meansNow", x.meansNow());
		m.put("whatToDo", x.whatToDo());
		return m;
	}

	private static Map<String, Object> orderMap(Order x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("number", x.number());
		m.put("url", x.url());
		m.put("placedOn", x.placedOn());
		m.put("itemCount", x.itemCount());
		m.put("status", x.status());
		m.put("statusClass", x.statusClass());
		m.put("note", x.note());
		m.put("summary", x.summary());
		m.put("events", x.events().stream().map(OxbowModel::eventMap).toList());
		m.put("lines", x.lines().stream().map(OxbowModel::cartLineMap).toList());
		m.put("totals", totalsMap(x.totals()));
		m.put("paidWith", x.paidWith());
		m.put("paidOn", x.paidOn());
		m.put("shipTo", addressMap(x.shipTo()));
		m.put("shipping", x.shipping());
		m.put("returnsBy", x.returnsBy());
		return m;
	}

	private static Map<String, Object> eventMap(Event x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("date", x.date());
		m.put("text", x.text());
		m.put("tracking", x.tracking());
		m.put("trackingUrl", x.trackingUrl());
		m.put("done", x.done());
		m.put("current", x.current());
		return m;
	}

	private static Map<String, Object> signInFormMap(SignInForm x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("notice", x.notice());
		m.put("problem", x.problem());
		m.put("email", fieldMap(x.email()));
		m.put("passwordError", x.passwordError());
		return m;
	}

	private static Map<String, Object> registerFormMap(RegisterForm x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("problems", x.problems().stream().map(OxbowModel::problemMap).toList());
		m.put("name", fieldMap(x.name()));
		m.put("email", fieldMap(x.email()));
		m.put("passwordError", x.passwordError());
		m.put("news", x.news());
		return m;
	}

	private static Map<String, Object> resetFormMap(ResetForm x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("email", fieldMap(x.email()));
		return m;
	}
}
