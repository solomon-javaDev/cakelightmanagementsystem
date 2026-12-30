# Veriport, page by page

What each page reads from `VeriportModel`, which pages it links to, and where its forms send.
It is written from the pages themselves, so it matches them. The field names are the same
in every edition: JTE calls them on `VeriportModel`, and Thymeleaf and FreeMarker read them by
name, from `VeriportModel.asMap()` or from your own model attributes.

To serve a page from your own data, set the fields it reads and leave the rest. In JTE,
start from `VeriportModel.from(VeriportModel.sample())`, set those fields and call `build()`.
The guide for your framework walks through one page in full.

Text a page shows that is not in its table, such as its headings, labels and help, is
written into the page file itself. Change it there.

## On every page

Every page reads these. Set them once, in one place, and every page shows them.

| Field | Type | What it is |
|---|---|---|
| `brand` | `String` | every page |
| `brandMark` | `String` | every page |

Every page links to `overview`.

## 403

Access denied — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `role` | `String` | 403 |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `profile`.

Forms send POST to `login`.

## 404

Page not found — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `profile`.

Forms send POST to `login`.

## 500

Server error — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `profile`.

Forms send POST to `login`.

## audits

Audits — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `auditsSummary` | `String` | audits |
| `upcoming` | `List<AuditMonth>` | audits, grouped by month, overdue first |
| `completed` | `List<Audit>` | audits |

