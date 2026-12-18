# How Veriport is designed

You do not need any of this to use the template. It is for when you restyle it or add pages,
and it says why each page looks the way it does.

## Rules every page keeps

- **One stylesheet, and nothing fetched.** No images, no scripts, and no fonts from the
  internet. The design is set in IBM Plex. Without it installed, the pages fall back to the
  system UI face. To get IBM Plex exactly, put its woff2 files beside `veriport.css` and add
  your own `@font-face` rules. IBM Plex is under the SIL Open Font Licence.
- **No JavaScript.** The account menu, the region filter menu and the delete dialog are real
  layers over the page, built with the `popover` attribute. They open and close with no script
  in every current browser. Escape or a click outside closes them. Everything else that changes
  a page is its own file: a form rejected, a row just added, a record just deleted.
- **No `style` attributes, with one exception.** The risk meter on the supplier detail page and
  in the delete dialog carries `style="width:72%"`, because that width is the value shown.
  Everything else is a class, so the pages render correctly under a Content Security Policy
  that blocks inline styles.
- **Every colour is a custom property in `:root`.** Rebrand by editing that one block. No hex
  value appears anywhere else in the stylesheet.
- **Every form and link points at the page that shows the result**, so the set is clickable as
  it is. Point them at your own endpoints when you wire it up.
- **The FreeMarker pages are `.ftlh`, not `.ftl`.** The `h` selects the HTML output format,
  which turns on escaping. Rename them and bound values stop being escaped.
- **The product is fictional.** Veriport does supplier compliance for manufacturers. All
  names, emails, dates and figures are invented. Swap "supplier" for whatever your product
  manages: the table, detail, form and settings pages only need new labels and copy.

## Type and colour

- Body and UI: IBM Plex Sans. Numerals, IDs, timestamps: IBM Plex Mono.
- Ink `#18181b`, muted `#71717a`, hairline `#e4e4e7`, page `#fff`, subtle fill `#fafafa`.
- One accent, blue `#2563eb` / `#1d4ed8`, used for links, focus and selection only.
- Status colours: green `#15803d` active/verified, amber `#a16207` review/expiring,
  red `#b91c1c` suspended/expired/destructive, grey `#52525b` invited.
- Primary buttons are ink, not accent, so the accent stays available for your brand.
- Menus and the dialog sit on `--shadow-layer`, over a `--scrim` that dims the page behind
  them. Both are tokens in `:root` with every other colour.

## Responsive decisions, and why

**The sidebar.** Above 900px it is a 208px vertical rail. Below that it becomes a
top bar (logo, account) plus a horizontally scrolling nav strip under it. No drawer,
no hamburger, no `:target` or checkbox hack. A CSS-only drawer needs stateful markup
on every page that you then have to keep in sync, and it traps keyboard users when
it fails. The strip is always visible, always reachable by tab, and scrolls with the
thumb.

**Eight columns at 400px.** Horizontal scroll inside the table only, with the
checkbox and supplier-name columns pinned left. Considered and rejected: a stacked
card per row, which destroys column-to-column comparison, the only reason a table
exists; and dropping columns by priority, which hides data with no way to get it
back without JavaScript. Scroll keeps every value reachable and keeps the row
readable, because the name stays on screen while you swipe to spend and status.
The page footer says so in words: "swipe the table sideways for spend, audit date
and status."

**Menus and the dialog.** On a wide screen a menu opens beside whatever opened it. On
a phone every layer becomes a sheet from the bottom with 44px rows, because a floating
box near the edge of a small screen ends up half off it.

**Forms.** Two columns, label beside control, above 900px. One column below it, like
settings.

## Table details worth keeping when you edit it

- Numeric columns (`Docs`, `Risk`, `Annual spend`) are right-aligned with
  `font-variant-numeric: tabular-nums`, so figures line up digit for digit.
- The header is `position: sticky; top: 0` inside a scrolling body container.
  The pinned columns are `position: sticky; left: 0 / 34px` with an explicit
  background, because sticky cells are transparent by default and will smear.
- Long values are `text-overflow: ellipsis` with the full string in `title`.
  Every truncated cell keeps its full text available.
- Sortable headers are `<a>`, not `<th>` with a click handler, so they are
  keyboard-reachable and show a focus ring. Pagination is links with
  `aria-current="page"` on the current one, and a non-link `aria-disabled` span
  for the unavailable direction.
