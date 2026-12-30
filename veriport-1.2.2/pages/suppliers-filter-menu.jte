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
              <span class="muted tabular">${model.recordCount()}</span>
              <div class="grow"><a class="btn btn-primary" href="supplier-new.html">Add supplier</a></div>
            </div>
            <form class="toolbar" action="suppliers.html" method="get">
              <input type="search" name="q" placeholder="Filter by name or contact" aria-label="Filter by name or contact">
              <div class="filters">
                <div class="menu-anchor">
                  <button class="filter" type="button" popovertarget="region-filter">Region <span class="caret" aria-hidden="true">▾</span></button>
                  <div class="layer filter-layer" id="region-filter" popover role="group" aria-label="Filter by region">
                    <div class="menu-head">Region <span>4 of 4 shown</span></div>
                    <div class="menu-list">
                      <label><input type="checkbox" name="region" value="emea" checked><span>EMEA</span><span class="count">186</span></label>
                      <label><input type="checkbox" name="region" value="apac"><span>APAC</span><span class="count">124</span></label>
                      <label><input type="checkbox" name="region" value="na"><span>North America</span><span class="count">71</span></label>
                      <label><input type="checkbox" name="region" value="latam"><span>LATAM</span><span class="count">31</span></label>
                    </div>
                    <div class="menu-foot">
                      <button class="btn btn-primary" type="submit">Apply</button>
                      <button class="btn" type="button" popovertarget="region-filter" popovertargetaction="hide">Cancel</button>
                      <a class="link-quiet push-right" href="?region=all">Select all</a>
                    </div>
                  </div>
                </div>
                <a class="filter" href="#">Status <span class="caret" aria-hidden="true">▾</span></a>
                <a class="filter" href="#">Risk band <span class="caret" aria-hidden="true">▾</span></a>
              </div>
              <span class="chip">Region: EMEA <a href="suppliers.html" aria-label="Remove region filter">×</a></span>
              <a class="link-quiet push-right" href="suppliers.html">Clear filters</a>
            </form>
            <form action="#" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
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
                    @for(var s : model.unselected())
                      <tr class="data-row${s.selected() ? " selected" : ""}${s.highlighted() ? " data-row-new" : ""}">
                        <td class="check-col"><input type="checkbox" name="ids" aria-label="Select ${s.name()}" checked="${s.selected()}"></td>
                        <td class="pin"><a class="record trunc" href="supplier-detail.html" title="${s.name()}">${s.name()}</a></td>
                        <td><span class="trunc muted" title="${s.contact()}">${s.contact()}</span></td>
                        <td class="muted">${s.region()}</td>
                        <td class="num">${s.docs()}</td>
                        <td class="num${s.riskBand().isEmpty() ? "" : " " + s.riskBand()}">${s.risk()}</td>
                        <td class="num">${s.spend()}</td>
                        <td class="muted tabular">${s.audit()}</td>
                        <td><span class="badge${s.statusClass().isEmpty() ? "" : " " + s.statusClass()}">${s.status()}</span></td>
                      </tr>
                    @endfor
                  </tbody>
                </table>
              </div>
            </form>
            <nav class="pager" aria-label="Pagination">
              <span class="muted tabular">${model.pageRange()}</span>
              <label>Rows <select name="per_page"><option>8</option><option>25</option><option>50</option></select></label>
              <span class="muted spacer min-w-0"></span>
              <div class="pages">
                <span role="link" aria-disabled="true" aria-label="Previous page, unavailable">‹</span>
                <a href="?page=1" aria-current="page">1</a>
                <a href="?page=2">2</a>
                <a href="?page=3">3</a>
                <span class="gap" aria-hidden="true">…</span>
                <a href="?page=52">52</a>
                <a href="?page=2" aria-label="Next page">›</a>
              </div>
            </nav>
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
