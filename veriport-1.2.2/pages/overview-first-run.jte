@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Overview — ${model.brand()}</title>
      <link rel="stylesheet" href="veriport.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <div class="app">
        <div class="sidebar" role="banner">
          <a class="brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
          <nav class="nav" aria-label="Main">
            <a href="overview.html" aria-current="page"><span>Overview</span></a>
            <a href="suppliers.html"><span>Suppliers</span></a>
            <a href="documents.html"><span>Documents</span>@if(!model.noDocumentsDue().isEmpty())<span class="pill-count">${model.noDocumentsDue()}</span>@endif</a>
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
              <li><a href="overview.html" aria-current="page">Overview</a></li>
              <li><a href="suppliers.html">Suppliers</a></li>
              <li><a href="documents.html">Documents@if(!model.noDocumentsDue().isEmpty()) <span class="pill-count">${model.noDocumentsDue()}</span>@endif</a></li>
              <li><a href="audits.html">Audits</a></li>
              <li><a href="team.html">Team</a></li>
              <li><a href="settings.html">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="topbar"><h1>Overview</h1></div>
            <div class="content">
              <section class="card card-clip">
                <div class="empty">
                  <div class="empty-figure" aria-hidden="true"><i></i><i></i><i></i><i></i></div>
                  <h2>Add your first supplier</h2>
                  <p>This page shows what needs you today: documents waiting for review, certificates about to expire, and audits coming up. All of it starts with one supplier on the register.</p>
                  <div class="actions">
                    <a class="btn btn-primary btn-lg" href="supplier-new.html">Add a supplier</a>
                  </div>
                  <p class="mt-4">Already have a list? <a href="#">Import a CSV</a> with name, contact email and region.</p>
                </div>
                <ol class="first-steps">
                  <li><strong>Add a supplier</strong><p>Name, region, a contact and what they supply. It takes about a minute.</p></li>
                  <li><strong>Veriport asks for documents</strong><p>The contact gets one email listing the certificates their categories need, with a link to upload them.</p></li>
                  <li><strong>You review what arrives</strong><p>Approve each document once. From then on its expiry date is tracked and this page tells you before it lapses.</p></li>
                </ol>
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