- Every interactive element has a visible focus state. Do not remove the
  `box-shadow` focus rings when restyling.
- Two values are deliberately hostile to the layout: the supplier
  "Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd." (62 characters)
  and the contact "margarethe.van-der-linden@northgate-industrial-supply.co.uk"
  (58 characters). If your styling survives those, it survives real data.

## Pages

### Signing in

**login.html**: email, password, remember me, three social buttons, links to
register and forgot. Two-column: form left, quote and compliance marks right.
Varies: the quote panel is static copy; the three social providers are a repeated
button (label and icon slot). The right panel is `display: none` below 900px.

**login-error.html**: the same form after a rejected sign-in. Carries an alert
region ("That email or password is not right") plus the lockout rule, the email
field refilled, the password field emptied and marked `aria-invalid`. Repeats:
one alert block, reusable for any form-level failure.

**register.html**: request access, shown with per-field errors. Repeats: label,
input, error line. Varies: which fields carry an error, and the error text.
Three of five fields are wrong here (consumer email domain, short password,
mismatched confirmation) plus a form-level count. The clean version is the same
file with the red borders and `<span>` error lines removed.

**login-locked.html**: the lockout that login-error.html threatens. States the
duration, when it was locked, when it unlocks, that it clears itself, and that a
password reset clears it immediately. Varies: the address and the two timestamps.
Says what to do if the attempts were not the account holder's, which is the only
reason this screen is worth designing.

**forgot-password.html**: one email field and the link's lifetime stated up front
(60 minutes, single use). Nothing varies except the email.

**forgot-password-sent.html**: check your inbox. Repeats nothing. Varies: the
address it was sent to, which wraps because real addresses are long. Includes the
"nothing arrived" copy, which is what people actually need on this screen.

**reset-password.html**: new password plus confirmation, with three requirements
listed and their met/unmet state. Varies: the tick or circle per requirement, and
the issue/expiry timestamps in the footnote.

**reset-password-expired.html**: the dead-link state. States why (60 minutes,
single use, already opened), when the link was issued, that the old password still
works, and offers a fresh link with the address prefilled.

**two-factor.html**: six single-character inputs with per-digit `aria-label`,
a trust-this-device option, and links to a recovery code or a different account.
Varies: how many digits are filled, and the seconds remaining.

**two-factor-error.html**: wrong code. Alert explains that codes rotate every
30 seconds (so retyping the same one will fail again) and states attempts
remaining. All six inputs carry the error border and `aria-invalid`.

### The dashboard

**overview.html**: four stat cards, one chart, recent activity. Repeats: stat card
(label, value, delta line; the delta is green for good, amber for attention,
grey for neutral); activity row (actor, action, object, timestamp). The chart is
inline SVG with a hand-written `points` list and a text `aria-label`; replace the
coordinates, keep the label. The Documents badge in the sidebar, on every signed-in
page, is the number of documents expiring in the next 30 days.

**overview-first-run.html**: the dashboard on the day the tool is installed. No
zeros, no empty chart, no empty feed, because four zeros read as broken. It says
what the page will show once there is data and asks for one thing: add a supplier,
with importing a CSV offered as a link because it is the same goal. Below, the
three steps that follow, numbered because they are a sequence. The top bar drops
its search and its "Add supplier" so there is one ask on the page, and the sidebar
drops the Documents badge, because a badge reading 0 is noise. Varies: nothing but
the copy; the badge hides at zero.

**user-menu-open.html**: the account menu. It is part of every signed-in page, not
only this one: the name at the bottom of the sidebar is a button that opens it, and
on a narrow screen the avatar in the top bar does. It shows who you are (name and
role), then Your profile, Settings and Sign out, where Sign out is a form that
posts. It opens above the footer on a wide screen, under the avatar between 600 and
900px, and as a sheet on a phone. This file is the same markup as overview.html; it
gives the open menu a page of its own. Click the name to open it. Varies: the name,
role and initials.

**settings.html**: sections in a two-column layout with a sticky section nav.
Shown rejected: a form-level "Nothing was saved" alert that links to each bad
field, and two field-level errors that say what a valid value looks like. Repeats:
section card, label/control row, radio group.

**settings-saved.html**: the same page accepted. Green status region that says
what changed and what it does not affect (the 47 documents already in review keep
their old deadline), Save disabled because there are no pending changes, and the
last-saved line updated. Both files are the same markup with one banner swapped.

