@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Suppliers — ${model.brand()}</title>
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
            <div class="topbar">
              <h1>Suppliers</h1>
              <span class="muted tabular">0 records</span>
              <div class="grow"><a class="btn btn-primary" href="supplier-new.html">Add supplier</a></div>
            </div>
            <div class="toolbar toolbar-off">
              <input type="search" name="q" placeholder="Filter by name or contact" disabled>
              <div class="filters">
                <span class="filter" aria-disabled="true">Region <span class="caret" aria-hidden="true">▾</span></span>
                <span class="filter" aria-disabled="true">Status <span class="caret" aria-hidden="true">▾</span></span>
                <span class="filter" aria-disabled="true">Risk band <span class="caret" aria-hidden="true">▾</span></span>
              </div>
            </div>
            <div class="table-scroll">
              <table class="data">
                <colgroup><col class="col-select"><col class="col-supplier"><col class="col-contact"><col class="col-region"><col class="col-docs"><col class="col-risk"><col class="col-spend"><col class="col-audit"><col class="col-status"></colgroup>
                <thead><tr>
                    <th class="check-col" scope="col"><input type="checkbox" name="selectAll" aria-label="Select all rows" disabled></th>
                    <th class="pin" scope="col">Supplier</th>
                    <th scope="col">Primary contact</th>
                    <th scope="col">Region</th>
                    <th class="num" scope="col">Docs</th>
                    <th class="num" scope="col">Risk</th>
                    <th class="num" scope="col">Annual spend</th>
                    <th scope="col">Last audit</th>
                    <th scope="col">Status</th>
                  </tr></thead>
                <tbody>
                  @if(model.noSuppliers().isEmpty())
                    <tr><td class="cell-flush" colspan="9">
                        <div class="empty">
                          <div class="empty-figure" aria-hidden="true"><i></i><i></i><i></i><i></i></div>
                          <h2>${model.emptyRegister()}</h2>
                          <p>Add your first supplier and Veriport starts tracking their certificates, expiry dates and audit history. Most teams import an existing list first — a CSV with name, contact email and region is enough to begin.</p>
                          <div class="actions">
                            <a class="btn btn-primary" href="supplier-new.html">Add supplier</a>
                            <a class="btn" href="#">Import a CSV</a>
                          </div>
                          <p class="mt-4"><a href="#">See the CSV column reference</a></p>
                        </div>
                      </td></tr>
                  @endif
                </tbody>
              </table>
            </div>
            <nav class="pager" aria-label="Pagination"><span class="muted tabular">0 of 0</span></nav>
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
