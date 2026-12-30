@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Edit supplier — ${model.brand()}</title>
      <link rel="stylesheet" href="veriport.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <div class="app">
        <div class="sidebar" role="banner">
          <a class="brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
          <nav class="nav" aria-label="Main">
            <a href="overview.html"><span>Overview</span></a>
            <a href="suppliers.html" aria-current="page"><span>Suppliers</span></a>
            <a href="documents.html"><span>Documents</span>@if(!model.documentsDue().isEmpty())<span class="pill-count">${model.documentsDue()}</span>@endif</a>
            <a href="audits.html"><span>Audits</span></a>
            <a href="team.html"><span>Team</span></a>
            <a href="settings.html"><span>Settings</span></a>
          </nav>
          <div class="side-foot">
            <button class="side-user" type="button" popovertarget="user-menu">
              <span class="avatar" aria-hidden="true">${model.userInitials()}</span>
              <span class="side-user-text"><strong>${model.userName()}</strong><span>${model.userRole()}</span></span>
              <span class="caret" aria-hidden="true">▴</span>
            </button>
          </div>
        </div>
        <div class="main">
          <div class="topbar-mobile" role="banner">
            <a class="brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
            <button class="avatar" type="button" popovertarget="user-menu"><span>${model.userInitials()}</span> <span class="account-label">Account menu</span></button>
          </div>
          <nav class="nav-strip" aria-label="Main">
            <ul>
              <li><a href="overview.html">Overview</a></li>
              <li><a href="suppliers.html" aria-current="page">Suppliers</a></li>
              <li><a href="documents.html">Documents@if(!model.documentsDue().isEmpty()) <span class="pill-count">${model.documentsDue()}</span>@endif</a></li>
              <li><a href="audits.html">Audits</a></li>
              <li><a href="team.html">Team</a></li>
              <li><a href="settings.html">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="record-head">
              <nav class="crumbs" aria-label="Breadcrumb">
                <a href="suppliers.html">Suppliers</a><span aria-hidden="true">/</span><a href="supplier-detail.html">${model.selected().detail().id()}</a><span aria-hidden="true">/</span><span>Edit</span>
              </nav>
              <div class="record-title">
                <div class="min-w-0">
                  <h1>Edit supplier</h1>
                  <div class="record-meta"><span class="mono text-xs">${model.selected().detail().id()}</span><span aria-hidden="true">·</span><a class="link-quiet" href="supplier-detail.html">Back to the record</a></div>
                </div>
              </div>
            </div>
            <div class="content content-narrow">
              !{var form = model.editForm();}
              <form class="stack" action="supplier-detail.html" method="post" novalidate>@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
                @if(!form.problems().isEmpty())
                  <div class="alert alert-bad" role="alert">
                    <span class="alert-icon" aria-hidden="true">!</span>
                    <div><strong>Nothing was saved</strong><span>${form.summary()}</span> @for(var p : gg.jte.support.ForSupport.of(form.problems()))${p.isFirst() ? "" : p.isLast() ? " and " : ", "}<a href="#${p.get().target()}">${p.get().label()}</a>@endfor.</div>
                  </div>
                @endif
                <p class="form-legend">Fields marked <span class="field-req">*</span> are required.</p>
                <section class="card">
                  <div class="card-head"><h2>Company</h2><p>How the supplier appears on the register and on audit reports.</p></div>
                  <div class="card-body">
                    <div class="row row-top"><label class="label" for="s-name">Name<span class="field-req" aria-hidden="true">*</span></label>
                      <span class="stack">
                        <input type="text" id="s-name" name="name" value="${form.name().value()}" autocomplete="off" required aria-invalid="${form.name().error().isEmpty() ? null : "true"}" aria-describedby="s-name-hint${form.name().error().isEmpty() ? "" : " s-name-err"}">
                        <span class="hint" id="s-name-hint">The name your team uses. It is what the supplier list shows.</span>
                        @if(!form.name().error().isEmpty())<span class="err" id="s-name-err">${form.name().error()}</span>@endif
                      </span></div>
                    <div class="row row-top"><label class="label" for="s-legal">Legal entity<span class="field-req" aria-hidden="true">*</span></label>
                      <span class="stack">
                        <input type="text" id="s-legal" name="legal_entity" value="${form.legalEntity().value()}" autocomplete="off" required aria-invalid="${form.legalEntity().error().isEmpty() ? null : "true"}" aria-describedby="s-legal-hint${form.legalEntity().error().isEmpty() ? "" : " s-legal-err"}">
                        <span class="hint" id="s-legal-hint">Exactly as registered. It goes on contracts and exported audit reports.</span>
                        @if(!form.legalEntity().error().isEmpty())<span class="err" id="s-legal-err">${form.legalEntity().error()}</span>@endif
                      </span></div>
                    <div class="row row-top"><label class="label" for="s-region">Region<span class="field-req" aria-hidden="true">*</span></label>
                      <span class="stack">
                        <select class="select-md" id="s-region" name="region" required aria-invalid="${form.region().error().isEmpty() ? null : "true"}" aria-describedby="${form.region().error().isEmpty() ? null : "s-region-err"}">
                          @for(var o : form.region().items())
                            <option value="${o.value()}" selected="${o.chosen()}">${o.label()}</option>
                          @endfor
                        </select>
                        @if(!form.region().error().isEmpty())<span class="err" id="s-region-err">${form.region().error()}</span>@endif
                      </span></div>
                    <div class="row row-top"><label class="label" for="s-vat">VAT or tax ID</label>
                      <span class="stack">
                        <input type="text" id="s-vat" name="tax_id" value="${form.taxId().value()}" autocomplete="off" aria-invalid="${form.taxId().error().isEmpty() ? null : "true"}" aria-describedby="s-vat-hint${form.taxId().error().isEmpty() ? "" : " s-vat-err"}">
                        <span class="hint" id="s-vat-hint">Required for EMEA suppliers. Include the country prefix, for example GB 123 4567 89.</span>
                        @if(!form.taxId().error().isEmpty())<span class="err" id="s-vat-err">${form.taxId().error()}</span>@endif
                      </span></div>
                  </div>
                </section>
                <section class="card">
                  <div class="card-head"><h2>Primary contact</h2><p>The person Veriport asks for documents.</p></div>
                  <div class="card-body">
                    <div class="row row-top"><label class="label" for="s-contact">Name<span class="field-req" aria-hidden="true">*</span></label>
                      <span class="stack">
                        <input type="text" id="s-contact" name="contact_name" value="${form.contactName().value()}" autocomplete="off" required aria-invalid="${form.contactName().error().isEmpty() ? null : "true"}" aria-describedby="${form.contactName().error().isEmpty() ? null : "s-contact-err"}">
                        @if(!form.contactName().error().isEmpty())<span class="err" id="s-contact-err">${form.contactName().error()}</span>@endif
                      </span></div>
                    <div class="row row-top"><label class="label" for="s-email">Email<span class="field-req" aria-hidden="true">*</span></label>
                      <span class="stack">
                        <input type="email" id="s-email" name="contact_email" value="${form.contactEmail().value()}" autocomplete="off" required aria-invalid="${form.contactEmail().error().isEmpty() ? null : "true"}" aria-describedby="s-email-hint${form.contactEmail().error().isEmpty() ? "" : " s-email-err"}">
                        <span class="hint" id="s-email-hint">Document requests and expiry reminders go here.</span>
                        @if(!form.contactEmail().error().isEmpty())<span class="err" id="s-email-err">${form.contactEmail().error()}</span>@endif
                      </span></div>
                    <div class="row row-top"><label class="label" for="s-phone">Phone</label>
                      <span class="stack">
                        <input type="tel" id="s-phone" name="contact_phone" value="${form.contactPhone().value()}" autocomplete="off" aria-invalid="${form.contactPhone().error().isEmpty() ? null : "true"}" aria-describedby="s-phone-hint${form.contactPhone().error().isEmpty() ? "" : " s-phone-err"}">
                        <span class="hint" id="s-phone-hint">With the country code. Add an extension after ext., for example +44 121 496 0732 ext. 214.</span>
                        @if(!form.contactPhone().error().isEmpty())<span class="err" id="s-phone-err">${form.contactPhone().error()}</span>@endif
                      </span></div>
                  </div>
                </section>
                <section class="card">
                  <div class="card-head"><h2>Supply</h2><p>Categories decide which documents this supplier is asked for.</p></div>
                  <div class="card-body">
                    <div class="row row-top" role="group" aria-labelledby="s-cat-label" aria-describedby="s-cat-hint${form.categories().error().isEmpty() ? "" : " s-cat-err"}"><span class="label" id="s-cat-label">Categories<span class="field-req" aria-hidden="true">*</span></span>
                      <span class="stack">
                        <span class="choice-grid">
                          @for(var o : form.categories().items())
                            <label class="check"><input type="checkbox" id="s-cat-${o.value()}" name="categories" value="${o.value()}" checked="${o.chosen()}" aria-invalid="${form.categories().error().isEmpty() ? null : "true"}"><span>${o.label()}</span></label>
                          @endfor
                        </span>
                        <span class="hint" id="s-cat-hint">Choose every one that applies. Each category adds its own document requests.</span>
                        @if(!form.categories().error().isEmpty())<span class="err" id="s-cat-err">${form.categories().error()}</span>@endif
                      </span></div>
                    <div class="row row-top"><label class="label" for="s-spend">Annual spend</label>
                      <span class="stack">
                        <span class="money-field"><span class="money-unit" aria-hidden="true">USD</span><input type="text" id="s-spend" name="annual_spend" value="${form.annualSpend().value()}" inputmode="decimal" autocomplete="off" aria-invalid="${form.annualSpend().error().isEmpty() ? null : "true"}" aria-describedby="s-spend-hint${form.annualSpend().error().isEmpty() ? "" : " s-spend-err"}"></span>
                        <span class="hint" id="s-spend-hint">Your organisation's default currency, set in Settings.</span>
                        @if(!form.annualSpend().error().isEmpty())<span class="err" id="s-spend-err">${form.annualSpend().error()}</span>@endif
                      </span></div>
                    <div class="row row-top"><label class="label" for="s-notes">Notes</label>
                      <span class="stack">
                        <textarea id="s-notes" name="notes" rows="7" maxlength="2000" aria-invalid="${form.notes().error().isEmpty() ? null : "true"}" aria-describedby="s-notes-hint${form.notes().error().isEmpty() ? "" : " s-notes-err"}">${form.notes().value()}</textarea>
                        <span class="hint" id="s-notes-hint">Only your team sees these. Up to 2,000 characters.</span>
                        @if(!form.notes().error().isEmpty())<span class="err" id="s-notes-err">${form.notes().error()}</span>@endif
                      </span></div>
                  </div>
                </section>
                <div class="form-actions">
                  <button class="btn btn-primary" type="submit">Save changes</button>
                  <a class="btn" href="supplier-detail.html">Cancel</a>
                  <span class="when">Last saved ${model.lastSaved()}</span>
                </div>
              </form>
              <div class="danger-zone">
                <section class="card">
                  <div class="card-head"><h2>Danger zone</h2></div>
                  <div class="card-body">
                    <div class="danger-row">
                      <div class="min-w-0"><strong>Suspend this supplier</strong>
                        <p>Blocks new purchase orders. Existing orders and documents stay in place, and you can reinstate at any time.</p></div>
                      <a class="btn" href="#">Suspend</a>
                    </div>
                    <div class="rule" aria-hidden="true"></div>
                    <div class="danger-row">
                      <div class="min-w-0"><strong class="fatal">Delete this supplier</strong>
                        <p>Removes the record and all ${model.selected().docs()} documents. Audit entries are kept for seven years under your retention policy, but are no longer linked to a supplier. This cannot be undone.</p></div>
                      <a class="btn btn-danger" href="supplier-delete-confirm.html">Delete supplier…</a>
                    </div>
                  </div>
                </section>
              </div>
            </div>
          </main>
        </div>
        <nav class="layer user-menu" id="user-menu" popover aria-label="Account">
          <div class="user-menu-head"><strong>${model.userName()}</strong><span class="trunc">${model.userRole()}</span></div>
          <ul class="user-menu-list">
            <li><a href="profile.html">Your profile</a></li>
            <li><a href="settings.html">Settings</a></li>
          </ul>
          <form class="user-menu-foot" action="login.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor<button type="submit">Sign out</button></form>
        </nav>
      </div>
    </body>
  </html>