**profile.html**: your own account, kept light. Details (name, email, and your
role, which only an admin can change), a password change (current, new, confirm),
and sign out, here or everywhere else. Two separate forms, so changing a password
never resubmits a name. Varies: the name, email, role, when the password last
changed, and when you signed in.

### Suppliers

**suppliers.html**: the data table. Filters, sortable columns, pagination, row
selection and a bulk action bar. Repeats: one `<tr>` of eight columns. Varies:
`Status` is one of active, suspended, under review or invited, and changes the
badge colour; `Risk` colours green under 50, amber to 80, red above. The bulk bar
is only present when rows are selected. The unselected version is the same file
with that one `<div>` removed. Empty variants are separate files.

**suppliers-empty.html**: nothing on the register yet. Filters are rendered
disabled, the table keeps its header, and the body is one `colspan="9"` cell
holding the empty state: what this table will hold, how to get data in, and a
link to the CSV column reference. Real copy, because "No data" tells nobody
anything.

**suppliers-no-results.html**: filters match nothing. Distinct from the page
above, and the distinction matters: the copy names the three active filters, tells
the user the record they searched for exists but sits in another region, and offers
to widen rather than only to clear.

**suppliers-filter-region.html**: the Region filter dropdown, open, as a page of its
own: a checkbox per region with a live count, Apply (submits) and Cancel (returns to
suppliers.html). The trigger carries `aria-expanded="true"`. Repeats: one checkbox
row per option. Copy this page per filter; status and risk band work the same way.

**suppliers-filter-menu.html**: the same filter as a menu over the list, not a page.
Click Region to open it. Its insides are the same checkbox rows. It sits inside the
toolbar form, so Apply submits the search box and the regions together and nothing
typed is lost; Cancel only closes it. The Region button looks pressed while the menu
is open. On a phone it is a sheet with 44px rows. Keep this one, the page above, or
both.

**suppliers-added.html**: the list after a create, with a green banner naming the
new supplier as a link to its record, saying who has been asked for documents, and
offering "Add another". The new row is tinted so the eye lands on it, and shows what a
new record looks like: no documents, no audit yet, status Invited. Selection, the
bulk bar and the filter chip are gone, because a redirect lands on a clean list. The
banner is a component that works above any list or record page: a `div.flash`, first
in `<main>`, holding an alert with `role="status"`. Green for added and saved,
neutral for removed.

**suppliers-deleted.html**: the list after a delete, with a neutral banner: what was
deleted, that its 24 documents went with it, that its 7 audit entries are kept for
seven years, and a link to Audits, where they now live.

**supplier-detail.html**: one record. Tabs (overview, documents, audits, contacts,
activity) as links with `aria-selected`; related documents as a nested table;
audit history; a details sidebar with a risk bar; linked purchase orders. The
destructive actions sit in a bordered "Danger zone" section at the very bottom,
below a rule, separated from every other control on the page, with delete
described in full (24 documents removed, audit entries kept seven years,
cannot be undone). Repeats: document row (state is verified, expiring, in review
or expired), audit entry, purchase order. Edit opens supplier-edit.html.

**supplier-new.html**: the supplier form, empty. Three sections as cards: Company
(name, legal entity, region, VAT or tax ID), Primary contact (name, email, phone),
Supply (categories, annual spend, notes). Every kind of control appears once: text,
email, tel, a select, a group of checkboxes, a number with its currency, and a long
text field. Required fields carry an asterisk and the `required` attribute, and a
legend at the top says what the asterisk means, so nothing relies on colour. The
form is `novalidate`, so your server's messages are the only ones a person sees.
Repeats: one field row, the settings row, for every field without exception: a
label, then the control, an optional hint and an optional error. The group of
checkboxes is the same row with a group label, because a `<label>` can only name one
control.

**supplier-new-rejected.html**: the same form after a failed submit, for Kestrel
Fasteners. The summary is the settings summary exactly: "Nothing was saved", then a
sentence linking to each bad field. Three errors: the VAT number is missing for an
EMEA supplier (a rule about two fields together), no category is chosen, and the
annual spend is "£284k". Each error says what a valid value looks like. The awkward
values are all accepted, because a real form must accept them: a 61-character legal
entity with an ampersand, a contact name with an accent and an apostrophe, an email
with a plus sign, a phone number with an extension, and a note of three paragraphs.
Varies: which fields carry an error, the error text, and the links in the summary.

