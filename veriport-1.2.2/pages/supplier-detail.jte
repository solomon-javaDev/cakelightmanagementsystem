@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>${model.selected().detail().shortName()} — ${model.brand()}</title>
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
                <a href="suppliers.html">Suppliers</a><span aria-hidden="true">/</span><span>${model.selected().detail().id()}</span>
              </nav>
              <div class="record-title">
                <div class="min-w-0">
                  <h1>${model.selected().name()}</h1>
                  <div class="record-meta">
                    <span class="badge${model.selected().statusClass().isEmpty() ? "" : " " + model.selected().statusClass()}">${model.selected().status()}</span>
                    <span class="mono text-xs">${model.selected().detail().id()}</span><span aria-hidden="true">·</span><span>${model.selected().region()}</span><span aria-hidden="true">·</span><span>On the register since ${model.selected().detail().since()}</span>
                  </div>
                </div>
                <div class="record-actions">
                  <a class="btn" href="#">Request documents</a>
                  <a class="btn btn-primary" href="supplier-edit.html">Edit</a>
                </div>
              </div>
              <nav class="tabs" aria-label="This supplier">
                <a href="supplier-detail.html" aria-current="page">Overview</a>
                <a href="#">Documents <span class="n">${model.selected().docs()}</span></a>
                <a href="#">Audits <span class="n">${model.selected().detail().audits()}</span></a>
                <a href="#">Contacts <span class="n">${model.selected().detail().contacts()}</span></a>
                <a href="#">Activity</a>
              </nav>
            </div>
            <div class="content cols-detail">
              <div class="stack min-w-0">
                <section class="card">
                  <div class="card-head-row">
                    <h2 class="card-title">Documents</h2>
                    <a href="#">All 24</a>
                  </div>
                  <table class="sub">
                    <colgroup><col><col class="col-doc-type"><col class="col-doc-expiry"><col class="col-doc-state"></colgroup>
                    <thead><tr><th scope="col">Document</th><th scope="col">Type</th><th class="num" scope="col">Expires</th><th scope="col">State</th></tr></thead>
                    <tbody>
                      @for(var d : model.documents())
                        <tr><td><a class="record trunc" href="#" title="${d.name()}">${d.name()}</a></td><td class="muted">${d.type()}</td><td class="num${d.expiresClass().isEmpty() ? "" : " " + d.expiresClass()}">${d.expires()}</td><td><span class="badge${d.stateClass().isEmpty() ? "" : " " + d.stateClass()}">${d.state()}</span></td></tr>
                      @endfor
                    </tbody>
                  </table>
                </section>
                <section class="card card-pad">
                  <h2 class="card-title-block">Audit history</h2>
                  <ul class="timeline">
                    @for(var a : model.audits())
                      <li><span class="when">${a.when()}</span><span>${a.note()}</span></li>
                    @endfor
                  </ul>
                </section>
              </div>
              <div class="stack">
                <section class="card card-pad">
                  <h2 class="card-title-block">Details</h2>
                  <dl class="deflist">
                    <div><dt>Primary contact</dt><dd><a class="trunc" href="mailto:${model.selected().contact()}" title="${model.selected().contact()}">${model.selected().contact()}</a><span class="muted text-xs">${model.selected().detail().contactName()} · ${model.selected().detail().contactRole()}</span></dd></div>
                    <div><dt>Annual spend</dt><dd class="tabular text-medium">${model.selected().spend()}</dd></div>
                    <div><dt>Risk score</dt><dd class="row-center"><span class="tabular text-medium${model.selected().riskBand().isEmpty() ? "" : " " + model.selected().riskBand()}">${model.selected().risk()}</span><span class="meter" aria-hidden="true"><i data-width="${model.selected().detail().riskWidth()}"></i></span></dd></div>
                    <div><dt>Region</dt><dd>${model.selected().detail().location()}</dd></div>
                    <div><dt>Owner</dt><dd>${model.selected().detail().owner()}</dd></div>
                    <div><dt>Next audit due</dt><dd class="tabular">${model.selected().detail().nextAudit()}</dd></div>
                  </dl>
                </section>
                <section class="card card-pad">
                  <h2 class="card-title-block">Linked purchase orders</h2>
                  <ul class="tabular">
                    @for(var o : model.orders())
                      <li class="pair"><a class="mono text-xs" href="#">${o.ref()}</a><span>${o.amount()}</span></li>
                    @endfor
                  </ul>
                </section>
              </div>
            </div>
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
