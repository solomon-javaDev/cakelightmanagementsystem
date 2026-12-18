# How Oxbow is designed

You do not need any of this to use the template. It is for when you restyle it or add pages,
and it says why each page looks the way it does.

## Rules every page keeps

- **One stylesheet, and nothing fetched.** No scripts and no fonts from the internet. Headings
  are set in a serif and everything else in the system sans. To use a webfont, put its files
  beside `oxbow.css`, add your own `@font-face` rules, and name it first in `--serif` or
  `--sans`.
- **No JavaScript.** The phone menu is a real layer over the page, built with the `popover`
  attribute, and Escape or a click outside closes it. Everything else that changes a page is
  its own file: an option sold out, a product just added, a cart that changed, a form rejected.
- **No `style` attributes.** Everything is a class, so the pages render under a Content
  Security Policy that blocks inline styles.
- **Every colour is a custom property in `:root`.** Rebrand by editing that one block. The
  buttons are `--coffee`. The mockup had them green, and changing that one value puts it back.
- **Every form and link points at the page that shows the result**, so the set is clickable as
  it is. Point them at your own endpoints when you wire it up.
- **No card form.** "Pay" sends the order to your payment provider, which takes the card and
  sends the customer back to either the confirmation or the page that says the payment did not
  go through.
- **The FreeMarker pages are `.ftlh`, not `.ftl`.** The `h` selects the HTML output format,
  which turns on escaping. Rename them and bound values stop being escaped.
- **The shop is fictional.** Oxbow Coffee is a small roaster in Portland. All names, prices,
  orders and addresses are invented, and the pictures are drawn placeholders, free to keep.

## Type and colour

- Headings and prices that lead a page: a serif (`--serif`). Everything else: the system sans.
- Paper `#f6f2ea`, ink `#221c17`, secondary text `#5d544a`, rules `#e2dacd`.
- Buttons coffee brown `#4b3121` with white text. Tan `#c9a57b` only as decoration, never text.
- States: green for added and delivered, amber for a cart that changed and an option sold out,
  red for a rejected form and a payment that failed, blue for shipped.

## Responsive decisions, and why

**Photos that don't match.** Every picture is cut to the same shape (4:5 on cards, square on
the product page) with `object-fit: cover`, so a studio shot, a phone snap and a supplier's
square image still line up in a grid. A product with no picture gets the same box with "No
photo yet" in it, so the grid never has a hole.

**The product grid.** Four columns, three below 900px, two on a phone. Two, because one card
per row turns twelve products into a long scroll of pictures with the names far apart.

**The product photos.** A strip that swipes on a phone, with thumbnails that are links to each
photo. No carousel script: the browser scrolls the strip to the photo the link names, and
`:target` marks the thumbnail. On a wide screen the photos stay in view while the details scroll.

**The cart lines.** Photo, name and total on one row, then the options and the price each, then
the quantity. On a phone the photo shrinks to 72px and nothing else moves.

**The order summary in checkout.** Beside the form on a wide screen. On a phone it moves below
the form, and a line at the top gives the item count and the total with a link down to it, so
nobody scrolls to find what they are paying.

**The order history.** A table on a wide screen. On a phone each order becomes a block: number
and total, then the date, the items and the status.

## The pages

**index.html**: the shop front. The roast of the month in the hero, three promises about
shipping and returns, four coffees and four pieces of gear. Varies: the featured product and
its headline; both shelves repeat the product card.

**category.html**: a category. Filters and sorting as links, twelve products, pagination.
Repeats: the product card, the filter links, the page links. Varies: which filter and page are
current, and on each card whether it is on sale (old price and a badge), sold out (a badge and a
faded photo) or has no photo.

**search.html** and **search-empty.html**: results for a search, and none. Varies: the query,
the count, the results; on the empty page, a line of advice and four popular products.

**product.html**: one product. Photos, options, quantity, when it ships, the description and
the details. Repeats: photos, weight and grind options, detail lines. Varies: which options are
chosen, and whether one is sold out.

**product-sold-out.html**: the same page with the 1 kg bag chosen and sold out. The buy button
is off with the reason above it, and a notice says when it is back and offers an email when it
is. **product-added.html**: the page after "Add to cart", with what was added and the cart's
new count and subtotal.

**cart.html**: the cart. Repeats: the cart line. Varies: quantities, totals, and how far the
cart is from free shipping. **cart-empty.html**: nothing in it, and four coffees to start with.
**cart-changed.html**: one item sold out and one price up since the cart was last seen. The
notice lists each change, the sold-out line is left out of the total, and checkout is off until
it is removed. **cart-code-rejected.html**: a discount code that needs a bigger order, with how
much more.

**checkout.html**, **checkout-delivery.html**, **checkout-review.html**: the three steps.
Repeats: the order summary's lines. Varies: the address, the delivery options and which one is
chosen. **checkout-rejected.html**: the address form with three errors and a summary linking
to each field. The same form shows no errors when none are set. **checkout-not-paid.html**:
back from the payment provider without paying. What happened, what it means now and what to do.

**order-confirmed.html**: the order number, where the receipt went, what happens next, the
items and the address. **orders.html**: every order with its status. Status is one of
processing, shipped, delivered, refunded and cancelled, and changes the badge; refunded and
cancelled add a line under it. **order.html**: one order on its way, with a timeline, the
tracking number and the day the return window closes.

**sign-in.html**: sign in with an email and a password, and "Forgot your password?" beside
the password's label. A box beside the form offers an account or a guest checkout. Varies: a
notice above the form, like the reset link just sent; why the email and password did not sign
in; an error on each field. All are hidden on this page and show when set. The form posts to
`orders.html`. **register.html**: create an account, offered from sign in and at checkout. Name,
email, password and a box for the monthly email. Varies: the same error summary and field
errors as the address form. **forgot-password.html**: ask for a reset link. It posts back to
sign in, which shows the notice once you set it. The page the link opens is yours to add,
because it lives in your sign-in system.

The header's Account link goes to sign in, except on the order pages, where the customer is
already signed in.

**not-found.html**: a product that is no longer sold, and the three closest to it.
