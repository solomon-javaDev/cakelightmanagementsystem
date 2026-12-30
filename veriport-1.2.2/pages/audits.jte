@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Audits — ${model.brand()}</title>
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
            <a href="audits.html" aria-current="page"><span>Audits</span></a>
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
              <li><a href="audits.html" aria-current="page">Audits</a></li>
              <li><a href="team.html">Team</a></li>
              <li><a href="settings.html">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="topbar">
              <h1>Audits</h1>
              <span class="muted tabular">${model.auditsSummary()}</span>
              <div class="grow"><a class="btn btn-primary" href="#">Schedule an audit</a></div>
            </div>
            <div class="content cols">
              <section class="card card-clip">
                <div class="card-head-row">
                  <h2 class="card-title">Upcoming</h2>
                  <span class="muted text-xs">Next six months</span>
                </div>
                @for(var m : model.upcoming())
                  <h3 class="agenda-month${m.late() ? " agenda-late" : ""}"><span>${m.label()}</span><span>${m.count()}</span></h3>
                  <ol class="agenda">
                    @for(var a : m.items())
                      <li class="agenda-item">
                        <time class="agenda-date" datetime="${a.datetime()}"><span class="agenda-day">${a.day()}</span><span class="agenda-sub">${a.sub()}</span></time>
                        <div class="agenda-body">
                          <a class="record trunc" href="supplier-detail.html" title="${a.supplier()}">${a.supplier()}</a>
                          <p class="agenda-meta"><span>${a.kind()}</span>@if(!a.place().isEmpty())<span aria-hidden="true">·</span><span>${a.place()}</span>@endif<span aria-hidden="true">·</span><span>${a.auditor()}</span></p>
                        </div>
                        <span class="badge${a.statusClass().isEmpty() ? "" : " " + a.statusClass()}">${a.status()}</span>
                        @if(!a.note().isEmpty())<p class="agenda-note">${a.note()}</p>@endif
                      </li>
                    @endfor
                  </ol>
                @endfor
              </section>
              <section class="card card-clip">
                <div class="card-head-row">
                  <h2 class="card-title">Completed</h2>
                  <span class="muted text-xs">Last six months</span>
                </div>
                <ol class="agenda">
                  @for(var a : model.completed())
                    <li class="agenda-item">
                      <time class="agenda-date" datetime="${a.datetime()}"><span class="agenda-day">${a.day()}</span><span class="agenda-sub">${a.sub()}</span></time>
                      <div class="agenda-body">
                        <a class="record trunc" href="supplier-detail.html" title="${a.supplier()}">${a.supplier()}</a>
                        <p class="agenda-meta"><span>${a.kind()}</span>@if(!a.place().isEmpty())<span aria-hidden="true">·</span><span>${a.place()}</span>@endif<span aria-hidden="true">·</span><span>${a.auditor()}</span></p>
                      </div>
                      <span class="badge${a.statusClass().isEmpty() ? "" : " " + a.statusClass()}">${a.status()}</span>
                      @if(!a.note().isEmpty())<p class="agenda-note">${a.note()}</p>@endif
                    </li>
                  @endfor
                </ol>
                <div class="card-foot"><a href="#">All completed audits</a></div>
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
