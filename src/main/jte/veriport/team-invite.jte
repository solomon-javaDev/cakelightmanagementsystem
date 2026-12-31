@import io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel
@param OrderDashboardViewModel model  //TODO work on the invitation by the owner to other employees

@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Invite a teammate — ${model.brand()}</title>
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
            <a href="team.html" aria-current="page"><span>Team</span></a>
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
          <div class="topbar-mobile">
            <a class="brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
            <button class="avatar" type="button" popovertarget="user-menu" aria-label="Account menu">${model.userInitials()}</button>
          </div>
          <nav class="nav-strip" aria-label="Main">
            <ul>
              <li><a href="overview.html">Overview</a></li>
              <li><a href="suppliers.html">Suppliers</a></li>
              <li><a href="documents.html">Documents@if(!model.documentsDue().isEmpty()) <span class="pill-count">${model.documentsDue()}</span>@endif</a></li>
              <li><a href="audits.html">Audits</a></li>
              <li><a href="team.html" aria-current="page">Team</a></li>
              <li><a href="settings.html">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="record-head">
              <nav class="crumbs" aria-label="Breadcrumb">
                <a href="team.html">Team</a><span aria-hidden="true">/</span><span>Invite</span>
              </nav>
              <div class="record-title">
                <div class="min-w-0">
                  <h1>Invite a teammate</h1>
                </div>
              </div>
            </div>
            <form class="content content-narrow" action="team.html" method="post" novalidate>@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <p class="form-legend">Fields marked <span class="field-req">*</span> are required.</p>
              <section class="card">
                <div class="card-head"><h2>Invitation</h2><p>They choose their own name and password when they accept.</p></div>
                <div class="card-body">
                  <div class="row row-top"><label class="label" for="i-email">Email<span class="field-req" aria-hidden="true">*</span></label>
                    <span class="stack">
                      <input type="email" id="i-email" name="email" autocomplete="off" required aria-describedby="i-email-hint">
                      <span class="hint" id="i-email-hint">The invitation link goes here and works for 7 days.</span>
                    </span></div>
                  <div class="row row-top" role="radiogroup" aria-labelledby="i-role-label"><span class="label" id="i-role-label">Role<span class="field-req" aria-hidden="true">*</span></span>
                    <div class="radios">
                      <label class="check"><input type="radio" name="role" value="admin"><span>Admin<span class="hint hint-block">Everything a compliance lead can do, plus settings, the team and API keys.</span></span></label>
                      <label class="check"><input type="radio" name="role" value="compliance_lead"><span>Compliance lead<span class="hint hint-block">Adds, edits and deletes suppliers, approves documents and schedules audits.</span></span></label>
                      <label class="check"><input type="radio" name="role" value="reviewer" checked><span>Reviewer<span class="hint hint-block">Reviews and approves documents for the suppliers they can see. Cannot change supplier records.</span></span></label>
                      <label class="check"><input type="radio" name="role" value="viewer"><span>Viewer<span class="hint hint-block">Sees the suppliers they are given and exports reports. Changes nothing.</span></span></label>
                    </div></div>
                  <div class="row row-top" role="radiogroup" aria-labelledby="i-access-label"><span class="label" id="i-access-label">Access<span class="field-req" aria-hidden="true">*</span></span>
                    <div class="radios">
                      <label class="check"><input type="radio" name="access" value="all"><span>Every supplier</span></label>
                      <label class="check"><input type="radio" name="access" value="regions" checked><span>Suppliers in these regions</span></label>
                      <span class="choice-grid choice-nest" role="group" aria-label="Regions">
                        @for(var o : model.inviteRegions())
                          <label class="check"><input type="checkbox" name="regions" value="${o.value()}" checked="${o.chosen()}"><span>${o.label()}</span></label>
                        @endfor
                      </span>
                      <label class="check"><input type="radio" name="access" value="suppliers"><span>Named suppliers only</span></label>
                      <span class="stack choice-nest">
                        <textarea id="i-suppliers" name="supplier_ids" rows="3" aria-label="Supplier IDs" aria-describedby="i-suppliers-hint"></textarea>
                        <span class="hint" id="i-suppliers-hint">One supplier ID per line, for example SUP-00412. Useful for a supplier's own staff.</span>
                      </span>
                    </div></div>
                  <div class="row row-top"><label class="label" for="i-message">Message</label>
                    <span class="stack">
                      <textarea id="i-message" name="message" rows="3" aria-describedby="i-message-hint"></textarea>
                      <span class="hint" id="i-message-hint">Optional. Added to the invitation email under your name.</span>
                    </span></div>
                </div>
              </section>
              <div class="form-actions">
                <button class="btn btn-primary" type="submit">Send invitation</button>
                <a class="btn" href="team.html">Cancel</a>
              </div>
            </form>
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
