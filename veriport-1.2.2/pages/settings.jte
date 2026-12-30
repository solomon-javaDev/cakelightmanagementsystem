@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Settings — ${model.brand()}</title>
      <link rel="stylesheet" href="veriport.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <div class="app">
        <div class="sidebar" role="banner">
          <a class="brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
          <nav class="nav" aria-label="Main">
            <a href="overview.html"><span>Overview</span></a>
            <a href="suppliers.html"><span>Suppliers</span></a>
            <a href="documents.html"><span>Documents</span>@if(!model.documentsDue().isEmpty())<span class="pill-count">${model.documentsDue()}</span>@endif</a>
            <a href="audits.html"><span>Audits</span></a>
            <a href="team.html"><span>Team</span></a>
            <a href="settings.html" aria-current="page"><span>Settings</span></a>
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
              <li><a href="suppliers.html">Suppliers</a></li>
              <li><a href="documents.html">Documents@if(!model.documentsDue().isEmpty()) <span class="pill-count">${model.documentsDue()}</span>@endif</a></li>
              <li><a href="audits.html">Audits</a></li>
              <li><a href="team.html">Team</a></li>
              <li><a href="settings.html" aria-current="page">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="topbar"><h1>Settings</h1></div>
            <div class="settings">
              <nav class="settings-nav" aria-label="Settings sections">
                <a href="settings.html" aria-current="page">Organisation</a>
                <a href="#">Review policy</a>
                <a href="#">Notifications</a>
                <a href="#">Team and roles</a>
                <a href="#">API keys</a>
                <a href="#">Data retention</a>
              </nav>
              <form class="settings-body" action="settings-saved.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
                <div class="alert alert-bad" role="alert">
                  <span class="alert-icon" aria-hidden="true">!</span>
                  <div><strong>Nothing was saved</strong>Two fields below need correcting: <a href="#billing">Billing email</a> and <a href="#window">Review window</a>.</div>
                </div>
                <section class="card">
                  <div class="card-head"><h2>Organisation</h2><p>Shown on exported audit reports and supplier requests.</p></div>
                  <div class="card-body">
                    <label class="row"><span class="label">Legal entity name</span>
                      <input type="text" name="entity" value="Ridgeway Polymer Group Holdings Ltd"></label>
                    <div class="row row-top"><label class="label" for="billing">Billing email</label>
                      <span class="stack">
                        <input type="email" id="billing" name="billing_email" value="accounts payable@ridgewaypolymer" aria-invalid="true" aria-describedby="billing-err">
                        <span class="err" id="billing-err">Not a valid address. Remove the space and include a full domain, for example accounts.payable@ridgewaypolymer.com</span>
                      </span></div>
                    <label class="row row-top"><span class="label">Registered address</span>
                      <textarea name="address" rows="2">Unit 12, Ridgeway Industrial Park, Sheffield S9 4WN, United Kingdom</textarea></label>
                    <label class="row"><span class="label">Default currency</span>
                      <span><select class="select-md" name="currency"><option>USD — US dollar</option><option>GBP — Pound sterling</option><option>EUR — Euro</option></select></span></label>
                  </div>
                </section>
                <section class="card">
                  <div class="card-head"><h2>Review policy</h2><p>How long reviewers have, and what happens when they run out of time.</p></div>
                  <div class="card-body">
                    <div class="row row-top"><label class="label" for="window">Review window</label>
                      <span class="stack">
                        <span class="inline-field field-sm"><input type="text" id="window" name="review_window" value="0" aria-invalid="true" aria-describedby="window-err"><span class="muted">working days</span></span>
                        <span class="err" id="window-err">Must be between 1 and 30. Zero would mark every document overdue the moment it arrives.</span>
                      </span></div>
                    <div class="row row-top"><span class="label">When the window passes</span>
                      <div class="radios">
                        <label class="check"><input type="radio" name="overdue" checked><span>Escalate to the supplier owner<span class="hint hint-block">Priya Ramanathan and 6 others</span></span></label>
                        <label class="check"><input type="radio" name="overdue"><span>Escalate to compliance leads only</span></label>
                        <label class="check"><input type="radio" name="overdue"><span>Flag on the dashboard, notify nobody</span></label>
                      </div></div>
                    <label class="row"><span class="label">Second approver</span>
                      <span class="check"><input type="checkbox" name="second_approver" checked><span>Require a second approver above $1,000,000 annual spend</span></span></label>
                  </div>
                </section>
                <div class="form-actions">
                  <button class="btn btn-primary" type="submit">Save changes</button>
                  <a class="btn" href="settings.html">Discard</a>
                  <span class="when">Last saved 2 September 2026 at 14:03 by Marcus Oyelaran</span>
                </div>
              </form>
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