Records it builds: [`AuditMonth`](#auditmonth-record), [`Audit`](#audit-record).

Links to `suppliers`, `documents`, `team`, `settings`, `supplier-detail`, `profile`.

Forms send POST to `login`.

## documents

Documents — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `dueDocuments` | `List<Document>` | documents, the expiring view |
| `documentsInReview` | `String` | documents |
| `documentsExpired` | `String` | documents |
| `documentsOnFile` | `String` | documents |
| `dueRange` | `String` | documents |

Records it builds: [`Document`](#document-record).

Links to `suppliers`, `audits`, `team`, `settings`, `supplier-detail`, `profile`.

Forms send GET to `documents` with `q`, POST to `login`.

## forgot-password

Reset your password — Veriport

Reads nothing beyond what every page reads.

Links to `login`.

Forms send POST to `forgot-password-sent` with `email`.

## forgot-password-sent

Check your inbox — Veriport

| Field | Type | What it is |
|---|---|---|
| `sentTo` | `String` | forgot-password-sent |

Links to `forgot-password`, `login`.

## login

Sign in — Veriport

Reads nothing beyond what every page reads.

Links to `forgot-password`, `register`.

Forms send POST to `overview` with `email`, `password`, `remember`.

## login-error

Sign in — Veriport

Reads nothing beyond what every page reads.

Links to `forgot-password`.

Forms send POST to `overview` with `email`, `password`, `remember`.

## login-locked

Account locked — Veriport

| Field | Type | What it is |
|---|---|---|
| `lockedEmail` | `String` | login-locked |

Links to `forgot-password`, `login`.

## overview

Overview — Veriport

| Field | Type | What it is |
|---|---|---|
| `stats` | `List<Stat>` | overview |
| `activity` | `List<Activity>` | overview |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Stat`](#stat-record), [`Activity`](#activity-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `profile`.

Forms send POST to `login`.

## overview-first-run

Overview — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `noDocumentsDue` | `String` | overview-first-run, whose badge is hidden; deliberately empty |

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `profile`.

Forms send POST to `login`.

## profile

Your profile — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `userEmail` | `String` | profile |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `passwordChanged` | `String` | profile |
| `signedInSince` | `String` | profile |

Links to `suppliers`, `documents`, `audits`, `team`, `settings`.

Forms send POST to `profile` with `name`, `email`, POST to `profile` with `current_password`, `new_password`, `new_password_confirm`, POST to `login`.

## register

Request access — Veriport

Reads nothing beyond what every page reads.

Links to `login`.

## reset-password

Choose a new password — Veriport

Reads nothing beyond what every page reads.

Forms send POST to `overview` with `password`, `password_confirm`.

## reset-password-expired

Link expired — Veriport

| Field | Type | What it is |
|---|---|---|
| `issuedAt` | `String` | reset-password-expired |

Links to `login`.

Forms send POST to `forgot-password-sent` with `email`.

## settings

Settings — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Links to `suppliers`, `documents`, `audits`, `team`, `profile`.

Forms send POST to `settings-saved` with `entity`, `billing_email`, `address`, `currency`, `review_window`, `overdue`, `second_approver`, POST to `login`.

## settings-saved

Settings — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `profile`.

Forms send POST to `settings-saved` with `entity`, `billing_email`, `address`, `currency`, `review_window`, `second_approver`, POST to `login`.

## supplier-delete-confirm

Delete supplier — Veriport

| Field | Type | What it is |
|---|---|---|
| `selected` | `Supplier` | supplier-detail, its edit, delete and dialog pages |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Supplier`](#supplier-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-detail`, `profile`.

Forms send POST to `suppliers-deleted` with `confirm`, `notified`, POST to `login`.

## supplier-delete-dialog

Zhongshan Precision Components &amp; Tooling — Veriport

| Field | Type | What it is |
|---|---|---|
| `selected` | `Supplier` | supplier-detail, its edit, delete and dialog pages |
| `documents` | `List<Document>` | supplier-detail, the supplier's own documents |
| `audits` | `List<Audit>` | supplier-detail, the supplier's audit history |
| `orders` | `List<Order>` | supplier-detail |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Supplier`](#supplier-record), [`Document`](#document-record), [`Audit`](#audit-record), [`Order`](#order-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-edit`, `supplier-detail`, `profile`.

Forms send POST to `suppliers-deleted` with `confirm`, `notified`, POST to `login`.

## supplier-detail

Zhongshan Precision Components &amp; Tooling — Veriport

| Field | Type | What it is |
|---|---|---|
| `selected` | `Supplier` | supplier-detail, its edit, delete and dialog pages |
| `documents` | `List<Document>` | supplier-detail, the supplier's own documents |
| `audits` | `List<Audit>` | supplier-detail, the supplier's audit history |
| `orders` | `List<Order>` | supplier-detail |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Supplier`](#supplier-record), [`Document`](#document-record), [`Audit`](#audit-record), [`Order`](#order-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-edit`, `supplier-delete-confirm`, `profile`.

Forms send POST to `login`.

## supplier-edit

Edit supplier — Veriport

| Field | Type | What it is |
|---|---|---|
| `selected` | `Supplier` | supplier-detail, its edit, delete and dialog pages |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `editForm` | `SupplierForm` | supplier-edit |
| `lastSaved` | `String` | supplier-edit |

Records it builds: [`Supplier`](#supplier-record), [`SupplierForm`](#supplierform-record), [`SupplierDetail`](#supplierdetail-record), [`Problem`](#problem-record), [`Field`](#field-record), [`Options`](#options-record), [`Option`](#option-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-detail`, `supplier-delete-confirm`, `profile`.

Forms send POST to `supplier-detail` with `name`, `legal_entity`, `region`, `tax_id`, `contact_name`, `contact_email`, `contact_phone`, `categories`, `annual_spend`, `notes`, POST to `login`.

## supplier-new

New supplier — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `newForm` | `SupplierForm` | supplier-new |

Records it builds: [`SupplierForm`](#supplierform-record), [`Problem`](#problem-record), [`Field`](#field-record), [`Options`](#options-record), [`Option`](#option-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `profile`.

Forms send POST to `supplier-new-rejected` with `name`, `legal_entity`, `region`, `tax_id`, `contact_name`, `contact_email`, `contact_phone`, `categories`, `annual_spend`, `notes`, POST to `login`.

## supplier-new-rejected

New supplier — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `rejectedForm` | `SupplierForm` | supplier-new-rejected |

Records it builds: [`SupplierForm`](#supplierform-record), [`Problem`](#problem-record), [`Field`](#field-record), [`Options`](#options-record), [`Option`](#option-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `profile`.

Forms send POST to `suppliers-added` with `name`, `legal_entity`, `region`, `tax_id`, `contact_name`, `contact_email`, `contact_phone`, `categories`, `annual_spend`, `notes`, POST to `login`.

## suppliers

Suppliers — Veriport

| Field | Type | What it is |
|---|---|---|
| `suppliers` | `List<Supplier>` | suppliers, three of them ticked |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `recordCount` | `String` | the supplier list pages |
| `pageRange` | `String` | the supplier list pages |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Supplier`](#supplier-record), [`SupplierDetail`](#supplierdetail-record).

Links to `documents`, `audits`, `team`, `settings`, `supplier-new`, `suppliers-filter-region`, `supplier-detail`, `profile`.

Forms send GET to `suppliers` with `q`, POST to `login`.

## suppliers-added

Suppliers — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `recordCount` | `String` | the supplier list pages |
| `pageRange` | `String` | the supplier list pages |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `justAdded` | `Supplier` | suppliers-added, the banner |
| `afterAdd` | `List<Supplier>` | suppliers-added, the new row tinted |

Records it builds: [`Supplier`](#supplier-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `supplier-detail`, `suppliers-filter-region`, `profile`.

Forms send GET to `suppliers` with `q`, POST to `login`.

## suppliers-deleted

Suppliers — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `justDeleted` | `Supplier` | suppliers-deleted, the banner |
| `afterDelete` | `List<Supplier>` | suppliers-deleted |
| `afterDeleteCount` | `String` | suppliers-deleted |
| `afterDeleteRange` | `String` | suppliers-deleted |

Records it builds: [`Supplier`](#supplier-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `suppliers-filter-region`, `supplier-detail`, `profile`.

Forms send GET to `suppliers` with `q`, POST to `login`.

## suppliers-empty

Suppliers — Veriport

| Field | Type | What it is |
|---|---|---|
| `noSuppliers` | `List<Supplier>` | suppliers-empty and suppliers-no-results; deliberately empty |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `emptyRegister` | `String` | suppliers-empty |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Supplier`](#supplier-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `profile`.

Forms send POST to `login`.

## suppliers-filter-menu

Suppliers — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `recordCount` | `String` | the supplier list pages |
| `pageRange` | `String` | the supplier list pages |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `unselected` | `List<Supplier>` | suppliers-filter-menu, the list behind the open menu |

Records it builds: [`Supplier`](#supplier-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `supplier-detail`, `profile`.

Forms send GET to `suppliers` with `q`, `region`, POST to `login`.

## suppliers-filter-region

Suppliers — Veriport

| Field | Type | What it is |
|---|---|---|
| `filtered` | `List<Supplier>` | suppliers-filter-region, the rows the filter matches |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `recordCount` | `String` | the supplier list pages |
| `pageRange` | `String` | the supplier list pages |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Supplier`](#supplier-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `supplier-detail`, `profile`.

Forms send GET to `suppliers` with `region`, POST to `login`.

## suppliers-no-results

Suppliers — Veriport

| Field | Type | What it is |
|---|---|---|
| `noSuppliers` | `List<Supplier>` | suppliers-empty and suppliers-no-results; deliberately empty |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `noResults` | `String` | suppliers-no-results |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Supplier`](#supplier-record), [`SupplierDetail`](#supplierdetail-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `profile`.

Forms send GET to `suppliers` with `q`, POST to `login`.

## team

Team — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `teamSummary` | `String` | team |
| `team` | `List<Person>` | team |

Records it builds: [`Person`](#person-record).

Links to `suppliers`, `documents`, `audits`, `settings`, `team-invite`, `profile`.

Forms send POST to `team`, POST to `login`.

## team-invite

Invite a teammate — Veriport

| Field | Type | What it is |
|---|---|---|
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |
| `inviteRegions` | `List<Option>` | team-invite |

Records it builds: [`Option`](#option-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `profile`.

Forms send POST to `team` with `email`, `role`, `access`, `regions`, `supplier_ids`, `message`, POST to `login`.

## two-factor

Two-factor code — Veriport

| Field | Type | What it is |
|---|---|---|
| `secondsLeft` | `String` | two-factor |

Links to `login`.

Forms send POST to `overview` with `digit-1`, `digit-2`, `digit-3`, `digit-4`, `digit-5`, `digit-6`, `trust`.

## two-factor-error

Two-factor code — Veriport

Reads nothing beyond what every page reads.

Forms send POST to `overview` with `digit-1`, `digit-2`, `digit-3`, `digit-4`, `digit-5`, `digit-6`.

## user-menu-open

Overview — Veriport

| Field | Type | What it is |
|---|---|---|
| `stats` | `List<Stat>` | overview |
| `activity` | `List<Activity>` | overview |
| `userName` | `String` | every signed-in page, and profile |
| `userRole` | `String` | every signed-in page, and profile |
| `userInitials` | `String` | every signed-in page |
| `documentsDue` | `String` | the Documents badge on every signed-in page, and documents; empty hides the badge |

Records it builds: [`Stat`](#stat-record), [`Activity`](#activity-record).

Links to `suppliers`, `documents`, `audits`, `team`, `settings`, `supplier-new`, `profile`.

Forms send POST to `login`.

## The records

What is inside each type above, in the order its constructor takes them, with a value from
the sample. Every value a page shows is a `String`, already as it should read: format dates
and amounts before you set them. Pass `""` or an empty list for anything you have none of.

### Supplier record

A supplier, as one row of the table. On its own page it also has the detail.

| Field | Type | What it is | For example |
|---|---|---|---|
| `name` | `String` |  | `Zhongshan Precision Components & Tooling (Gua...` |
| `contact` | `String` | the contact email | `lianhua.chen@zhongshan-precision.com.cn` |
| `region` | `String` |  | `APAC` |
| `docs` | `String` | documents on file | `24` |
| `risk` | `String` |  | `71.8` |
| `riskBand` | `String` | risk-low, risk-mid or risk-high | `risk-mid` |
| `spend` | `String` | annual spend, preformatted | `$4,182,900` |
| `audit` | `String` | last audit | `12 Aug 2026` |
| `status` | `String` |  | `Active` |
| `statusClass` | `String` | the badge colour, or empty | `badge-active` |
| `selected` | `boolean` | ticked in the table | `true` |
| `highlighted` | `boolean` | tinted, the row just added | `false` |
| `detail` | `SupplierDetail` | what the record page shows beyond the row; empty on rows | a `SupplierDetail` |

### SupplierDetail record

What a supplier's own page shows beyond its row.

| Field | Type | What it is | For example |
|---|---|---|---|
| `id` | `String` |  | `""` |
| `shortName` | `String` | the name in the page title | `""` |
| `since` | `String` | on the register since | `""` |
| `contactName` | `String` |  | `""` |
| `contactRole` | `String` |  | `""` |
| `location` | `String` |  | `""` |
| `owner` | `String` |  | `""` |
| `nextAudit` | `String` |  | `""` |
| `riskWidth` | `String` | the risk meter, in percent | `""` |
| `audits` | `String` | audit entries | `""` |
| `contacts` | `String` |  | `""` |
| `inReview` | `String` | documents in review | `""` |
| `openOrders` | `String` |  | `""` |
| `openOrdersValue` | `String` |  | `""` |

### Stat record

One card on the overview.

| Field | Type | What it is | For example |
|---|---|---|---|
| `label` | `String` |  | `Active suppliers` |
| `value` | `String` |  | `1,284` |
| `delta` | `String` |  | `+41 this quarter` |
| `deltaClass` | `String` |  | `delta-up` |

### Activity record

One entry in the overview's recent activity.

| Field | Type | What it is | For example |
|---|---|---|---|
| `actor` | `String` | who did it, or empty | `Priya Ramanathan` |
| `action` | `String` | what happened | `approved 3 documents for` |
| `datetime` | `String` |  | `2026-09-03T09:42` |
| `when` | `String` |  | `Today 09:42` |
| `subject` | `String` | a long value before the action, shown truncated, or empty | `""` |
| `object` | `String` | a long value after the action, shown truncated, or empty | `Zhongshan Precision Components & Tooling (Gua...` |

### Document record

A document, as a row on its supplier's page or on the documents page.

| Field | Type | What it is | For example |
|---|---|---|---|
| `name` | `String` |  | `ISO 9001-2015 Quality Management Certificate ...` |
| `type` | `String` |  | `Quality` |
| `expires` | `String` |  | `14 Nov 2026` |
| `expiresClass` | `String` | risk-high inside 7 days, risk-mid inside 30, or empty | `""` |
| `state` | `String` |  | `Verified` |
| `stateClass` | `String` |  | `badge-verified` |
| `supplier` | `String` | empty on the supplier's own page | `""` |
| `left` | `String` | days left, in words | `""` |
| `uploadedBy` | `String` |  | `""` |

### Audit record

An audit, on its supplier's history or on the audits agenda.

| Field | Type | What it is | For example |
|---|---|---|---|
| `when` | `String` | on the supplier's timeline | `12 Aug 2026` |
| `note` | `String` |  | `On-site audit passed with two minor findings,...` |
| `datetime` | `String` |  | `""` |
| `day` | `String` |  | `""` |
| `sub` | `String` | weekday when upcoming, month when completed | `""` |
| `supplier` | `String` |  | `""` |
| `kind` | `String` |  | `""` |
| `place` | `String` | or empty | `""` |
| `auditor` | `String` |  | `""` |
| `status` | `String` |  | `""` |
| `statusClass` | `String` |  | `""` |

### AuditMonth record

A month on the audits agenda, or the overdue group above them.

| Field | Type | What it is | For example |
|---|---|---|---|
| `label` | `String` | a month, or Overdue | `Overdue` |
| `count` | `String` |  | `1 audit` |
| `late` | `boolean` | the overdue group | `true` |
| `items` | `List<Audit>` |  | 1 item |

### Order record

A purchase order linked to the supplier.

| Field | Type | What it is | For example |
|---|---|---|---|
| `ref` | `String` |  | `PO-2026-4471` |
| `amount` | `String` |  | `$318,400` |

### Person record

Somebody on the team, or somebody invited to it.

| Field | Type | What it is | For example |
|---|---|---|---|
| `initials` | `String` |  | `PR` |
| `name` | `String` | empty until they sign up | `Priya Ramanathan` |
| `email` | `String` |  | `priya.ramanathan@ridgewaypolymer.com` |
| `role` | `String` |  | `Compliance lead` |
| `access` | `String` |  | `All regions` |
| `lastActive` | `String` |  | `Today 09:42` |
| `state` | `String` |  | `Active` |
| `stateClass` | `String` |  | `badge-active` |
| `id` | `String` | what the row's action button posts | `""` |
| `you` | `boolean` | the signed-in person | `true` |
| `invited` | `boolean` |  | `false` |
| `deactivated` | `boolean` |  | `false` |

### SupplierForm record

The supplier form, as the new, rejected and edit pages fill it in.

| Field | Type | What it is | For example |
|---|---|---|---|
| `summary` | `String` | the sentence above the links to bad fields, or empty | `""` |
| `problems` | `List<Problem>` | one link per bad field, in page order | 0 items |
| `name` | `Field` |  | a `Field` |
| `legalEntity` | `Field` |  | a `Field` |
| `region` | `Options` |  | a `Options` |
| `taxId` | `Field` |  | a `Field` |
| `contactName` | `Field` |  | a `Field` |
| `contactEmail` | `Field` |  | a `Field` |
| `contactPhone` | `Field` |  | a `Field` |
| `categories` | `Options` |  | a `Options` |
| `annualSpend` | `Field` |  | a `Field` |
| `notes` | `Field` |  | a `Field` |

### Field record

One text field: what is in it, and what is wrong with it.

| Field | Type | What it is | For example |
|---|---|---|---|
| `value` | `String` |  | `""` |
| `error` | `String` | empty when the value is fine | `""` |

### Options record

A set of choices: a select's options, or a group of checkboxes.

| Field | Type | What it is | For example |
|---|---|---|---|
| `items` | `List<Option>` |  | 5 items |
| `error` | `String` | empty when the choice is fine | `""` |

### Option record

One choice in a set.

| Field | Type | What it is | For example |
|---|---|---|---|
| `value` | `String` |  | `""` |
| `label` | `String` |  | `Choose a region` |
| `chosen` | `boolean` | selected or ticked | `true` |

### Problem record

A link from the form's summary to a field that needs correcting.

| Field | Type | What it is | For example |
|---|---|---|---|
| `target` | `String` | the id of the field to jump to | `s-vat` |
| `label` | `String` |  | `VAT or tax ID` |
