@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Delete supplier — ${model.brand()}</title>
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
                <a href="suppliers.html">Suppliers</a><span aria-hidden="true">/</span><a href="supplier-detail.html">${model.selected().detail().id()}</a><span aria-hidden="true">/</span><span>Delete</span>
              </nav>
            </div>
            <div class="content content-narrow">
              <section class="card card-danger">
                <div class="card-head card-head-danger">
                  <span class="alert-icon" aria-hidden="true">!</span>
                  <h1>Delete this supplier permanently?</h1>
                </div>
                <div class="card-body">
                  <p class="prose">You are about to delete <strong>${model.selected().name()}</strong> (${model.selected().detail().id()}). This cannot be undone and there is no restore window.</p>
                  <div class="card card-clip">
                    <div class="card-head card-head-quiet"><h2 class="text-xs">What happens</h2></div>
                    <ul class="consequences">
                      <li><span class="tag tag-removed">Removed</span><span>${model.selected().docs()} documents, including ${model.selected().detail().inReview()} currently in review</span></li>
                      <li><span class="tag tag-removed">Removed</span><span>${model.selected().detail().contacts()} contacts and their notification preferences</span></li>
                      <li><span class="tag tag-kept">Kept</span><span>${model.selected().detail().audits()} audit entries, held 7 years under your retention policy. They will no longer be linked to a supplier record.</span></li>
                      <li><span class="tag tag-blocked">Blocked</span><span>${model.selected().detail().openOrders()} open purchase orders worth ${model.selected().detail().openOrdersValue()} will lose their supplier reference. Reassign them first if finance needs the link.</span></li>
                    </ul>
                  </div>
                  <form class="stack-sm" action="suppliers-deleted.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
                    <div class="field"><label class="label" for="confirm-name">Type the supplier name to confirm</label>
                      <span class="hint">Copy it exactly: <span class="mono copy-exact">${model.selected().name()}</span></span>
                      <input type="text" id="confirm-name" name="confirm" placeholder="Supplier name" autocomplete="off"></div>
                    <label class="check"><input type="checkbox" name="notified"><span>I have told the supplier owner, ${model.selected().detail().owner()}, that this record is being deleted.</span></label>
                    <div class="form-actions">
                      <button class="btn btn-danger" type="submit">Delete supplier</button>
                      <a class="btn" href="supplier-detail.html">Keep this supplier</a>
                      <span class="when">Or <a href="#">suspend instead</a></span>
                    </div>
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
