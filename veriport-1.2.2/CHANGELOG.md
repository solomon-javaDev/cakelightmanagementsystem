# Veriport changelog

Every version of Veriport, newest first. The top entry is the version you have.

A patch or a minor version never renames or removes a page or a field in the model. A minor can
have a page you already have read a field it did not read before, and its entry names each one,
so you add it to your model before you copy the page over. A major version can rename or remove
things, and its entry says how to upgrade. README.md, under Updating, says how to apply any of
them.

## 1.2.2 (26 December 2026)

Nothing you wired up changes. The pages, the model's fields and what each page reads are the same.

- Audits, the supplier page, the filtered supplier list and the delete supplier dialog no longer
  stop partway down for a first-time visitor in an application that puts a CSRF token in its
  forms.
- To update, replace `VeriportCsrfFields.java`. The Thymeleaf edition needs it too now, so keep it.
  In the Compose HTML edition, replace `ComposeHtmlView.kt` instead.

## 1.2.1 (18 December 2026)

The Compose HTML preview now includes explicit controller registration and
a first page that loads its styles and links. The README also shows how to render
the design with Kotlin alone. Existing pages and model fields are unchanged.

## 1.2.0 (18 December 2026)

Added the Mustache edition with a Java model, a page reference and a setup guide.
Existing pages and model fields keep their names. No migration is needed.

On phones, the account button now announces the initials and screen readers can find the page heading and banner.

## 1.1.8 (25 October 2026)

Nothing you wired up changes. The pages, the model's fields and what each page reads are the same.

- The sidebar is the page's banner for screen readers, so a screen reader that moves between the
  page's regions no longer skips the brand at its top.

## 1.1.7 (25 October 2026)

Nothing you wired up changes. The pages, the model's fields and what each page reads are the same.

- `frameworks/PAGES.md` shows what is inside every record a page builds, its fields in the order
  the constructor takes them with a value from the sample, and the names of each form's fields.
- Every record in `VeriportModel` has `with` methods: a copy with one field changed, so you never
  retype a whole record to change one value.
- Step 4 of your framework's guide says how to build a page's records from your own objects and
  format dates and amounts first, and corrects what it said about setting up JTE.
- The README says which edition opens straight in a browser, and the model's comment is written
  for you rather than for our own checks.

## 1.1.6 (24 October 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- The supplier's Overview, Documents and Audits strip is a row of links, marked as the current
  page with `aria-current`, rather than tabs with no panels. If your stylesheet styles
  `.tabs a[aria-selected="true"]`, change it to `.tabs a[aria-current="page"]`, as the new
  `veriport.css` does.
- Every search box has a name a screen reader can say, and the unavailable previous-page link is
  marked as a disabled link.

## 1.1.5 (24 October 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- Your framework's guide has a step 4, your first real page. It serves `suppliers` from a controller of
  your own, `VeriportPages.java` in your framework's folder, instead of from the preview, and shows the
  pattern every other page follows. The guide's commands copy it in.
- `frameworks/PAGES.md` lists, page by page, the fields each page reads with their types, the
  pages it links to and where its forms send. It is written from the pages, so it matches them.
- `VeriportModel.from(...)` returns a builder: start from `sample()` or a model you have, set the
  fields one page reads, and call `build()`. The rest keep their values, so nothing is null. It
  is what makes one JTE page from your own data a few lines rather than the whole model.

## 1.1.4 (23 October 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- Every form that posts now carries a CSRF token, when your application hands the pages one.
  The Thymeleaf pages ask for it through `th:action`. The FreeMarker and JTE pages print it from
  a `csrf` value, a map of hidden fields. The guide for your framework, under `frameworks/`, says
  how to fill it. Without a token nothing changes on the page.
- The risk meter on a supplier sets its width from a `data-width` attribute and a rule in the stylesheet,
  not a `style` attribute. The pages now need no inline styles, so they work under a strict
  Content-Security-Policy. Copy the new stylesheet over the old one when you copy the pages.

## 1.1.3 (23 September 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- The framework guide covers two things that go wrong when you update, both found by doing it.
  If some parts of a page look unstyled and the rest look fine, the stylesheet is an older copy:
  copy the new one over it and reload. If every page answers 404 while the stylesheet loads, the
  pages are one folder above the `veriport` folder they belong in: move them and restart the app.

## 1.1.2 (23 September 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same, and
no page renders differently.

Every edition now comes from the same general scripts that will build every future template.
These are the only differences that made:

- The Thymeleaf pages show real sample data in every repeated row: the first supplier, the first
  document, the first person on the team. They showed stand-ins like "Name" and "0" before, so a
  page opened straight in a browser now looks like the design.
- Stray blank lines around the category and region checkboxes are gone.
- The overview's stat cards write their colour class the way every other class is written, so an
  empty one leaves no trailing space.
- `VeriportModel.java` says "change a value" where it named a supplier, and one line of it wraps
  differently.

## 1.1.1 (23 September 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- Every button works in the example controller. Sign out, save, add and delete all post a form,
  and the controller only answered links, so each button showed "405 Method Not Allowed". Now
  it opens the page the form names.
