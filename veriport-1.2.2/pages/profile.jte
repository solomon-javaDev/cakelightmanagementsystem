@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Your profile — ${model.brand()}</title>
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
              <li><a href="suppliers.html">Suppliers</a></li>
              <li><a href="documents.html">Documents@if(!model.documentsDue().isEmpty()) <span class="pill-count">${model.documentsDue()}</span>@endif</a></li>
              <li><a href="audits.html">Audits</a></li>
              <li><a href="team.html">Team</a></li>
              <li><a href="settings.html">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="topbar"><h1>Your profile</h1></div>
            <div class="content content-narrow">
              <p class="form-legend">Fields marked <span class="field-req">*</span> are required.</p>
              <form class="card" action="profile.html" method="post" novalidate>@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
                <div class="card-head"><h2>Details</h2><p>How your name appears on approvals and audit reports.</p></div>
                <div class="card-body">
                  <div class="row row-top"><label class="label" for="p-name">Name<span class="field-req" aria-hidden="true">*</span></label>
                    <span class="stack">
                      <input type="text" id="p-name" name="name" value="${model.userName()}" autocomplete="name" required>
                    </span></div>
                  <div class="row row-top"><label class="label" for="p-email">Email<span class="field-req" aria-hidden="true">*</span></label>
                    <span class="stack">
                      <input type="email" id="p-email" name="email" value="${model.userEmail()}" autocomplete="email" required aria-describedby="p-email-hint">
                      <span class="hint" id="p-email-hint">You sign in with this. Changing it sends a confirmation link to the new address.</span>
                    </span></div>
                  <div class="row"><span class="label">Role</span>
                    <span class="row-center"><span class="text-medium">${model.userRole()}</span><span class="hint">Only an admin can change it.</span></span></div>
                </div>
                <div class="card-foot"><div class="form-actions"><button class="btn btn-primary" type="submit">Save changes</button></div></div>
              </form>
              <form class="card" action="profile.html" method="post" novalidate>@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
                <div class="card-head"><h2>Password</h2><p>Other devices stay signed in. Sign them out below if you are changing it because of a problem.</p></div>
                <div class="card-body">
                  <div class="row row-top"><label class="label" for="p-current">Current password<span class="field-req" aria-hidden="true">*</span></label>
                    <span class="stack">
                      <input type="password" id="p-current" name="current_password" autocomplete="current-password" required>
                    </span></div>
                  <div class="row row-top"><label class="label" for="p-new">New password<span class="field-req" aria-hidden="true">*</span></label>
                    <span class="stack">
                      <input type="password" id="p-new" name="new_password" autocomplete="new-password" required aria-describedby="p-new-hint">
                      <span class="hint" id="p-new-hint">12 characters or more.</span>
                    </span></div>
                  <div class="row row-top"><label class="label" for="p-confirm">Confirm new password<span class="field-req" aria-hidden="true">*</span></label>
                    <span class="stack">
                      <input type="password" id="p-confirm" name="new_password_confirm" autocomplete="new-password" required>
                    </span></div>
                </div>
                <div class="card-foot"><div class="form-actions"><button class="btn btn-primary" type="submit">Change password</button><span class="when">Last changed ${model.passwordChanged()}</span></div></div>
              </form>
              <section class="card">
                <div class="card-head"><h2>Sign out</h2><p>Signed in on this browser since ${model.signedInSince()}.</p></div>
                <div class="card-body">
                  <form class="form-actions" action="login.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
                    <button class="btn" type="submit" name="scope" value="this">Sign out</button>
                    <button class="btn" type="submit" name="scope" value="others">Sign out everywhere else</button>
                  </form>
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
