@import io.sol.cakelightmanagementsystem.order.controller.OrderDashboardViewModel
@param io.sol.cakelightmanagementsystem.order.controller.OrderDashboardViewModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Orders — ${model.brand()}</title>
    <link rel="stylesheet" href="/veriport/veriport.css">
  </head>
  <body>
    <a class="skip" href="#main">Skip to content</a>
    <div class="app">
      <div class="sidebar" role="banner">
        <a class="brand" href="/orders"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
        <nav class="nav" aria-label="Main">
          <a href="/orders" aria-current="page"><span>Orders</span></a>
          <a href="/products/list"><span>Catalogue</span></a>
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
        <div class="topbar-mobile">
          <a class="brand" href="/orders"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
          <button class="avatar" type="button" popovertarget="user-menu" aria-label="Account menu">${model.userInitials()}</button>
        </div>
        <nav class="nav-strip" aria-label="Main">
          <ul>
            <li><a href="/orders" aria-current="page">Orders</a></li>
            <li><a href="/products/list">Catalogue</a></li>
          </ul>
        </nav>
        <main id="main">
          <div class="topbar">
            <h1>Orders</h1>
            <span class="muted tabular">${model.recordCount()}</span>
            <div class="grow"><a class="btn btn-primary" href="/orders/new">Add order</a></div>
          </div>

          @if(model.stats() != null && !model.stats().isEmpty())
            <div class="stat-grid" style="display: grid; grid-template-columns: repeat(auto-fit, minmax(140px, 1fr)); gap: 1rem; margin-bottom: 1.5rem;">
              @for(var stat : model.stats())
                <div class="card" style="padding: 1rem; border: 1px solid var(--border, #e2e8f0); border-radius: var(--radius, 6px); background: var(--bg-surface, #ffffff);">
                  <div class="muted" style="font-size: 0.8125rem; font-weight: 500; margin-bottom: 0.25rem;">${stat.label()}</div>
                  <div style="font-size: 1.5rem; font-weight: 700; line-height: 1;">${stat.count()}</div>
                </div>
              @endfor
            </div>
          @endif

          <form class="toolbar" action="/orders" method="get">
            <input type="search" name="q" placeholder="Filter by customer name or phone" aria-label="Filter by customer name or phone">
            <div class="filters">
              <a class="filter" href="/orders">All Statuses <span class="caret" aria-hidden="true">▾</span></a>
            </div>
            <a class="link-quiet push-right" href="/orders">Reset</a>
          </form>

          @if(model.orders().isEmpty())
            <div class="card" style="padding: 2.5rem; text-align: center; border: 1px dashed var(--border, #cbd5e1); border-radius: 6px; margin-top: 1rem;">
              <p class="muted" style="margin-bottom: 1rem;">No orders found in the system.</p>
              <a class="btn btn-primary" href="/orders/new">Create First Order</a>
            </div>
          @else
            <form action="#" method="post">
              @for(var field : csrf.entrySet())
                <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
              @endfor
              <div class="table-scroll">
                <table class="data">
                  <thead>
                    <tr>
                      <th class="pin" scope="col">Order ID</th>
                      <th scope="col">Customer Name</th>
                      <th scope="col">Contact Phone</th>
                      <th scope="col">Order Date</th>
                      <th scope="col">Delivery Date</th>
                      <th scope="col">Status</th>
                      <th scope="col" style="text-align: right;">Actions</th>
                    </tr>
                  </thead>
                  <tbody>
                    @for(var o : model.orders())
                      <tr class="data-row">
                        <td class="pin"><a class="record" href="/orders/${o.id()}">#${o.id()}</a></td>
                        <td><strong>${o.customerName()}</strong></td>
                        <td class="muted">${o.contactPhone()}</td>
                        <td class="muted tabular">${o.orderDateFormatted()}</td>
                        <td class="muted tabular">${o.deliveryDateFormatted()}</td>
                        <td><span class="${o.statusBadgeClass()}">${o.statusDisplayName()}</span></td>
                        <td style="text-align: right;"><a class="btn btn-secondary" style="padding: 0.25rem 0.625rem; font-size: 0.8125rem;" href="/orders/${o.id()}">View</a></td>
                      </tr>
                    @endfor
                  </tbody>
                </table>
              </div>
            </form>
          @endif
        </main>
      </div>
      <nav class="layer user-menu" id="user-menu" popover aria-label="Account">
        <div class="user-menu-head"><strong>${model.userName()}</strong><span class="trunc">${model.userRole()}</span></div>
        <ul class="user-menu-list">
          <li><a href="/orders">Orders</a></li>
          <li><a href="/products/list">Catalogue</a></li>
        </ul>
        <form class="user-menu-foot" action="/logout" method="post">
          @for(var field : csrf.entrySet())
            <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
          @endfor
          <button type="submit">Sign out</button>
        </form>
      </nav>
    </div>
  </body>
</html>