- The pages go in a `veriport` folder of their own: `templates/veriport/`, or
  `src/main/jte/veriport/` for JTE. They can no longer overwrite a `login.html` or a `404.html`
  your app already has. If you copy the new controller, move the pages into that folder too.
- `/veriport` without the slash opens the overview too.
- The README fits on one screen. The notes on why each page looks the way it does moved to
  `DESIGN.md`.
- The framework guide is one set of steps you can paste. Before each release, every edition is
  now installed that way into fresh applications on two framework versions, and every page, link
  and button is tried.
- The guide says how to set up JTE for a jar. A new project usually has JTE's development mode
  on, which reads the pages from disk, so a jar failed on every page.

## 1.1.0 (23 September 2026)

The middle of the app: the form that creates and edits a supplier, and the pages behind the
three sidebar links that went nowhere. Nothing is removed or renamed. Some pages you already
have now show values from the model that they showed as fixed text, so read "What to add to
your model" before you copy them over.

### New pages

- `supplier-new`, `supplier-new-rejected` and `supplier-edit`: the supplier form, empty,
  rejected with three errors, and filled in. One form, rendered three times.
- `suppliers-added` and `suppliers-deleted`: the list after a create or a delete, with a banner
  that says what happened.
- `supplier-delete-dialog`: the delete confirmation as a dialog over the record.
  `supplier-delete-confirm` stays.
- `documents`, `audits`, `team` and `team-invite`: the pages behind Documents, Audits and Team,
  and the form that invites somebody.
- `profile`: your own account.
- `user-menu-open`: the account menu, which is now part of every signed-in page.
- `suppliers-filter-menu`: the region filter as a menu over the list.
  `suppliers-filter-region` stays.
- `overview-first-run`: the dashboard on the day the tool is installed.

### Pages you already have

- **Every signed-in page.** Documents, Audits and Team link to their pages. The name at the
  bottom of the sidebar, and the avatar on a phone, open the account menu, which is new markup
  at the end of the page. The Documents badge shows the model's count and hides when it is
  empty.
- **`supplier-detail`** shows the supplier from the model: its name and id, its status, region
  and facts, and the counts on its tabs. Edit opens `supplier-edit.html`.
- **`supplier-delete-confirm`** shows the supplier from the model too, and posts to
  `suppliers-deleted.html`.
- **`overview`** shows the activity feed from the model. "Add supplier" opens the new form, here
  and on the supplier list pages.
- **`suppliers-filter-region`** shows the model's page range, and Status and Risk band no longer
  drop behind the open menu on a wide screen.

### What to add to your model

These are the fields pages you already have now read. The new records and fields the new pages
read are all in `VeriportModel.java`.

- `documentsDue`, on every signed-in page, for the Documents badge. An empty String hides it.
- `activity`, and each entry's `actor`, `action`, `datetime` and `when`, on `overview`. Each
  entry also has two new fields, `subject` and `object`: a long value shown before or after the
  action, cut short with an ellipsis, or empty.
- `selected`, on `supplier-detail` and `supplier-delete-confirm`: the supplier in full, with a
  new `detail` field holding a `SupplierDetail` (its id, dates, contact, owner and counts). A
  supplier seen only as a table row can use `SupplierDetail.NONE`.
- `highlighted`, a new flag on each supplier row, on `suppliers` and `suppliers-filter-region`.
  It tints the row just added. Set it to false.
- `pageRange`, which `suppliers-filter-region` now shows as well.

### Also

- The example controller opens the overview at `/veriport/`. It opened the 403 page, "Access
  denied", because that comes first in alphabetical order.
- The framework guide and the controller's comment say plainly that the JTE pages name our
  package, and give the one-line command that points them at yours.
- README.md describes every page, and its Updating section says what a minor can do.
- The role under your name in the sidebar stays readable while its button is hovered or open.

## 1.0.2 (23 September 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- On a phone, the top bar shows your brand, its mark and the signed-in person's initials. It
  showed "Veriport", "V" and "PR" whatever your model said.
- Every edition puts your brand in the page title and beside the logo. Thymeleaf left the
  title as "Veriport", and JTE and FreeMarker left the sidebar and the sign-in pages that way.
- This file. Every download carries it now.
- The version is in the name of the zip and of the folder it unzips into, so an old download
  and a new one sit side by side.
- README.md has an Updating section.

## 1.0.1 (22 September 2026)

Nothing you wired up changes. The pages, the model and what each page reads are the same.

- The supplier table lays out as a table again. Its rows carried the class `row`, which the
  stylesheet also uses for the settings form's two-column grid, so each supplier's row stacked
  into a column. The rows are `data-row` now. If you styled `tr.row` in your own CSS, rename it.

## 1.0.0 (4 September 2026)

The first release. Twenty-two pages: signing in and every way it fails, the dashboard, the
supplier register with its empty and filtered states, one supplier in full, settings, and the
403, 404 and 500 pages. In four editions: plain HTML, Thymeleaf, FreeMarker and JTE.
