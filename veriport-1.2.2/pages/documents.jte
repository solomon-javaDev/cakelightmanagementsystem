@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Documents — ${model.brand()}</title>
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
            <a href="documents.html" aria-current="page"><span>Documents</span>@if(!model.documentsDue().isEmpty())<span class="pill-count">${model.documentsDue()}</span>@endif</a>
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
              <li><a href="documents.html" aria-current="page">Documents@if(!model.documentsDue().isEmpty()) <span class="pill-count">${model.documentsDue()}</span>@endif</a></li>
              <li><a href="audits.html">Audits</a></li>
              <li><a href="team.html">Team</a></li>
              <li><a href="settings.html">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="topbar">
              <h1>Documents</h1>
              <span class="muted tabular">${model.documentsOnFile()} on file</span>
              <div class="grow"><a class="btn" href="#">Export CSV</a></div>
            </div>
            <nav class="tabs view-tabs" aria-label="Document views">
              <a href="documents.html" aria-current="page">Expiring in 30 days <span class="n">${model.documentsDue()}</span></a>
              <a href="?state=review">In review <span class="n">${model.documentsInReview()}</span></a>
              <a href="?state=expired">Expired <span class="n">${model.documentsExpired()}</span></a>
              <a href="?state=all">All <span class="n">${model.documentsOnFile()}</span></a>
            </nav>
            <form class="toolbar" action="documents.html" method="get">
              <input type="search" name="q" placeholder="Filter by file or supplier" aria-label="Filter by file or supplier">
              <div class="filters">
                <a class="filter" href="#">Type <span class="caret" aria-hidden="true">▾</span></a>
                <a class="filter" href="#">Region <span class="caret" aria-hidden="true">▾</span></a>
                <a class="filter" href="#">Uploaded by <span class="caret" aria-hidden="true">▾</span></a>
              </div>
              <span class="muted text-xs push-right">Soonest first</span>
            </form>
            <form action="#" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <div class="table-scroll">
                <table class="data">
                  <colgroup><col class="col-select"><col class="col-doc-file"><col class="col-doc-supplier"><col class="col-doc-type"><col class="col-doc-state"><col class="col-doc-expiry"><col class="col-doc-left"><col class="col-doc-uploader"></colgroup>
                  <thead><tr>
                      <th class="check-col" scope="col"><input type="checkbox" name="selectAll" aria-label="Select all rows on this page"></th>
                      <th class="pin" scope="col"><a href="?sort=file">Document</a></th>
                      <th scope="col"><a href="?sort=supplier">Supplier</a></th>
                      <th scope="col"><a href="?sort=type">Type</a></th>
                      <th scope="col">State</th>
                      <th class="num" scope="col" aria-sort="ascending"><a href="?sort=expiry&amp;dir=desc">Expires <span class="dir" aria-hidden="true">↑</span></a></th>
                      <th class="num" scope="col">Left</th>
                      <th scope="col"><a href="?sort=uploader">Uploaded by</a></th>
                    </tr></thead>
                  <tbody>
                    @for(var d : model.dueDocuments())
                      <tr>
                        <td class="check-col"><input type="checkbox" name="ids" aria-label="Select ${d.name()}"></td>
                        <td class="pin"><a class="record trunc" href="#" title="${d.name()}">${d.name()}</a></td>
                        <td><a class="link-quiet trunc" href="supplier-detail.html" title="${d.supplier()}">${d.supplier()}</a></td>
                        <td class="muted">${d.type()}</td>
                        <td><span class="badge${d.stateClass().isEmpty() ? "" : " " + d.stateClass()}">${d.state()}</span></td>
                        <td class="num${d.expiresClass().isEmpty() ? "" : " " + d.expiresClass()}">${d.expires()}</td>
                        <td class="num muted">${d.left()}</td>
                        <td><span class="trunc muted" title="${d.uploadedBy()}">${d.uploadedBy()}</span></td>
                      </tr>
                    @endfor
                  </tbody>
                </table>
              </div>
            </form>
            <nav class="pager" aria-label="Pagination">
              <span class="muted tabular">${model.dueRange()}</span>
              <label>Rows <select name="per_page"><option>8</option><option>25</option><option>50</option></select></label>
              <span class="muted spacer min-w-0"></span>
              <div class="pages">
                <span role="link" aria-disabled="true" aria-label="Previous page, unavailable">‹</span>
                <a href="?page=1" aria-current="page">1</a>
                <a href="?page=2">2</a>
                <a href="?page=3">3</a>
                <span class="gap" aria-hidden="true">…</span>
                <a href="?page=6">6</a>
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
