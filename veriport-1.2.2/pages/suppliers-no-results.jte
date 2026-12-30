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
              <span class="muted tabular">412 records · 0 shown</span>
              <div class="grow"><a class="btn btn-primary" href="supplier-new.html">Add supplier</a></div>
            </div>
            <form class="toolbar" action="suppliers.html" method="get">
              <input type="search" name="q" value="halvorsen" aria-label="Filter by name or contact">
              <span class="chip">Region: LATAM <a href="suppliers.html" aria-label="Remove region filter">×</a></span>
              <span class="chip">Risk: above 80 <a href="suppliers.html" aria-label="Remove risk filter">×</a></span>
              <a class="link-quiet push-right" href="suppliers.html">Clear filters</a>
            </form>
            <div class="table-scroll">
              <table class="data">
                <colgroup><col class="col-select"><col class="col-supplier"><col class="col-contact"><col class="col-region"><col class="col-docs"><col class="col-risk"><col class="col-spend"><col class="col-audit"><col class="col-status"></colgroup>
                <thead><tr>
                    <th class="check-col" scope="col"><input type="checkbox" name="selectAll" aria-label="Select all rows on this page"></th>
                    <th class="pin" scope="col" aria-sort="ascending"><a href="?sort=name&amp;dir=desc">Supplier <span class="dir" aria-hidden="true">↑</span></a></th>
                    <th scope="col"><a href="?sort=contact">Primary contact</a></th>
                    <th scope="col"><a href="?sort=region">Region</a></th>
                    <th class="num" scope="col"><a href="?sort=docs">Docs</a></th>
                    <th class="num" scope="col"><a href="?sort=risk">Risk</a></th>
                    <th class="num" scope="col"><a href="?sort=spend">Annual spend</a></th>
                    <th scope="col"><a href="?sort=audit">Last audit</a></th>
                    <th scope="col">Status</th>
                  </tr></thead>
                <tbody>
                  @if(model.noSuppliers().isEmpty())
                    <tr><td class="cell-flush" colspan="9">
                        <div class="empty">
                          <h2>${model.noResults()}</h2>
                          <p>You are searching “halvorsen” in LATAM with a risk score above 80. Halvorsen Marine AS is on the register, but it sits in EMEA. Drop a filter to widen the search.</p>
                          <div class="actions">
                            <a class="btn" href="?q=halvorsen">Search all regions</a>
                            <a class="btn" href="suppliers.html">Clear all filters</a>
                          </div>
                        </div>
                      </td></tr>
                  @endif
                </tbody>
              </table>
            </div>
            <nav class="pager" aria-label="Pagination"><span class="muted tabular">0 of 412 shown</span></nav>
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
