package io.sol.cakelightmanagementsystem;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Everything the Veriport pages show, in one object, with sample values.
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
 * <p>Some state pages render from their own fields: the register and its empty state, the
 * badge and the first-run page that hides it, the list before and after an add. Both instances
 * live here because every page renders from this one model.
 *
 * <p>Every field is a value at least one page shows, and these are the pages:
 * <ul>
 * <li>{@code suppliers}: suppliers, three of them ticked</li>
 * <li>{@code filtered}: suppliers-filter-region, the rows the filter matches</li>
 * <li>{@code noSuppliers}: suppliers-empty and suppliers-no-results; deliberately empty</li>
 * <li>{@code selected}: supplier-detail, its edit, delete and dialog pages</li>
 * <li>{@code stats}: overview</li>
 * <li>{@code activity}: overview</li>
 * <li>{@code documents}: supplier-detail, the supplier's own documents</li>
 * <li>{@code audits}: supplier-detail, the supplier's audit history</li>
 * <li>{@code orders}: supplier-detail</li>
 * <li>{@code brand}: every page</li>
 * <li>{@code brandMark}: every page</li>
 * <li>{@code userName}: every signed-in page, and profile</li>
 * <li>{@code userRole}: every signed-in page, and profile</li>
 * <li>{@code userInitials}: every signed-in page</li>
 * <li>{@code recordCount}: the supplier list pages</li>
 * <li>{@code pageRange}: the supplier list pages</li>
 * <li>{@code emptyRegister}: suppliers-empty</li>
 * <li>{@code noResults}: suppliers-no-results</li>
 * <li>{@code role}: 403</li>
 * <li>{@code lockedEmail}: login-locked</li>
 * <li>{@code sentTo}: forgot-password-sent</li>
 * <li>{@code secondsLeft}: two-factor</li>
 * <li>{@code issuedAt}: reset-password-expired</li>
 * <li>{@code userEmail}: profile</li>
 * <li>{@code documentsDue}: the Documents badge on every signed-in page, and documents; empty hides the badge</li>
 * <li>{@code noDocumentsDue}: overview-first-run, whose badge is hidden; deliberately empty</li>
 * <li>{@code unselected}: suppliers-filter-menu, the list behind the open menu</li>
 * <li>{@code justAdded}: suppliers-added, the banner</li>
 * <li>{@code afterAdd}: suppliers-added, the new row tinted</li>
 * <li>{@code justDeleted}: suppliers-deleted, the banner</li>
 * <li>{@code afterDelete}: suppliers-deleted</li>
 * <li>{@code afterDeleteCount}: suppliers-deleted</li>
 * <li>{@code afterDeleteRange}: suppliers-deleted</li>
 * <li>{@code newForm}: supplier-new</li>
 * <li>{@code rejectedForm}: supplier-new-rejected</li>
 * <li>{@code editForm}: supplier-edit</li>
 * <li>{@code lastSaved}: supplier-edit</li>
 * <li>{@code dueDocuments}: documents, the expiring view</li>
 * <li>{@code documentsInReview}: documents</li>
 * <li>{@code documentsExpired}: documents</li>
 * <li>{@code documentsOnFile}: documents</li>
 * <li>{@code dueRange}: documents</li>
 * <li>{@code auditsSummary}: audits</li>
 * <li>{@code upcoming}: audits, grouped by month, overdue first</li>
 * <li>{@code completed}: audits</li>
 * <li>{@code teamSummary}: team</li>
 * <li>{@code team}: team</li>
 * <li>{@code inviteRegions}: team-invite</li>
 * <li>{@code passwordChanged}: profile</li>
 * <li>{@code signedInSince}: profile</li>
 * </ul>
 */
