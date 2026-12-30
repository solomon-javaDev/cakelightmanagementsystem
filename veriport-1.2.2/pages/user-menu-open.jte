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
              <li><a href="overview.html" aria-current="page">Overview</a></li>
              <li><a href="suppliers.html">Suppliers</a></li>
              <li><a href="documents.html">Documents@if(!model.documentsDue().isEmpty()) <span class="pill-count">${model.documentsDue()}</span>@endif</a></li>
              <li><a href="audits.html">Audits</a></li>
              <li><a href="team.html">Team</a></li>
              <li><a href="settings.html">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="topbar">
              <h1>Overview</h1>
              <div class="grow">
                <input class="search-wide" type="search" name="q" placeholder="Search suppliers, documents" aria-label="Search suppliers, documents">
                <a class="btn btn-primary" href="supplier-new.html">Add supplier</a>
              </div>
            </div>
            <div class="content">
              <dl class="stats">
                @for(var st : model.stats())
                  <div class="stat"><dt>${st.label()}</dt><dd><span>${st.value()}</span><span class="delta${st.deltaClass().isEmpty() ? "" : " " + st.deltaClass()}">${st.delta()}</span></dd></div>
                @endfor
              </dl>
              <div class="cols">
                <section class="card card-pad-chart">
                  <div class="row-between">
                    <h2 class="card-title">Documents verified per week</h2>
                    <span class="muted text-xs">Last 12 weeks</span>
                  </div>
                  <svg class="chart" viewBox="0 0 640 200" role="img" aria-label="Documents verified per week, rising from 118 in week one to 268 in week twelve">
                    <g class="grid"><line x1="0" y1="10" x2="640" y2="10"/><line x1="0" y1="57" x2="640" y2="57"/><line x1="0" y1="104" x2="640" y2="104"/><line x1="0" y1="151" x2="640" y2="151"/></g>
                    <line class="axis" x1="0" y1="170" x2="640" y2="170"/>
                    <polygon class="area" points="0,103 58,89 116,95 175,75 233,81 291,62 349,53 407,64 465,44 524,31 582,37 640,17 640,170 0,170"/>
                    <polyline class="line" points="0,103 58,89 116,95 175,75 233,81 291,62 349,53 407,64 465,44 524,31 582,37 640,17"/>
                    <circle class="dot" cx="640" cy="17" r="3.5"/>
                    <text x="0" y="188">Jun 15</text><text x="291" y="188" text-anchor="middle">Jul 27</text><text x="640" y="188" text-anchor="end">Aug 31</text>
                  </svg>
                </section>
                <section class="card">
                  <h2 class="card-title-inset">Recent activity</h2>
                  <ul class="feed">
                    @for(var a : model.activity())
                      <li><p>@if(!a.actor().isEmpty())<strong>${a.actor()}</strong> @endif@if(!a.subject().isEmpty())<span class="trunc" title="${a.subject()}">${a.subject()}</span> @endif${a.action()}@if(!a.object().isEmpty()) <span class="trunc" title="${a.object()}">${a.object()}</span>@endif</p><time datetime="${a.datetime()}">${a.when()}</time></li>
                    @endfor
                  </ul>
                  <div class="card-foot"><a href="#">All activity</a></div>
                </section>
              </div>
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
