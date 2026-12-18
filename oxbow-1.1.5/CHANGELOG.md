# Changelog

## 1.1.5 (28 October 2026)

Nothing you wired up changes. The pages, the model's fields and what each page reads are the same.

- The labels that explain a problem say "The hiccup", "Where your order stands" and "To sort it" instead of "What happened", "What it means" and "What to do", the words many Pressworks templates shared. Only the label text changed.

## 1.1.4 (25 October 2026)

Nothing you wired up changes. The pages, the model's fields and what each page reads are the same.

- The header search is named "Site" and the menu's search "Menu" for screen readers, so on the
  search page neither has the same name as the page's own search.

## 1.1.3 (25 October 2026)

Nothing you wired up changes. The pages, the model's fields and what each page reads are the same.

- `frameworks/PAGES.md` shows what is inside every record a page builds, its fields in the order
  the constructor takes them with a value from the sample, and the names of each form's fields.
- Every record in `OxbowModel` has `with` methods: a copy with one field changed, so you never
  retype a whole record to change one value.
- Step 4 of your framework's guide says how to build a page's records from your own objects and
  format dates and amounts first, and corrects what it said about setting up JTE.
- The README says which edition opens straight in a browser, and the model's comment is written
  for you rather than for our own checks.

## 1.1.2 (24 October 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- The product photos, which scroll sideways, can be reached and scrolled with the keyboard.
- The quantity in the cart is named for a screen reader in a way that is valid HTML.

## 1.1.1 (24 October 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- Your framework's guide has a step 4, your first real page. It serves `category` from a controller of
  your own, `OxbowPages.java` in your framework's folder, instead of from the preview, and shows the
  pattern every other page follows. The guide's commands copy it in.
- `frameworks/PAGES.md` lists, page by page, the fields each page reads with their types, the
  pages it links to and where its forms send. It is written from the pages, so it matches them.
- `OxbowModel.from(...)` returns a builder: start from `sample()` or a model you have, set the
  fields one page reads, and call `build()`. The rest keep their values, so nothing is null. It
  is what makes one JTE page from your own data a few lines rather than the whole model.

## 1.1.0 (23 October 2026)

Three new pages, so a customer can sign in and reach their orders.

- `sign-in.html`: sign in with an email and a password. Beside it, a way to create an account
  or check out as a guest.
- `register.html`: create an account. Offered from sign in and at checkout.
- `forgot-password.html`: ask for a link to choose a new password.

Each form keeps the field errors the address form already has. They show when you set an error
and stay hidden when you do not.

The model gains three fields, one per new page: `signIn`, `registration` and `resetRequest`,
with the records `SignInForm`, `RegisterForm` and `ResetForm`. No existing page reads a new
field. Add the three to your model before you copy the new pages over.

Some links on existing pages changed:

- The header's Account link goes to `sign-in.html`. On `orders.html` and `order.html`, where the
  customer is signed in, it still goes to `orders.html`.
- `checkout.html` and `checkout-rejected.html` have a line under the heading that links to sign
  in and to create an account.
- Sign out on `orders.html` lands on `sign-in.html` instead of `index.html`.

`oxbow.css` gains the classes these pages use. No class was removed or renamed.

## 1.0.1 (23 October 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- Every form that posts now carries a CSRF token, when your application hands the pages one.
  The Thymeleaf pages ask for it through `th:action`. The FreeMarker and JTE pages print it from
  a `csrf` value, a map of hidden fields. The guide for your framework, under `frameworks/`, says
  how to fill it. Without a token nothing changes on the page.
- A link whose address comes from your data can no longer run a script. An address that starts
  with `javascript:` is written as `#` instead, in every engine.

## 1.0.0 (23 September 2026)

The first release. Twenty pages of a coffee shop: the shop front, a category, search and no
results, one product with its options, the option sold out and the product just added, the cart
empty, changed and with a rejected code, a three-step checkout with a rejected address and a
payment that did not go through, the order confirmation, the order history, one order on its
way, and a product that is no longer sold. In four editions: plain HTML, Thymeleaf, FreeMarker
and JTE.