public record VeriportModel(
		List<Supplier> suppliers,
		List<Supplier> filtered,
		List<Supplier> noSuppliers,
		Supplier selected,
		List<Stat> stats,
		List<Activity> activity,
		List<Document> documents,
		List<Audit> audits,
		List<Order> orders,
		String brand,
		String brandMark,
		String userName,
		String userRole,
		String userInitials,
		String recordCount,
		String pageRange,
		String emptyRegister,
		String noResults,
		String role,
		String lockedEmail,
		String sentTo,
		String secondsLeft,
		String issuedAt,
		String userEmail,
		String documentsDue,
		String noDocumentsDue,
		List<Supplier> unselected,
		Supplier justAdded,
		List<Supplier> afterAdd,
		Supplier justDeleted,
		List<Supplier> afterDelete,
		String afterDeleteCount,
		String afterDeleteRange,
		SupplierForm newForm,
		SupplierForm rejectedForm,
		SupplierForm editForm,
		String lastSaved,
		List<Document> dueDocuments,
		String documentsInReview,
		String documentsExpired,
		String documentsOnFile,
		String dueRange,
		String auditsSummary,
		List<AuditMonth> upcoming,
		List<Audit> completed,
		String teamSummary,
		List<Person> team,
		List<Option> inviteRegions,
		String passwordChanged,
		String signedInSince) {

	/** A supplier, as one row of the table. On its own page it also has the detail. */
	public record Supplier(
			String name,
			String contact, // the contact email
			String region,
			String docs, // documents on file
			String risk,
			String riskBand, // risk-low, risk-mid or risk-high
			String spend, // annual spend, preformatted
			String audit, // last audit
			String status,
			String statusClass, // the badge colour, or empty
			boolean selected, // ticked in the table
			boolean highlighted, // tinted, the row just added
			SupplierDetail detail) { // what the record page shows beyond the row; empty on rows

		/** A copy with {@code name} changed. */
		public Supplier withName(String name) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code contact} changed. */
		public Supplier withContact(String contact) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code region} changed. */
		public Supplier withRegion(String region) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code docs} changed. */
		public Supplier withDocs(String docs) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code risk} changed. */
		public Supplier withRisk(String risk) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code riskBand} changed. */
		public Supplier withRiskBand(String riskBand) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code spend} changed. */
		public Supplier withSpend(String spend) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code audit} changed. */
		public Supplier withAudit(String audit) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code status} changed. */
		public Supplier withStatus(String status) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code statusClass} changed. */
		public Supplier withStatusClass(String statusClass) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code selected} changed. */
		public Supplier withSelected(boolean selected) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code highlighted} changed. */
		public Supplier withHighlighted(boolean highlighted) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}

		/** A copy with {@code detail} changed. */
		public Supplier withDetail(SupplierDetail detail) {
			return new Supplier(name, contact, region, docs, risk, riskBand, spend, audit, status, statusClass, selected, highlighted, detail);
		}
	}

	/** What a supplier's own page shows beyond its row. */
	public record SupplierDetail(
			String id,
			String shortName, // the name in the page title
			String since, // on the register since
			String contactName,
			String contactRole,
			String location,
			String owner,
			String nextAudit,
			String riskWidth, // the risk meter, in percent
			String audits, // audit entries
			String contacts,
			String inReview, // documents in review
			String openOrders,
			String openOrdersValue) {

		/** A copy with {@code id} changed. */
		public SupplierDetail withId(String id) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code shortName} changed. */
		public SupplierDetail withShortName(String shortName) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code since} changed. */
		public SupplierDetail withSince(String since) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code contactName} changed. */
		public SupplierDetail withContactName(String contactName) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code contactRole} changed. */
		public SupplierDetail withContactRole(String contactRole) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code location} changed. */
		public SupplierDetail withLocation(String location) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code owner} changed. */
		public SupplierDetail withOwner(String owner) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code nextAudit} changed. */
		public SupplierDetail withNextAudit(String nextAudit) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code riskWidth} changed. */
		public SupplierDetail withRiskWidth(String riskWidth) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code audits} changed. */
		public SupplierDetail withAudits(String audits) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code contacts} changed. */
		public SupplierDetail withContacts(String contacts) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code inReview} changed. */
		public SupplierDetail withInReview(String inReview) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code openOrders} changed. */
		public SupplierDetail withOpenOrders(String openOrders) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A copy with {@code openOrdersValue} changed. */
		public SupplierDetail withOpenOrdersValue(String openOrdersValue) {
			return new SupplierDetail(id, shortName, since, contactName, contactRole, location, owner, nextAudit, riskWidth, audits, contacts, inReview, openOrders, openOrdersValue);
		}

		/** A supplier seen only as a row, where no page shows its detail. */
		public static final SupplierDetail NONE = new SupplierDetail("", "", "", "", "", "", "", "",
				"", "", "", "", "", "");
	}

	/** One card on the overview. */
	public record Stat(
			String label,
			String value,
			String delta,
			String deltaClass) {

		/** A copy with {@code label} changed. */
		public Stat withLabel(String label) {
			return new Stat(label, value, delta, deltaClass);
		}

		/** A copy with {@code value} changed. */
		public Stat withValue(String value) {
			return new Stat(label, value, delta, deltaClass);
		}

		/** A copy with {@code delta} changed. */
		public Stat withDelta(String delta) {
			return new Stat(label, value, delta, deltaClass);
		}

		/** A copy with {@code deltaClass} changed. */
		public Stat withDeltaClass(String deltaClass) {
			return new Stat(label, value, delta, deltaClass);
		}
	}

	/** One entry in the overview's recent activity. */
	public record Activity(
			String actor, // who did it, or empty
			String action, // what happened
			String datetime,
			String when,
			String subject, // a long value before the action, shown truncated, or empty
			String object) { // a long value after the action, shown truncated, or empty

		/** A copy with {@code actor} changed. */
		public Activity withActor(String actor) {
			return new Activity(actor, action, datetime, when, subject, object);
		}

		/** A copy with {@code action} changed. */
		public Activity withAction(String action) {
			return new Activity(actor, action, datetime, when, subject, object);
		}

		/** A copy with {@code datetime} changed. */
		public Activity withDatetime(String datetime) {
			return new Activity(actor, action, datetime, when, subject, object);
		}

		/** A copy with {@code when} changed. */
		public Activity withWhen(String when) {
			return new Activity(actor, action, datetime, when, subject, object);
		}

		/** A copy with {@code subject} changed. */
		public Activity withSubject(String subject) {
			return new Activity(actor, action, datetime, when, subject, object);
		}

		/** A copy with {@code object} changed. */
		public Activity withObject(String object) {
			return new Activity(actor, action, datetime, when, subject, object);
		}
	}

	/** A document, as a row on its supplier's page or on the documents page. */
	public record Document(
			String name,
			String type,
			String expires,
			String expiresClass, // risk-high inside 7 days, risk-mid inside 30, or empty
			String state,
			String stateClass,
			String supplier, // empty on the supplier's own page
			String left, // days left, in words
			String uploadedBy) {

		/** A copy with {@code name} changed. */
		public Document withName(String name) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}

		/** A copy with {@code type} changed. */
		public Document withType(String type) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}

		/** A copy with {@code expires} changed. */
		public Document withExpires(String expires) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}

		/** A copy with {@code expiresClass} changed. */
		public Document withExpiresClass(String expiresClass) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}

		/** A copy with {@code state} changed. */
		public Document withState(String state) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}

		/** A copy with {@code stateClass} changed. */
		public Document withStateClass(String stateClass) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}

		/** A copy with {@code supplier} changed. */
		public Document withSupplier(String supplier) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}

		/** A copy with {@code left} changed. */
		public Document withLeft(String left) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}

		/** A copy with {@code uploadedBy} changed. */
		public Document withUploadedBy(String uploadedBy) {
			return new Document(name, type, expires, expiresClass, state, stateClass, supplier, left, uploadedBy);
		}
	}

	/** An audit, on its supplier's history or on the audits agenda. */
	public record Audit(
			String when, // on the supplier's timeline
			String note,
			String datetime,
			String day,
			String sub, // weekday when upcoming, month when completed
			String supplier,
			String kind,
			String place, // or empty
			String auditor,
			String status,
			String statusClass) {

		/** A copy with {@code when} changed. */
		public Audit withWhen(String when) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code note} changed. */
		public Audit withNote(String note) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code datetime} changed. */
		public Audit withDatetime(String datetime) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code day} changed. */
		public Audit withDay(String day) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code sub} changed. */
		public Audit withSub(String sub) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code supplier} changed. */
		public Audit withSupplier(String supplier) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code kind} changed. */
		public Audit withKind(String kind) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code place} changed. */
		public Audit withPlace(String place) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code auditor} changed. */
		public Audit withAuditor(String auditor) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code status} changed. */
		public Audit withStatus(String status) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}

		/** A copy with {@code statusClass} changed. */
		public Audit withStatusClass(String statusClass) {
			return new Audit(when, note, datetime, day, sub, supplier, kind, place, auditor, status, statusClass);
		}
	}

	/** A month on the audits agenda, or the overdue group above them. */
	public record AuditMonth(
			String label, // a month, or Overdue
			String count,
			boolean late, // the overdue group
			List<Audit> items) {

		/** A copy with {@code label} changed. */
		public AuditMonth withLabel(String label) {
			return new AuditMonth(label, count, late, items);
		}

		/** A copy with {@code count} changed. */
		public AuditMonth withCount(String count) {
			return new AuditMonth(label, count, late, items);
		}

		/** A copy with {@code late} changed. */
		public AuditMonth withLate(boolean late) {
			return new AuditMonth(label, count, late, items);
		}

		/** A copy with {@code items} changed. */
		public AuditMonth withItems(List<Audit> items) {
			return new AuditMonth(label, count, late, items);
		}
	}

	/** A purchase order linked to the supplier. */
	public record Order(
			String ref,
			String amount) {

		/** A copy with {@code ref} changed. */
		public Order withRef(String ref) {
			return new Order(ref, amount);
		}

		/** A copy with {@code amount} changed. */
		public Order withAmount(String amount) {
			return new Order(ref, amount);
		}
	}

	/** Somebody on the team, or somebody invited to it. */
	public record Person(
			String initials,
			String name, // empty until they sign up
			String email,
			String role,
			String access,
			String lastActive,
			String state,
			String stateClass,
			String id, // what the row's action button posts
			boolean you, // the signed-in person
			boolean invited,
			boolean deactivated) {

		/** A copy with {@code initials} changed. */
		public Person withInitials(String initials) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code name} changed. */
		public Person withName(String name) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code email} changed. */
		public Person withEmail(String email) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code role} changed. */
		public Person withRole(String role) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code access} changed. */
		public Person withAccess(String access) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code lastActive} changed. */
		public Person withLastActive(String lastActive) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code state} changed. */
		public Person withState(String state) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code stateClass} changed. */
		public Person withStateClass(String stateClass) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code id} changed. */
		public Person withId(String id) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code you} changed. */
		public Person withYou(boolean you) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code invited} changed. */
		public Person withInvited(boolean invited) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}

		/** A copy with {@code deactivated} changed. */
		public Person withDeactivated(boolean deactivated) {
			return new Person(initials, name, email, role, access, lastActive, state, stateClass, id, you, invited, deactivated);
		}
	}

	/** The supplier form, as the new, rejected and edit pages fill it in. */
	public record SupplierForm(
			String summary, // the sentence above the links to bad fields, or empty
			List<Problem> problems, // one link per bad field, in page order
			Field name,
			Field legalEntity,
			Options region,
			Field taxId,
			Field contactName,
			Field contactEmail,
			Field contactPhone,
			Options categories,
			Field annualSpend,
			Field notes) {

		/** A copy with {@code summary} changed. */
		public SupplierForm withSummary(String summary) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code problems} changed. */
		public SupplierForm withProblems(List<Problem> problems) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code name} changed. */
		public SupplierForm withName(Field name) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code legalEntity} changed. */
		public SupplierForm withLegalEntity(Field legalEntity) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code region} changed. */
		public SupplierForm withRegion(Options region) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code taxId} changed. */
		public SupplierForm withTaxId(Field taxId) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code contactName} changed. */
		public SupplierForm withContactName(Field contactName) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code contactEmail} changed. */
		public SupplierForm withContactEmail(Field contactEmail) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code contactPhone} changed. */
		public SupplierForm withContactPhone(Field contactPhone) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code categories} changed. */
		public SupplierForm withCategories(Options categories) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code annualSpend} changed. */
		public SupplierForm withAnnualSpend(Field annualSpend) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
		}

		/** A copy with {@code notes} changed. */
		public SupplierForm withNotes(Field notes) {
			return new SupplierForm(summary, problems, name, legalEntity, region, taxId, contactName, contactEmail, contactPhone, categories, annualSpend, notes);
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

	/** A set of choices: a select's options, or a group of checkboxes. */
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

	/** One choice in a set. */
	public record Option(
			String value,
			String label,
			boolean chosen) { // selected or ticked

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

	/** A link from the form's summary to a field that needs correcting. */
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

	public static VeriportModel sample() {
		return new VeriportModel(
				// suppliers
				List.of(
						new Supplier("Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
								"lianhua.chen@zhongshan-precision.com.cn", "APAC", "24", "71.8",
								"risk-mid", "$4,182,900", "12 Aug 2026", "Active", "badge-active",
								true, false, SupplierDetail.NONE),
						new Supplier("Halvorsen Marine AS", "sindre.halvorsen@halvorsenmarine.no",
								"EMEA", "9", "88.2", "risk-high", "$612,400", "3 Mar 2026",
								"Suspended", "badge-suspended", false, false, SupplierDetail.NONE),
						new Supplier("Northgate Industrial Supply",
								"margarethe.van-der-linden@northgate-industrial-supply.co.uk",
								"EMEA", "17", "44.1", "risk-low", "$1,905,250", "28 Jul 2026",
								"Active", "badge-active", true, false, SupplierDetail.NONE),
						new Supplier("Kestrel Fasteners Ltd", "operations@kestrelfasteners.co.uk",
								"EMEA", "6", "39.5", "risk-low", "$284,000", "19 Jun 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Ibarra Tooling S.A. de C.V.",
								"rodrigo.ibarra@ibarratooling.mx", "LATAM", "11", "57.0",
								"risk-mid", "$733,180", "5 May 2026", "Under review",
								"badge-review", false, false, SupplierDetail.NONE),
						new Supplier("Ridgeway Polymer Group", "dana.whitfield@ridgewaypolymer.com",
								"NA", "21", "62.4", "risk-mid", "$2,461,700", "30 Aug 2026",
								"Active", "badge-active", true, false, SupplierDetail.NONE),
						new Supplier("Sakamoto Denki K.K.", "yuki.sakamoto@sakamoto-denki.jp",
								"APAC", "3", "91.6", "risk-high", "$98,600", "14 Jan 2026",
								"Invited", "", false, false, SupplierDetail.NONE),
						new Supplier("Vlissingen Coatings B.V.",
								"bram.dejong@vlissingencoatings.nl", "EMEA", "14", "48.9",
								"risk-low", "$1,120,340", "21 Aug 2026", "Active", "badge-active",
								false, false, SupplierDetail.NONE)),
				// filtered
				List.of(
						new Supplier("Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
								"lianhua.chen@zhongshan-precision.com.cn", "APAC", "24", "71.8",
								"risk-mid", "$4,182,900", "12 Aug 2026", "Active", "badge-active",
								false, false, SupplierDetail.NONE),
						new Supplier("Halvorsen Marine AS", "sindre.halvorsen@halvorsenmarine.no",
								"EMEA", "9", "88.2", "risk-high", "$612,400", "3 Mar 2026",
								"Suspended", "badge-suspended", false, false, SupplierDetail.NONE),
						new Supplier("Northgate Industrial Supply",
								"margarethe.van-der-linden@northgate-industrial-supply.co.uk",
								"EMEA", "17", "44.1", "risk-low", "$1,905,250", "28 Jul 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Kestrel Fasteners Ltd", "operations@kestrelfasteners.co.uk",
								"EMEA", "6", "39.5", "risk-low", "$284,000", "19 Jun 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Ibarra Tooling S.A. de C.V.",
								"rodrigo.ibarra@ibarratooling.mx", "LATAM", "11", "57.0",
								"risk-mid", "$733,180", "5 May 2026", "Under review",
								"badge-review", false, false, SupplierDetail.NONE)),
				// noSuppliers
				List.of(),
				// selected
				new Supplier(
						"Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
						"lianhua.chen@zhongshan-precision.com.cn",
						"APAC",
						"24",
						"71.8",
						"risk-mid",
						"$4,182,900",
						"12 Aug 2026",
						"Active",
						"badge-active",
						true,
						false,
						new SupplierDetail("SUP-00412", "Zhongshan Precision Components & Tooling",
								"14 March 2021", "Lianhua Chen", "Quality manager",
								"APAC · Guangdong, China", "Priya Ramanathan", "12 Feb 2027", "72",
								"7", "4", "3", "3", "$1,618,650")),
				// stats
				List.of(
						new Stat("Active suppliers", "1,284", "+41 this quarter", "delta-up"),
						new Stat("Documents awaiting review", "47", "9 over the 5-day target",
								"delta-warn"),
						new Stat("Certificates expiring in 30 days", "112", "Across 68 suppliers",
								"delta-flat"),
						new Stat("Mean risk score", "62.4", "Down 3.1 since June", "delta-up")),
				// activity
				List.of(
						new Activity("Priya Ramanathan", "approved 3 documents for",
								"2026-09-03T09:42", "Today 09:42", "",
								"Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd."),
						new Activity("Marcus Oyelaran", "suspended Halvorsen Marine AS",
								"2026-09-02T16:20", "Yesterday 16:20", "", ""),
						new Activity("", "ISO 9001 certificate expired for Kestrel Fasteners Ltd",
								"2026-09-02T07:00", "2 Sep 2026 · 07:00", "", ""),
						new Activity("", "was invited as Reviewer", "2026-09-01T11:08",
								"1 Sep 2026 · 11:08",
								"margarethe.van-der-linden@northgate-industrial-supply.co.uk", ""),
						new Activity("Dana Whitfield", "uploaded an insurance certificate",
								"2026-08-31T15:47", "31 Aug 2026 · 15:47", "", "")),
				// documents
				List.of(
						new Document("ISO 9001-2015 Quality Management Certificate (Guangdong renewal, rev. C).pdf",
								"Quality", "14 Nov 2026", "", "Verified", "badge-verified", "", "",
								""),
						new Document("Employers liability insurance 2026-27.pdf", "Insurance",
								"28 Sep 2026", "risk-mid", "Expiring", "badge-expiring", "", "", ""),
						new Document("Conflict minerals declaration (CMRT 6.31).xlsx", "Ethics",
								"31 Dec 2026", "", "In review", "badge-info", "", "", ""),
						new Document("ISO 14001 environmental certificate.pdf", "Environment",
								"2 Aug 2026", "risk-high", "Expired", "badge-expired", "", "", "")),
				// audits
				List.of(
						new Audit("12 Aug 2026",
								"On-site audit passed with two minor findings, both closed 26 Aug.",
								"", "", "", "", "", "", "", "", ""),
						new Audit("4 Feb 2026",
								"Desk audit passed. Tooling calibration records requested and supplied.",
								"", "", "", "", "", "", "", "", ""),
						new Audit("19 Aug 2025", "On-site audit passed.", "", "", "", "", "", "",
								"", "", "")),
				// orders
				List.of(
						new Order("PO-2026-4471", "$318,400"),
						new Order("PO-2026-4402", "$1,204,000"),
						new Order("PO-2026-4388", "$96,250")),
				// brand
				"Veriport",
				// brandMark
				"V",
				// userName
				"Priya Ramanathan",
				// userRole
				"Compliance lead",
				// userInitials
				"PR",
				// recordCount
				"412 records",
				// pageRange
				"1–8 of 412",
				// emptyRegister
				"No suppliers on the register yet",
				// noResults
				"No suppliers match these three filters",
				// role
				"Reviewer",
				// lockedEmail
				"marcus.oyelaran@ridgewaypolymer.com",
				// sentTo
				"margarethe.van-der-linden@northgate-industrial-supply.co.uk",
				// secondsLeft
				"22 seconds",
				// issuedAt
				"2 September 2026 at 16:44",
				// userEmail
				"priya.ramanathan@ridgewaypolymer.com",
				// documentsDue
				"47",
				// noDocumentsDue
				"",
				// unselected
				List.of(
						new Supplier("Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
								"lianhua.chen@zhongshan-precision.com.cn", "APAC", "24", "71.8",
								"risk-mid", "$4,182,900", "12 Aug 2026", "Active", "badge-active",
								false, false, SupplierDetail.NONE),
						new Supplier("Halvorsen Marine AS", "sindre.halvorsen@halvorsenmarine.no",
								"EMEA", "9", "88.2", "risk-high", "$612,400", "3 Mar 2026",
								"Suspended", "badge-suspended", false, false, SupplierDetail.NONE),
						new Supplier("Northgate Industrial Supply",
								"margarethe.van-der-linden@northgate-industrial-supply.co.uk",
								"EMEA", "17", "44.1", "risk-low", "$1,905,250", "28 Jul 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Kestrel Fasteners Ltd", "operations@kestrelfasteners.co.uk",
								"EMEA", "6", "39.5", "risk-low", "$284,000", "19 Jun 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Ibarra Tooling S.A. de C.V.",
								"rodrigo.ibarra@ibarratooling.mx", "LATAM", "11", "57.0",
								"risk-mid", "$733,180", "5 May 2026", "Under review",
								"badge-review", false, false, SupplierDetail.NONE),
						new Supplier("Ridgeway Polymer Group", "dana.whitfield@ridgewaypolymer.com",
								"NA", "21", "62.4", "risk-mid", "$2,461,700", "30 Aug 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Sakamoto Denki K.K.", "yuki.sakamoto@sakamoto-denki.jp",
								"APAC", "3", "91.6", "risk-high", "$98,600", "14 Jan 2026",
								"Invited", "", false, false, SupplierDetail.NONE),
						new Supplier("Vlissingen Coatings B.V.",
								"bram.dejong@vlissingencoatings.nl", "EMEA", "14", "48.9",
								"risk-low", "$1,120,340", "21 Aug 2026", "Active", "badge-active",
								false, false, SupplierDetail.NONE)),
				// justAdded
				new Supplier(
						"Kestrel Fasteners Ltd",
						"siobhan.oreilly+suppliers@kestrelfasteners.co.uk",
						"EMEA",
						"0",
						"39.5",
						"risk-low",
						"$284,000",
						"None yet",
						"Invited",
						"",
						false,
						true,
						new SupplierDetail("", "", "", "Siobhán O'Reilly", "", "", "", "", "", "",
								"", "", "", "")),
				// afterAdd
				List.of(
						new Supplier("Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
								"lianhua.chen@zhongshan-precision.com.cn", "APAC", "24", "71.8",
								"risk-mid", "$4,182,900", "12 Aug 2026", "Active", "badge-active",
								false, false, SupplierDetail.NONE),
						new Supplier("Halvorsen Marine AS", "sindre.halvorsen@halvorsenmarine.no",
								"EMEA", "9", "88.2", "risk-high", "$612,400", "3 Mar 2026",
								"Suspended", "badge-suspended", false, false, SupplierDetail.NONE),
						new Supplier("Northgate Industrial Supply",
								"margarethe.van-der-linden@northgate-industrial-supply.co.uk",
								"EMEA", "17", "44.1", "risk-low", "$1,905,250", "28 Jul 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Kestrel Fasteners Ltd",
								"siobhan.oreilly+suppliers@kestrelfasteners.co.uk", "EMEA", "0",
								"39.5", "risk-low", "$284,000", "None yet", "Invited", "", false,
								true, SupplierDetail.NONE),
						new Supplier("Ibarra Tooling S.A. de C.V.",
								"rodrigo.ibarra@ibarratooling.mx", "LATAM", "11", "57.0",
								"risk-mid", "$733,180", "5 May 2026", "Under review",
								"badge-review", false, false, SupplierDetail.NONE),
						new Supplier("Ridgeway Polymer Group", "dana.whitfield@ridgewaypolymer.com",
								"NA", "21", "62.4", "risk-mid", "$2,461,700", "30 Aug 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Sakamoto Denki K.K.", "yuki.sakamoto@sakamoto-denki.jp",
								"APAC", "3", "91.6", "risk-high", "$98,600", "14 Jan 2026",
								"Invited", "", false, false, SupplierDetail.NONE),
						new Supplier("Vlissingen Coatings B.V.",
								"bram.dejong@vlissingencoatings.nl", "EMEA", "14", "48.9",
								"risk-low", "$1,120,340", "21 Aug 2026", "Active", "badge-active",
								false, false, SupplierDetail.NONE)),
				// justDeleted
				new Supplier(
						"Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
						"lianhua.chen@zhongshan-precision.com.cn",
						"APAC",
						"24",
						"71.8",
						"risk-mid",
						"$4,182,900",
						"12 Aug 2026",
						"Active",
						"badge-active",
						true,
						false,
						new SupplierDetail("SUP-00412", "Zhongshan Precision Components & Tooling",
								"14 March 2021", "Lianhua Chen", "Quality manager",
								"APAC · Guangdong, China", "Priya Ramanathan", "12 Feb 2027", "72",
								"7", "4", "3", "3", "$1,618,650")),
				// afterDelete
				List.of(
						new Supplier("Halvorsen Marine AS", "sindre.halvorsen@halvorsenmarine.no",
								"EMEA", "9", "88.2", "risk-high", "$612,400", "3 Mar 2026",
								"Suspended", "badge-suspended", false, false, SupplierDetail.NONE),
						new Supplier("Northgate Industrial Supply",
								"margarethe.van-der-linden@northgate-industrial-supply.co.uk",
								"EMEA", "17", "44.1", "risk-low", "$1,905,250", "28 Jul 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Kestrel Fasteners Ltd", "operations@kestrelfasteners.co.uk",
								"EMEA", "6", "39.5", "risk-low", "$284,000", "19 Jun 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Ibarra Tooling S.A. de C.V.",
								"rodrigo.ibarra@ibarratooling.mx", "LATAM", "11", "57.0",
								"risk-mid", "$733,180", "5 May 2026", "Under review",
								"badge-review", false, false, SupplierDetail.NONE),
						new Supplier("Ridgeway Polymer Group", "dana.whitfield@ridgewaypolymer.com",
								"NA", "21", "62.4", "risk-mid", "$2,461,700", "30 Aug 2026",
								"Active", "badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Tallinn Cable Works OÜ", "kadri.tamm@tallinncable.ee", "EMEA",
								"12", "36.2", "risk-low", "$527,900", "16 Jul 2026", "Active",
								"badge-active", false, false, SupplierDetail.NONE),
						new Supplier("Sakamoto Denki K.K.", "yuki.sakamoto@sakamoto-denki.jp",
								"APAC", "3", "91.6", "risk-high", "$98,600", "14 Jan 2026",
								"Invited", "", false, false, SupplierDetail.NONE),
						new Supplier("Vlissingen Coatings B.V.",
								"bram.dejong@vlissingencoatings.nl", "EMEA", "14", "48.9",
								"risk-low", "$1,120,340", "21 Aug 2026", "Active", "badge-active",
								false, false, SupplierDetail.NONE)),
				// afterDeleteCount
				"411 records",
				// afterDeleteRange
				"1–8 of 411",
				// newForm
				new SupplierForm(
						"",
						List.of(),
						new Field("", ""),
						new Field("", ""),
						new Options(
								List.of(
										new Option("", "Choose a region", true),
										new Option("emea", "EMEA", false),
										new Option("apac", "APAC", false),
										new Option("na", "North America", false),
										new Option("latam", "LATAM", false)),
								""),
						new Field("", ""),
						new Field("", ""),
						new Field("", ""),
						new Field("", ""),
						new Options(
								List.of(
										new Option("fasteners", "Fasteners", false),
										new Option("machined", "Machined parts", false),
										new Option("tooling", "Tooling", false),
										new Option("polymers", "Polymers", false),
										new Option("coatings", "Coatings", false),
										new Option("electronics", "Electronics", false),
										new Option("marine", "Marine equipment", false),
										new Option("logistics", "Logistics", false)),
								""),
						new Field("", ""),
						new Field("", "")),
				// rejectedForm
				new SupplierForm(
						"Three fields below need correcting:",
						List.of(
								new Problem("s-vat", "VAT or tax ID"),
								new Problem("s-cat-fasteners", "Categories"),
								new Problem("s-spend", "Annual spend")),
						new Field("Kestrel Fasteners Ltd", ""),
						new Field("Kestrel Fasteners & Precision Engineering (West Midlands) Ltd",
								""),
						new Options(
								List.of(
										new Option("", "Choose a region", false),
										new Option("emea", "EMEA", true),
										new Option("apac", "APAC", false),
										new Option("na", "North America", false),
										new Option("latam", "LATAM", false)),
								""),
						new Field("",
								"An EMEA supplier needs a VAT number. Add it, or change the region if this supplier is registered outside EMEA."),
						new Field("Siobhán O'Reilly", ""),
						new Field("siobhan.oreilly+suppliers@kestrelfasteners.co.uk", ""),
						new Field("+44 121 496 0732 ext. 214", ""),
						new Options(
								List.of(
										new Option("fasteners", "Fasteners", false),
										new Option("machined", "Machined parts", false),
										new Option("tooling", "Tooling", false),
										new Option("polymers", "Polymers", false),
										new Option("coatings", "Coatings", false),
										new Option("electronics", "Electronics", false),
										new Option("marine", "Marine equipment", false),
										new Option("logistics", "Logistics", false)),
								"Choose at least one. Without a category, Veriport cannot tell which documents to ask for."),
						new Field("£284k",
								"Enter whole US dollars as a number, for example 284,000. No currency signs or letters."),
						new Field("Replaces Hollins Bolt & Nut for M6 to M12 stainless fasteners on the Sheffield line from October. Siobhán is the day-to-day contact, but purchase orders go to their shared inbox at orders@kestrelfasteners.co.uk, not to her.\n\nTheir ISO 9001 certificate is being reissued after a change of registrar. Until the new one arrives, accept goods only with a certificate of conformity for each batch, and quarantine anything that comes without one.\n\nPayment terms are 45 days, agreed by Marcus Oyelaran on 18 August. Do not raise the credit limit above $300,000 without a second approver, even though the settings threshold is higher. Their finance contact asked for remittance advice by email, not post.",
								"")),
				// editForm
				new SupplierForm(
						"",
						List.of(),
						new Field("Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
								""),
						new Field("中山精密零部件及工装（广东）有限公司", ""),
						new Options(
								List.of(
										new Option("", "Choose a region", false),
										new Option("emea", "EMEA", false),
										new Option("apac", "APAC", true),
										new Option("na", "North America", false),
										new Option("latam", "LATAM", false)),
								""),
						new Field("91442000MA4W3KXY7N", ""),
						new Field("Lianhua Chen", ""),
						new Field("lianhua.chen@zhongshan-precision.com.cn", ""),
						new Field("+86 760 8822 3190 ext. 4102", ""),
						new Options(
								List.of(
										new Option("fasteners", "Fasteners", false),
										new Option("machined", "Machined parts", true),
										new Option("tooling", "Tooling", true),
										new Option("polymers", "Polymers", false),
										new Option("coatings", "Coatings", false),
										new Option("electronics", "Electronics", false),
										new Option("marine", "Marine equipment", false),
										new Option("logistics", "Logistics", false)),
								""),
						new Field("4,182,900", ""),
						new Field("Quality manager Lianhua Chen signs off every certificate. Tooling calibration records were requested at the February desk audit and arrive quarterly. Purchase orders above $1,000,000 need Priya Ramanathan's approval.",
								"")),
				// lastSaved
				"12 Aug 2026 at 16:40 by Marcus Oyelaran",
				// dueDocuments
				List.of(
						new Document("Public liability certificate (Aviva, policy 24-88104-PL).pdf",
								"Insurance", "6 Sep 2026", "risk-high", "Expiring",
								"badge-expiring", "Halvorsen Marine AS", "3 days",
								"Marcus Oyelaran"),
						new Document("REACH SVHC declaration, Q3 2026.pdf", "Environment",
								"9 Sep 2026", "risk-high", "In review", "badge-info",
								"Vlissingen Coatings B.V.", "6 days",
								"bram.dejong@vlissingencoatings.nl"),
						new Document("ISO 9001-2015 certificate, renewal.pdf", "Quality",
								"12 Sep 2026", "risk-mid", "Expiring", "badge-expiring",
								"Ibarra Tooling S.A. de C.V.", "9 days",
								"rodrigo.ibarra@ibarratooling.mx"),
						new Document("Conflict minerals reporting template (CMRT 6.31), 2026 submission signed by the managing director.xlsx",
								"Ethics", "17 Sep 2026", "risk-mid", "In review", "badge-info",
								"Northgate Industrial Supply", "14 days",
								"margarethe.van-der-linden@northgate-industrial-supply.co.uk"),
						new Document("Product liability insurance 2025-26.pdf", "Insurance",
								"21 Sep 2026", "risk-mid", "Expiring", "badge-expiring",
								"Ridgeway Polymer Group", "18 days",
								"dana.whitfield@ridgewaypolymer.com"),
						new Document("Employers liability insurance 2026-27.pdf", "Insurance",
								"28 Sep 2026", "risk-mid", "Expiring", "badge-expiring",
								"Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
								"25 days", "Priya Ramanathan"),
						new Document("Anti-bribery policy statement.pdf", "Ethics", "30 Sep 2026",
								"risk-mid", "Expiring", "badge-expiring", "Sakamoto Denki K.K.",
								"27 days", "yuki.sakamoto@sakamoto-denki.jp"),
						new Document("Torque tool calibration certificates.pdf", "Quality",
								"2 Oct 2026", "risk-mid", "In review", "badge-info",
								"Ibarra Tooling S.A. de C.V.", "29 days",
								"Tomás Ferreira-Gallagher")),
				// documentsInReview
				"38",
				// documentsExpired
				"12",
				// documentsOnFile
				"1,906",
				// dueRange
				"1–8 of 47",
				// auditsSummary
				"8 upcoming · 1 overdue",
				// upcoming
				List.of(
						new AuditMonth(
								"Overdue",
								"1 audit",
								true,
								List.of(
										new Audit("",
												"Due 14 July. The supplier has not confirmed a date and its risk score is 91.6.",
												"2026-07-14", "14", "Jul", "Sakamoto Denki K.K.",
												"Annual re-audit, desk", "", "Kenji Watanabe",
												"Overdue", "badge-expired"))),
						new AuditMonth(
								"September 2026",
								"3 audits",
								false,
								List.of(
										new Audit("", "", "2026-09-08", "8", "Tue",
												"Halvorsen Marine AS",
												"Reinstatement audit, on-site", "Ålesund, Norway",
												"Marcus Oyelaran", "Confirmed", ""),
										new Audit("", "", "2026-09-16", "16", "Wed",
												"Kestrel Fasteners Ltd", "First audit, on-site",
												"Birmingham, UK", "Priya Ramanathan",
												"Awaiting supplier", "badge-review"),
										new Audit("", "", "2026-09-21", "21", "Mon",
												"Vlissingen Coatings B.V.",
												"Findings follow-up, desk", "",
												"Tomás Ferreira-Gallagher", "Confirmed", ""))),
						new AuditMonth(
								"October 2026",
								"2 audits",
								false,
								List.of(
										new Audit("", "", "2026-10-06", "6", "Tue",
												"Ibarra Tooling S.A. de C.V.",
												"Findings follow-up, on-site", "Monterrey, Mexico",
												"Tomás Ferreira-Gallagher", "Confirmed", ""),
										new Audit("", "", "2026-10-22", "22", "Thu",
												"Tallinn Cable Works OÜ", "Annual audit, on-site",
												"Tallinn, Estonia", "Marcus Oyelaran",
												"Awaiting supplier", "badge-review"))),
						new AuditMonth(
								"November 2026",
								"1 audit",
								false,
								List.of(
										new Audit("", "", "2026-11-19", "19", "Thu",
												"Northgate Industrial Supply",
												"Six-month review, desk", "", "Priya Ramanathan",
												"Confirmed", ""))),
						new AuditMonth(
								"February 2027",
								"1 audit",
								false,
								List.of(
										new Audit("", "", "2027-02-12", "12", "Fri",
												"Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
												"Annual audit, on-site", "Zhongshan, Guangdong",
												"Kenji Watanabe", "Awaiting supplier",
												"badge-review")))),
				// completed
				List.of(
						new Audit("", "No findings.", "2026-08-30", "30", "Aug",
								"Ridgeway Polymer Group", "On-site", "", "Priya Ramanathan",
								"Passed", "badge-verified"),
						new Audit("", "Three minor findings, due 21 September.", "2026-08-21", "21",
								"Aug", "Vlissingen Coatings B.V.", "Desk", "",
								"Tomás Ferreira-Gallagher", "Findings open", "badge-review"),
						new Audit("", "Two minor findings, both closed 26 August.", "2026-08-12",
								"12", "Aug",
								"Zhongshan Precision Components & Tooling (Guangdong) Co., Ltd.",
								"On-site", "", "Kenji Watanabe", "Passed", "badge-verified"),
						new Audit("", "No findings.", "2026-07-28", "28", "Jul",
								"Northgate Industrial Supply", "On-site", "", "Marcus Oyelaran",
								"Passed", "badge-verified"),
						new Audit("",
								"One major finding: tooling traceability. Follow-up booked for 6 October.",
								"2026-05-05", "5", "May", "Ibarra Tooling S.A. de C.V.", "On-site",
								"", "Tomás Ferreira-Gallagher", "Findings open", "badge-review"),
						new Audit("",
								"Hull coating certificates could not be traced. Corrective actions were not delivered, so the supplier was suspended on 2 September.",
								"2026-03-03", "3", "Mar", "Halvorsen Marine AS", "On-site", "",
								"Marcus Oyelaran", "Failed", "badge-expired")),
				// teamSummary
				"8 people · 2 invited",
				// team
				List.of(
						new Person("PR", "Priya Ramanathan", "priya.ramanathan@ridgewaypolymer.com",
								"Compliance lead", "All regions", "Today 09:42", "Active",
								"badge-active", "", true, false, false),
						new Person("MO", "Marcus Oyelaran", "marcus.oyelaran@ridgewaypolymer.com",
								"Admin", "All regions", "Yesterday 16:20", "Active", "badge-active",
								"", false, false, false),
						new Person("TF", "Tomás Ferreira-Gallagher",
								"tomas.ferreira-gallagher@ridgewaypolymer.com", "Reviewer",
								"EMEA, LATAM", "2 Sep 2026", "Active", "badge-active", "", false,
								false, false),
						new Person("KW", "Kenji Watanabe", "kenji.watanabe@ridgewaypolymer.com",
								"Reviewer", "APAC", "1 Sep 2026", "Active", "badge-active", "",
								false, false, false),
						new Person("AW", "Aiyana Whitehorse",
								"aiyana.whitehorse@ridgewaypolymer.com", "Viewer", "North America",
								"21 Aug 2026", "Active", "badge-active", "", false, false, false),
						new Person("M", "",
								"margarethe.van-der-linden@northgate-industrial-supply.co.uk",
								"Reviewer", "1 supplier", "Invited 1 Sep", "Invited", "", "u_2291",
								false, true, false),
						new Person("H", "", "h.lindqvist@ridgewaypolymer.com", "Viewer", "EMEA",
								"Expired 24 Aug", "Invited", "", "u_2248", false, true, false),
						new Person("OA", "Olusegun Adebayo-Clarke",
								"olusegun.adebayo-clarke@ridgewaypolymer.com", "Reviewer", "APAC",
								"12 Jun 2026", "Deactivated", "badge-suspended", "u_1870", false,
								false, true)),
				// inviteRegions
				List.of(
						new Option("emea", "EMEA", true),
						new Option("apac", "APAC", false),
						new Option("na", "North America", false),
						new Option("latam", "LATAM", false)),
				// passwordChanged
				"14 May 2026",
				// signedInSince
				"3 Sep 2026 at 08:52");
	}

	/** The same values as a Map, which is what FreeMarker and Thymeleaf read. */
	public Map<String, Object> asMap() {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("suppliers", suppliers.stream().map(VeriportModel::supplierMap).toList());
		m.put("filtered", filtered.stream().map(VeriportModel::supplierMap).toList());
		m.put("noSuppliers", noSuppliers.stream().map(VeriportModel::supplierMap).toList());
		m.put("selected", supplierMap(selected));
		m.put("stats", stats.stream().map(VeriportModel::statMap).toList());
		m.put("activity", activity.stream().map(VeriportModel::activityMap).toList());
		m.put("documents", documents.stream().map(VeriportModel::documentMap).toList());
		m.put("audits", audits.stream().map(VeriportModel::auditMap).toList());
		m.put("orders", orders.stream().map(VeriportModel::orderMap).toList());
		m.put("brand", brand);
		m.put("brandMark", brandMark);
		m.put("userName", userName);
		m.put("userRole", userRole);
		m.put("userInitials", userInitials);
		m.put("recordCount", recordCount);
		m.put("pageRange", pageRange);
		m.put("emptyRegister", emptyRegister);
		m.put("noResults", noResults);
		m.put("role", role);
		m.put("lockedEmail", lockedEmail);
		m.put("sentTo", sentTo);
		m.put("secondsLeft", secondsLeft);
		m.put("issuedAt", issuedAt);
		m.put("userEmail", userEmail);
		m.put("documentsDue", documentsDue);
		m.put("noDocumentsDue", noDocumentsDue);
		m.put("unselected", unselected.stream().map(VeriportModel::supplierMap).toList());
		m.put("justAdded", supplierMap(justAdded));
		m.put("afterAdd", afterAdd.stream().map(VeriportModel::supplierMap).toList());
		m.put("justDeleted", supplierMap(justDeleted));
		m.put("afterDelete", afterDelete.stream().map(VeriportModel::supplierMap).toList());
		m.put("afterDeleteCount", afterDeleteCount);
		m.put("afterDeleteRange", afterDeleteRange);
		m.put("newForm", supplierFormMap(newForm));
		m.put("rejectedForm", supplierFormMap(rejectedForm));
		m.put("editForm", supplierFormMap(editForm));
		m.put("lastSaved", lastSaved);
		m.put("dueDocuments", dueDocuments.stream().map(VeriportModel::documentMap).toList());
		m.put("documentsInReview", documentsInReview);
		m.put("documentsExpired", documentsExpired);
		m.put("documentsOnFile", documentsOnFile);
		m.put("dueRange", dueRange);
		m.put("auditsSummary", auditsSummary);
		m.put("upcoming", upcoming.stream().map(VeriportModel::auditMonthMap).toList());
		m.put("completed", completed.stream().map(VeriportModel::auditMap).toList());
		m.put("teamSummary", teamSummary);
		m.put("team", team.stream().map(VeriportModel::personMap).toList());
		m.put("inviteRegions", inviteRegions.stream().map(VeriportModel::optionMap).toList());
		m.put("passwordChanged", passwordChanged);
		m.put("signedInSince", signedInSince);
		return m;
	}

	/**
	 * A copy of {@code base} to change one field at a time. Start from {@code sample()}, or
	 * from a model you built for another page, set the fields the page you are serving reads,
	 * and call {@code build()}. {@code frameworks/PAGES.md} says which fields each page reads.
	 * Every field you do not set keeps its value, so nothing is ever null.
	 */
	public static Builder from(VeriportModel base) {
		return new Builder(base);
	}

	/** Changes a VeriportModel one field at a time. {@link #from} makes one. */
	public static final class Builder {

		private List<Supplier> suppliers;
		private List<Supplier> filtered;
		private List<Supplier> noSuppliers;
		private Supplier selected;
		private List<Stat> stats;
		private List<Activity> activity;
		private List<Document> documents;
		private List<Audit> audits;
		private List<Order> orders;
		private String brand;
		private String brandMark;
		private String userName;
		private String userRole;
		private String userInitials;
		private String recordCount;
		private String pageRange;
		private String emptyRegister;
		private String noResults;
		private String role;
		private String lockedEmail;
		private String sentTo;
		private String secondsLeft;
		private String issuedAt;
		private String userEmail;
		private String documentsDue;
		private String noDocumentsDue;
		private List<Supplier> unselected;
		private Supplier justAdded;
		private List<Supplier> afterAdd;
		private Supplier justDeleted;
		private List<Supplier> afterDelete;
		private String afterDeleteCount;
		private String afterDeleteRange;
		private SupplierForm newForm;
		private SupplierForm rejectedForm;
		private SupplierForm editForm;
		private String lastSaved;
		private List<Document> dueDocuments;
		private String documentsInReview;
		private String documentsExpired;
		private String documentsOnFile;
		private String dueRange;
		private String auditsSummary;
		private List<AuditMonth> upcoming;
		private List<Audit> completed;
		private String teamSummary;
		private List<Person> team;
		private List<Option> inviteRegions;
		private String passwordChanged;
		private String signedInSince;

		private Builder(VeriportModel base) {
			this.suppliers = base.suppliers();
			this.filtered = base.filtered();
			this.noSuppliers = base.noSuppliers();
			this.selected = base.selected();
			this.stats = base.stats();
			this.activity = base.activity();
			this.documents = base.documents();
			this.audits = base.audits();
			this.orders = base.orders();
			this.brand = base.brand();
			this.brandMark = base.brandMark();
			this.userName = base.userName();
			this.userRole = base.userRole();
			this.userInitials = base.userInitials();
			this.recordCount = base.recordCount();
			this.pageRange = base.pageRange();
			this.emptyRegister = base.emptyRegister();
			this.noResults = base.noResults();
			this.role = base.role();
			this.lockedEmail = base.lockedEmail();
			this.sentTo = base.sentTo();
			this.secondsLeft = base.secondsLeft();
			this.issuedAt = base.issuedAt();
			this.userEmail = base.userEmail();
			this.documentsDue = base.documentsDue();
			this.noDocumentsDue = base.noDocumentsDue();
			this.unselected = base.unselected();
			this.justAdded = base.justAdded();
			this.afterAdd = base.afterAdd();
			this.justDeleted = base.justDeleted();
			this.afterDelete = base.afterDelete();
			this.afterDeleteCount = base.afterDeleteCount();
			this.afterDeleteRange = base.afterDeleteRange();
			this.newForm = base.newForm();
			this.rejectedForm = base.rejectedForm();
			this.editForm = base.editForm();
			this.lastSaved = base.lastSaved();
			this.dueDocuments = base.dueDocuments();
			this.documentsInReview = base.documentsInReview();
			this.documentsExpired = base.documentsExpired();
			this.documentsOnFile = base.documentsOnFile();
			this.dueRange = base.dueRange();
			this.auditsSummary = base.auditsSummary();
			this.upcoming = base.upcoming();
			this.completed = base.completed();
			this.teamSummary = base.teamSummary();
			this.team = base.team();
			this.inviteRegions = base.inviteRegions();
			this.passwordChanged = base.passwordChanged();
			this.signedInSince = base.signedInSince();
		}

		/** suppliers, three of them ticked */
		public Builder suppliers(List<Supplier> suppliers) {
			this.suppliers = suppliers;
			return this;
		}

		/** suppliers-filter-region, the rows the filter matches */
		public Builder filtered(List<Supplier> filtered) {
			this.filtered = filtered;
			return this;
		}

		/** suppliers-empty and suppliers-no-results; deliberately empty */
		public Builder noSuppliers(List<Supplier> noSuppliers) {
			this.noSuppliers = noSuppliers;
			return this;
		}

		/** supplier-detail, its edit, delete and dialog pages */
		public Builder selected(Supplier selected) {
			this.selected = selected;
			return this;
		}

		/** overview */
		public Builder stats(List<Stat> stats) {
			this.stats = stats;
			return this;
		}

		/** overview */
		public Builder activity(List<Activity> activity) {
			this.activity = activity;
			return this;
		}

		/** supplier-detail, the supplier's own documents */
		public Builder documents(List<Document> documents) {
			this.documents = documents;
			return this;
		}

		/** supplier-detail, the supplier's audit history */
		public Builder audits(List<Audit> audits) {
			this.audits = audits;
			return this;
		}

		/** supplier-detail */
		public Builder orders(List<Order> orders) {
			this.orders = orders;
			return this;
		}

		/** every page */
		public Builder brand(String brand) {
			this.brand = brand;
			return this;
		}

		/** every page */
		public Builder brandMark(String brandMark) {
			this.brandMark = brandMark;
			return this;
		}

		/** every signed-in page, and profile */
		public Builder userName(String userName) {
			this.userName = userName;
			return this;
		}

		/** every signed-in page, and profile */
		public Builder userRole(String userRole) {
			this.userRole = userRole;
			return this;
		}

		/** every signed-in page */
		public Builder userInitials(String userInitials) {
			this.userInitials = userInitials;
			return this;
		}

		/** the supplier list pages */
		public Builder recordCount(String recordCount) {
			this.recordCount = recordCount;
			return this;
		}

		/** the supplier list pages */
		public Builder pageRange(String pageRange) {
			this.pageRange = pageRange;
			return this;
		}

		/** suppliers-empty */
		public Builder emptyRegister(String emptyRegister) {
			this.emptyRegister = emptyRegister;
			return this;
		}

		/** suppliers-no-results */
		public Builder noResults(String noResults) {
			this.noResults = noResults;
			return this;
		}

		/** 403 */
		public Builder role(String role) {
			this.role = role;
			return this;
		}

		/** login-locked */
		public Builder lockedEmail(String lockedEmail) {
			this.lockedEmail = lockedEmail;
			return this;
		}

		/** forgot-password-sent */
		public Builder sentTo(String sentTo) {
			this.sentTo = sentTo;
			return this;
		}

		/** two-factor */
		public Builder secondsLeft(String secondsLeft) {
			this.secondsLeft = secondsLeft;
			return this;
		}

		/** reset-password-expired */
		public Builder issuedAt(String issuedAt) {
			this.issuedAt = issuedAt;
			return this;
		}

		/** profile */
		public Builder userEmail(String userEmail) {
			this.userEmail = userEmail;
			return this;
		}

		/** the Documents badge on every signed-in page, and documents; empty hides the badge */
		public Builder documentsDue(String documentsDue) {
			this.documentsDue = documentsDue;
			return this;
		}

		/** overview-first-run, whose badge is hidden; deliberately empty */
		public Builder noDocumentsDue(String noDocumentsDue) {
			this.noDocumentsDue = noDocumentsDue;
			return this;
		}

		/** suppliers-filter-menu, the list behind the open menu */
		public Builder unselected(List<Supplier> unselected) {
			this.unselected = unselected;
			return this;
		}

		/** suppliers-added, the banner */
		public Builder justAdded(Supplier justAdded) {
			this.justAdded = justAdded;
			return this;
		}

		/** suppliers-added, the new row tinted */
		public Builder afterAdd(List<Supplier> afterAdd) {
			this.afterAdd = afterAdd;
			return this;
		}

		/** suppliers-deleted, the banner */
		public Builder justDeleted(Supplier justDeleted) {
			this.justDeleted = justDeleted;
			return this;
		}

		/** suppliers-deleted */
		public Builder afterDelete(List<Supplier> afterDelete) {
			this.afterDelete = afterDelete;
			return this;
		}

		/** suppliers-deleted */
		public Builder afterDeleteCount(String afterDeleteCount) {
			this.afterDeleteCount = afterDeleteCount;
			return this;
		}

		/** suppliers-deleted */
		public Builder afterDeleteRange(String afterDeleteRange) {
			this.afterDeleteRange = afterDeleteRange;
			return this;
		}

		/** supplier-new */
		public Builder newForm(SupplierForm newForm) {
			this.newForm = newForm;
			return this;
		}

		/** supplier-new-rejected */
		public Builder rejectedForm(SupplierForm rejectedForm) {
			this.rejectedForm = rejectedForm;
			return this;
		}

		/** supplier-edit */
		public Builder editForm(SupplierForm editForm) {
			this.editForm = editForm;
			return this;
		}

		/** supplier-edit */
		public Builder lastSaved(String lastSaved) {
			this.lastSaved = lastSaved;
			return this;
		}

		/** documents, the expiring view */
		public Builder dueDocuments(List<Document> dueDocuments) {
			this.dueDocuments = dueDocuments;
			return this;
		}

		/** documents */
		public Builder documentsInReview(String documentsInReview) {
			this.documentsInReview = documentsInReview;
			return this;
		}

		/** documents */
		public Builder documentsExpired(String documentsExpired) {
			this.documentsExpired = documentsExpired;
			return this;
		}

		/** documents */
		public Builder documentsOnFile(String documentsOnFile) {
			this.documentsOnFile = documentsOnFile;
			return this;
		}

		/** documents */
		public Builder dueRange(String dueRange) {
			this.dueRange = dueRange;
			return this;
		}

		/** audits */
		public Builder auditsSummary(String auditsSummary) {
			this.auditsSummary = auditsSummary;
			return this;
		}

		/** audits, grouped by month, overdue first */
		public Builder upcoming(List<AuditMonth> upcoming) {
			this.upcoming = upcoming;
			return this;
		}

		/** audits */
		public Builder completed(List<Audit> completed) {
			this.completed = completed;
			return this;
		}

		/** team */
		public Builder teamSummary(String teamSummary) {
			this.teamSummary = teamSummary;
			return this;
		}

		/** team */
		public Builder team(List<Person> team) {
			this.team = team;
			return this;
		}

		/** team-invite */
		public Builder inviteRegions(List<Option> inviteRegions) {
			this.inviteRegions = inviteRegions;
			return this;
		}

		/** profile */
		public Builder passwordChanged(String passwordChanged) {
			this.passwordChanged = passwordChanged;
			return this;
		}

		/** profile */
		public Builder signedInSince(String signedInSince) {
			this.signedInSince = signedInSince;
			return this;
		}

		public VeriportModel build() {
			return new VeriportModel(
					suppliers,
					filtered,
					noSuppliers,
					selected,
					stats,
					activity,
					documents,
					audits,
					orders,
					brand,
					brandMark,
					userName,
					userRole,
					userInitials,
					recordCount,
					pageRange,
					emptyRegister,
					noResults,
					role,
					lockedEmail,
					sentTo,
					secondsLeft,
					issuedAt,
					userEmail,
					documentsDue,
					noDocumentsDue,
					unselected,
					justAdded,
					afterAdd,
					justDeleted,
					afterDelete,
					afterDeleteCount,
					afterDeleteRange,
					newForm,
					rejectedForm,
					editForm,
					lastSaved,
					dueDocuments,
					documentsInReview,
					documentsExpired,
					documentsOnFile,
					dueRange,
					auditsSummary,
					upcoming,
					completed,
					teamSummary,
					team,
					inviteRegions,
					passwordChanged,
					signedInSince);
		}
	}

	private static Map<String, Object> supplierMap(Supplier x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("name", x.name());
		m.put("contact", x.contact());
		m.put("region", x.region());
		m.put("docs", x.docs());
		m.put("risk", x.risk());
		m.put("riskBand", x.riskBand());
		m.put("spend", x.spend());
		m.put("audit", x.audit());
		m.put("status", x.status());
		m.put("statusClass", x.statusClass());
		m.put("selected", x.selected());
		m.put("highlighted", x.highlighted());
		m.put("detail", supplierDetailMap(x.detail()));
		return m;
	}

	private static Map<String, Object> supplierDetailMap(SupplierDetail x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("id", x.id());
		m.put("shortName", x.shortName());
		m.put("since", x.since());
		m.put("contactName", x.contactName());
		m.put("contactRole", x.contactRole());
		m.put("location", x.location());
		m.put("owner", x.owner());
		m.put("nextAudit", x.nextAudit());
		m.put("riskWidth", x.riskWidth());
		m.put("audits", x.audits());
		m.put("contacts", x.contacts());
		m.put("inReview", x.inReview());
		m.put("openOrders", x.openOrders());
		m.put("openOrdersValue", x.openOrdersValue());
		return m;
	}

	private static Map<String, Object> statMap(Stat x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("label", x.label());
		m.put("value", x.value());
		m.put("delta", x.delta());
		m.put("deltaClass", x.deltaClass());
		return m;
	}

	private static Map<String, Object> activityMap(Activity x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("actor", x.actor());
		m.put("action", x.action());
		m.put("datetime", x.datetime());
		m.put("when", x.when());
		m.put("subject", x.subject());
		m.put("object", x.object());
		return m;
	}

	private static Map<String, Object> documentMap(Document x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("name", x.name());
		m.put("type", x.type());
		m.put("expires", x.expires());
		m.put("expiresClass", x.expiresClass());
		m.put("state", x.state());
		m.put("stateClass", x.stateClass());
		m.put("supplier", x.supplier());
		m.put("left", x.left());
		m.put("uploadedBy", x.uploadedBy());
		return m;
	}

	private static Map<String, Object> auditMap(Audit x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("when", x.when());
		m.put("note", x.note());
		m.put("datetime", x.datetime());
		m.put("day", x.day());
		m.put("sub", x.sub());
		m.put("supplier", x.supplier());
		m.put("kind", x.kind());
		m.put("place", x.place());
		m.put("auditor", x.auditor());
		m.put("status", x.status());
		m.put("statusClass", x.statusClass());
		return m;
	}

	private static Map<String, Object> auditMonthMap(AuditMonth x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("label", x.label());
		m.put("count", x.count());
		m.put("late", x.late());
		m.put("items", x.items().stream().map(VeriportModel::auditMap).toList());
		return m;
	}

	private static Map<String, Object> orderMap(Order x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("ref", x.ref());
		m.put("amount", x.amount());
		return m;
	}

	private static Map<String, Object> personMap(Person x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("initials", x.initials());
		m.put("name", x.name());
		m.put("email", x.email());
		m.put("role", x.role());
		m.put("access", x.access());
		m.put("lastActive", x.lastActive());
		m.put("state", x.state());
		m.put("stateClass", x.stateClass());
		m.put("id", x.id());
		m.put("you", x.you());
		m.put("invited", x.invited());
		m.put("deactivated", x.deactivated());
		return m;
	}

	private static Map<String, Object> supplierFormMap(SupplierForm x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("summary", x.summary());
		m.put("problems", x.problems().stream().map(VeriportModel::problemMap).toList());
		m.put("name", fieldMap(x.name()));
		m.put("legalEntity", fieldMap(x.legalEntity()));
		m.put("region", optionsMap(x.region()));
		m.put("taxId", fieldMap(x.taxId()));
		m.put("contactName", fieldMap(x.contactName()));
		m.put("contactEmail", fieldMap(x.contactEmail()));
		m.put("contactPhone", fieldMap(x.contactPhone()));
		m.put("categories", optionsMap(x.categories()));
		m.put("annualSpend", fieldMap(x.annualSpend()));
		m.put("notes", fieldMap(x.notes()));
		return m;
	}

	private static Map<String, Object> fieldMap(Field x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("value", x.value());
		m.put("error", x.error());
		return m;
	}

	private static Map<String, Object> optionsMap(Options x) {
		Map<String, Object> m = new LinkedHashMap<>();
		m.put("items", x.items().stream().map(VeriportModel::optionMap).toList());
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
}
