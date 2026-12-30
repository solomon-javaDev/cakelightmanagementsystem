@import dev.pressworks.templates.VeriportModel
@param dev.pressworks.templates.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Team — ${model.brand()}</title>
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
              <li><a href="team.html" aria-current="page">Team</a></li>
              <li><a href="settings.html">Settings</a></li>
            </ul>
          </nav>
          <main id="main">
            <div class="topbar">
              <h1>Team</h1>
              <span class="muted tabular">${model.teamSummary()}</span>
              <div class="grow"><a class="btn btn-primary" href="team-invite.html">Invite a teammate</a></div>
            </div>
            <form action="team.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <div class="table-scroll">
                <table class="data">
                  <colgroup><col class="col-person"><col class="col-email"><col class="col-role"><col class="col-access"><col class="col-active"><col class="col-state"><col class="col-row-action"></colgroup>
                  <thead><tr>
                      <th class="pin-start" scope="col">Name</th>
                      <th scope="col">Email</th>
                      <th scope="col">Role</th>
                      <th scope="col">Access</th>
                      <th scope="col">Last active</th>
                      <th scope="col">State</th>
                      <th scope="col"><span class="muted">Action</span></th>
                    </tr></thead>
                  <tbody>
                    @for(var p : model.team())
                      <tr>
                        <td class="pin-start"><span class="person"><span class="avatar" aria-hidden="true">${p.initials()}</span>@if(p.invited())<span class="trunc muted">Not signed up yet</span>@else<span class="trunc">${p.name()}</span>@endif@if(p.you())<span class="you-marker">You</span>@endif</span></td>
                        <td><span class="trunc muted" title="${p.email()}">${p.email()}</span></td>
                        <td>${p.role()}</td>
                        <td class="muted">${p.access()}</td>
                        <td class="muted tabular">${p.lastActive()}</td>
                        <td><span class="badge${p.stateClass().isEmpty() ? "" : " " + p.stateClass()}">${p.state()}</span></td>
                        <td>@if(p.you())<a href="profile.html">Your profile</a>@elseif(p.invited())<button class="link-button" type="submit" name="resend" value="${p.id()}">Resend invite</button>@elseif(p.deactivated())<button class="link-button" type="submit" name="reactivate" value="${p.id()}">Reactivate</button>@endif</td>
                      </tr>
                    @endfor
                  </tbody>
                </table>
              </div>
            </form>
            <div class="content content-narrow">
              <section class="card card-pad">
                <h2 class="card-title-block">What each role can do</h2>
                <dl class="deflist">
                  <div><dt>Admin</dt><dd>Everything a compliance lead can do, plus settings, the team and API keys.</dd></div>
                  <div><dt>Compliance lead</dt><dd>Adds, edits and deletes suppliers, approves documents and schedules audits.</dd></div>
                  <div><dt>Reviewer</dt><dd>Reviews and approves documents for the suppliers they can see. Cannot change supplier records.</dd></div>
                  <div><dt>Viewer</dt><dd>Sees the suppliers they are given and exports reports. Changes nothing.</dd></div>
                </dl>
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