**supplier-edit.html**: the same form filled in for the supplier on the detail
page. What changes from new: the title, "Save changes" instead of "Add supplier", a
quiet "Back to the record" link, a last-saved line beside the buttons, and the
danger zone below the form. The legal entity is the supplier's Chinese registered
name, which tests CJK text in an input. The three form pages are one form rendered
three times: bind one and you have all three.

**supplier-delete-confirm.html**: the destination of the danger zone's "Delete
supplier…". Confirmation is typing the supplier's exact name plus acknowledging that
the owner was told, not a single OK button. Lists what is removed (24 documents, 4
contacts), what is kept (7 audit entries, 7-year retention), and what breaks (3
purchase orders worth $1,618,650 lose their reference). Offers suspend as the
reversible alternative. Repeats: one consequence row, tagged Removed, Kept or
Blocked.

**supplier-delete-dialog.html**: the same confirmation as a dialog over the detail
page, built from the confirmation page's own parts. Click "Delete supplier…" in the
danger zone to open it. The page behind is dimmed. The body scrolls and the buttons
stay put, so on a short screen they are never lost. Focus lands on the name field.
On a phone it is a sheet from the bottom. Keep this, the page above, or both.

### Documents, audits and the team

**documents.html**: every document across every supplier, opened on the view people
come for, "Expiring in 30 days", whose count is the badge in the sidebar. The other
views (in review, expired, all) are tabs with their own counts. A second table, with
a different shape: document, supplier, type, state, expires, days left, uploaded by,
sorted soonest first. The expiry date is red inside 7 days and amber inside 30, and
the "Left" column says the same thing in words, so colour is never the only signal.
Repeats: one row of eight cells, with the same pinned name on a phone as the supplier
table. Varies: the state (verified, expiring, in review or expired), the expiry
colour, and which view tab is current.

**audits.html**: scheduled and completed audits as an agenda, not a table, because
this is the one page about dates rather than records. Upcoming audits for the next
six months are grouped by month, with anything overdue in its own red group at the
top. Each item is a date block, the supplier, a line with the audit type, place and
auditor, and a status: Confirmed, Awaiting supplier or Overdue. Completed audits use
the same item with the month under the day, an outcome (Passed, Findings open,
Failed) and one line saying what was found. Two columns on a wide screen, one on a
phone. Repeats: the month group and the agenda item. Varies: which months are
present, how many items each has, each item's values, and the note, which is
optional.

**team.html**: the people who use this tool. Name, email, role, access, last active,
state, and an action. The signed-in user carries a "You" mark and links to their
profile. Invited people have not chosen a name yet, so the name cell says so, and
each has "Resend invite". One invitation has expired. A deactivated person has
"Reactivate". Both actions are buttons in a form that posts, because they change
something. Below the table, what each role can do, in the same sentences the invite
form uses. Varies: the state (active, invited or deactivated), the "You" mark, and
the action, which may be empty.

**team-invite.html**: invite a teammate. Email; role as four radios, each with the
sentence that says what it can do; access as three radios, where "Suppliers in these
regions" holds a group of region checkboxes and "Named suppliers only" holds a text
box for supplier IDs, one per line; and an optional message.

### Errors

**403.html**: forbidden. Names the user's role, says what that role does and does
not cover, offers to request access, and prints a reference. The signed-in shell
stays around it.

**404.html**: not found. Says the link may be stale or the record deleted, and
points at where the data would still be (audits outlive deleted suppliers).

**500.html**: server error. States that nothing was saved, warns not to re-enter
data before checking, and shows a copyable request reference and timestamp.

### Narrow

The 360px versions of **overview.html**, **suppliers.html** and **login.html** are
in the same files, not separate ones. The breakpoints are in the stylesheet. Hit
targets go to 44px, the login side panel drops, the stat cards go two-up, and the
table gets its pinned-column scroll.

Every page in the set is checked at 360px, 600px, 900px and 1280px before each release, with its
menus and dialog open and shut, and none of them scrolls sideways. Where something is wider
than the viewport it scrolls inside its own container: the tables, and the navigation
strip that replaces the sidebar. That is the distinction worth keeping if you restyle.
A page that scrolls horizontally is a page somebody has to fight on a phone.
