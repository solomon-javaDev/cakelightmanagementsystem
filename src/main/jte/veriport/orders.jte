@import io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel
@param OrderDashboardViewModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Orders — ${model.brand()}</title>

    <link rel="stylesheet" href="/veriport/veriport.css">
    <link rel="stylesheet" href="/veriport/notifications.css">

    <!-- Notification Polling and Banner Script -->
    <script>
      window.cakeLightConfig = {
        lastKnownNotificationId: ${model.notifications().isEmpty() ? 0 : model.notifications().getFirst().id()}
      }
    </script>

    <script src="/veriport/notifications.js"></script>
      </head>
  <body>
    <a class="skip" href="#main">Skip to content</a>
    <div id="notification-banner" class="notification-banner" style="display: none;" role="status">
      <span id="notification-banner-text">New order activity.</span>
      <a id="notification-banner-link" href="#">View order</a>
      <button type="button" aria-label="Close banner" onclick="dismissBanner()">&times;</button>
    </div>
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
          <div class="grow" style="display:flex; align-items:center; justify-content:flex-end; gap:8px;">
            @if(model.canCreate())
              <a class="btn btn-primary" href="/orders/new" aria-label="Add order">Add order</a>
            @endif
            <button class="bell-btn" type="button" popovertarget="notifications-popover" aria-label="Notifications">
              <span>🔔</span>
              @if(model.unreadNotificationCount() > 0)
                <span class="bell-badge" id="bell-badge-mobile">${model.unreadNotificationCount()}</span>
              @endif
            </button>
            <button class="avatar" type="button" popovertarget="user-menu" aria-label="Account menu">${model.userInitials()}</button>
          </div>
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
            <a class="range-btn ${"all".equals(model.activeRange()) ? "active" : ""}" href="/orders?range=all">ALL</a>
            <div class="grow">
              <div class="bell-wrap">
                <button class="bell-btn" type="button" popovertarget="notifications-popover" id="bell-toggle" aria-label="Notifications">
                  <span>🔔</span>
                  <span>Alerts</span>
                  <span class="bell-badge" id="bell-badge" style="${model.unreadNotificationCount() > 0 ? "" : "display: none;"}">
                    ${model.unreadNotificationCount()}
                  </span>
                </button>
              </div>
              @if(model.canCreate())
                <a class="btn btn-primary" href="/orders/new">Add order</a>
              @endif
            </div>
          </div>
          <div class="content">
            @if(!model.feedbackMessage().isEmpty())
              <p class="flash">${model.feedbackMessage()}</p>
            @endif

            <!-- BLOCK 1: Status cards with Date Range Selector -->
            <div class="range-strip" aria-label="Order date range filter">
              <span class="muted">Range:</span>
              <a class="range-btn ${"today".equals(model.activeRange()) ? "active" : ""}" href="/orders?range=today${model.activeStatus() != null ? "&status=" + model.activeStatus() : ""}">Today</a>
              <a class="range-btn ${"next_3_days".equals(model.activeRange()) ? "active" : ""}" href="/orders?range=next_3_days${model.activeStatus() != null ? "&status=" + model.activeStatus() : ""}">Next 3 days</a>
              <a class="range-btn ${"this_week".equals(model.activeRange()) ? "active" : ""}" href="/orders?range=this_week${model.activeStatus() != null ? "&status=" + model.activeStatus() : ""}">This week</a>
              <a class="range-btn ${"this_month".equals(model.activeRange()) ? "active" : ""}" href="/orders?range=this_month${model.activeStatus() != null ? "&status=" + model.activeStatus() : ""}">This month</a>
              <form class="range-custom-form" action="/orders" method="get">
                <input type="hidden" name="range" value="custom">
                @if(model.activeStatus() != null)
                  <input type="hidden" name="status" value="${model.activeStatus()}">
                @endif
                <label for="custom-from" class="muted text-xs">From:</label>
                <input id="custom-from" type="date" name="from" value="${"custom".equals(model.activeRange()) ? model.fromDate().toString() : ""}" required>
                <label for="custom-to" class="muted text-xs">To:</label>
                <input id="custom-to" type="date" name="to" value="${"custom".equals(model.activeRange()) ? model.toDate().toString() : ""}" required>
                <button class="btn" type="submit">Filter</button>
              </form>
            </div>

            <dl class="stats">
              @for(var stat : model.stats())
                <a class="stat stat-card-link ${stat.isActive() ? "stat-active" : ""}" href="${stat.filterUrl()}" title="${stat.isActive() ? "Click to clear " + stat.label() + " filter" : "Filter by " + stat.label()}">
                  <dt>${stat.label()}</dt>
                  <dd><span class="badge ${stat.badgeClass()}">${stat.count()}</span></dd>
                </a>
              @endfor
            </dl>

            <!-- BLOCK 2: Due Orders -->
            <div class="section-heading">
              <h2>${"all".equals(model.activeRange()) ? "Orders" : "Due"} (${model.dueOrders().size()})</h2>
              <span class="muted text-xs">Range: ${model.rangeLabel()} • Overdue orders stay on top</span>
            </div>

            @if(model.dueOrders().isEmpty())
              <section class="card card-pad">
                <p class="muted">No due orders found for ${model.rangeLabel()}${model.activeStatus() != null ? " with status " + model.activeStatus() : ""}.</p>
              </section>
            @else
              <section class="card">
                <div class="table-scroll">
                  <table class="data">
                    <colgroup>
                      <col style="width: 6%">
                      <col style="width: 15%">
                      <col style="width: 20%">
                      <col style="width: 9%">
                      <col style="width: 9%">
                      <col style="width: 9%">
                      <col style="width: 11%">
                      <col style="width: 9%">
                      <col style="width: 9%">
                      <col style="width: 8%">
                      <col style="width: 8%">
                    </colgroup>
                    <thead>
                      <tr>
                        <th scope="col">ID</th>
                        <th class="pin" scope="col">Customer</th>
                        <th scope="col">Cake description</th>
                        <th scope="col">Price</th>
                        <th scope="col">Deposit</th>
                        <th scope="col">Balance</th>
                        <th scope="col">Contact phone</th>
                        <th scope="col">Order date</th>
                        <th scope="col">Due date</th>
                        <th scope="col">Status</th>
                        <th scope="col">Actions</th>
                      </tr>
                    </thead>
                    <tbody>
                      @for(var order : model.dueOrders())
                        <tr class="data-row" id="order-${order.id()}">
                          <td class="mono">#${order.id()}</td>
                          <td class="pin"><a class="trunc" href="/orders/${order.id()}"><strong>${order.customerName()}</strong></a></td>
                          <td>
                            <div class="notes-text">${order.cakeDetails().isEmpty() ? "—" : order.cakeDetails()}</div>
                          </td>
                          <td class="tabular">${order.priceFormatted()}</td>
                          <td class="tabular">${order.depositFormatted()}</td>
                          <td class="tabular">${order.balanceFormatted()}</td>
                          <td class="muted">${order.contactPhone()}</td>
                          <td class="muted tabular">${order.orderDateFormatted()}</td>
                          <td class="muted tabular">
                            ${order.deliveryDateFormatted()}
                            @if(order.isOverdue())
                              <span class="badge-overdue">Overdue</span>
                            @endif
                          </td>
                          <td>
                            <span class="${order.statusBadgeClass()}">${order.statusDisplayName()}</span>
                            @if(model.canProcess() && !order.nextStatuses().isEmpty()
                                    && (!"PENDING".equals(order.statusValue()) || model.canConfirm()))
                              <form action="/orders/${order.id()}/status" method="post" style="margin-top: 4px;">
                                @for(var field : csrf.entrySet())
                                  <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
                                @endfor
                                <select id="status-due-${order.id()}" name="status"
                                        aria-label="Update status for order ${order.id()}">
                                  @for(var nextStatus : order.nextStatuses())
                                    <option value="${nextStatus.value()}">${nextStatus.label()}</option>
                                  @endfor
                                </select>
                                <button class="btn" type="submit">Progress</button>
                              </form>
                            @endif
                          </td>
                          <td>
                            <div class="row-between">
                              @if(model.canEdit())
                                <a class="btn" href="/orders/${order.id()}/edit">Edit</a>
                              @endif
                              @if(model.canProcess() && order.canUndo())
                                <form action="/orders/${order.id()}/undo-status" method="post">
                                  @for(var field : csrf.entrySet())
                                    <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
                                  @endfor
                                  <button class="btn" type="submit">Undo</button>
                                </form>
                              @endif
                              @if(model.canDelete())
                                <form action="/orders/${order.id()}/delete" method="post">
                                  @for(var field : csrf.entrySet())
                                    <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
                                  @endfor
                                  <button class="btn btn-danger" type="submit"
                                          onclick="return confirm('Move this order to deleted records?')">Delete</button>
                                </form>
                              @endif
                            </div>
                          </td>
                        </tr>
                      @endfor
                    </tbody>
                  </table>
                </div>
              </section>
            @endif

            <!-- BLOCK 3: Ready Orders -->
            <div class="section-heading">
              <h2>Ready (${model.readyOrders().size()})</h2>
              <span class="muted text-xs">Waiting on customer • Newest status change first</span>
            </div>

            @if(model.readyOrders().isEmpty())
              <section class="card card-pad">
                <p class="muted">No orders are currently waiting in Ready status.</p>
              </section>
            @else
              <section class="card">
                <div class="table-scroll">
                  <table class="data">
                    <colgroup>
                      <col style="width: 6%">
                      <col style="width: 15%">
                      <col style="width: 20%">
                      <col style="width: 9%">
                      <col style="width: 9%">
                      <col style="width: 9%">
                      <col style="width: 11%">
                      <col style="width: 9%">
                      <col style="width: 9%">
                      <col style="width: 8%">
                      <col style="width: 8%">
                    </colgroup>
                    <thead>
                      <tr>
                        <th scope="col">ID</th>
                        <th class="pin" scope="col">Customer</th>
                        <th scope="col">Cake description</th>
                        <th scope="col">Price</th>
                        <th scope="col">Deposit</th>
                        <th scope="col">Balance</th>
                        <th scope="col">Contact phone</th>
                        <th scope="col">Order date</th>
                        <th scope="col">Due date</th>
                        <th scope="col">Status</th>
                        <th scope="col">Actions</th>
                      </tr>
                    </thead>
                    <tbody>
                      @for(var order : model.readyOrders())
                        <tr class="data-row" id="order-${order.id()}">
                          <td class="mono">#${order.id()}</td>
                          <td class="pin"><a class="trunc" href="/orders/${order.id()}"><strong>${order.customerName()}</strong></a></td>
                          <td>
                            <div class="notes-text">${order.cakeDetails().isEmpty() ? "—" : order.cakeDetails()}</div>
                          </td>
                          <td class="tabular">${order.priceFormatted()}</td>
                          <td class="tabular">${order.depositFormatted()}</td>
                          <td class="tabular">${order.balanceFormatted()}</td>
                          <td class="muted">${order.contactPhone()}</td>
                          <td class="muted tabular">${order.orderDateFormatted()}</td>
                          <td class="muted tabular">${order.deliveryDateFormatted()}</td>
                          <td>
                            <span class="${order.statusBadgeClass()}">${order.statusDisplayName()}</span>
                            @if(model.canProcess() && !order.nextStatuses().isEmpty()
                                    && (!"PENDING".equals(order.statusValue()) || model.canConfirm()))
                              <form action="/orders/${order.id()}/status" method="post" style="margin-top: 4px;">
                                @for(var field : csrf.entrySet())
                                  <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
                                @endfor
                                <select id="status-ready-${order.id()}" name="status"
                                        aria-label="Update status for ready order ${order.id()}">
                                  @for(var nextStatus : order.nextStatuses())
                                    <option value="${nextStatus.value()}">${nextStatus.label()}</option>
                                  @endfor
                                </select>
                                <button class="btn" type="submit">Progress</button>
                              </form>
                            @endif
                          </td>
                          <td>
                            <div class="row-between">
                              @if(model.canEdit())
                                <a class="btn" href="/orders/${order.id()}/edit">Edit</a>
                              @endif
                              @if(model.canProcess() && order.canUndo())
                                <form action="/orders/${order.id()}/undo-status" method="post">
                                  @for(var field : csrf.entrySet())
                                    <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
                                  @endfor
                                  <button class="btn" type="submit">Undo</button>
                                </form>
                              @endif
                              @if(model.canDelete())
                                <form action="/orders/${order.id()}/delete" method="post">
                                  @for(var field : csrf.entrySet())
                                    <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
                                  @endfor
                                  <button class="btn btn-danger" type="submit"
                                          onclick="return confirm('Move this order to deleted records?')">Delete</button>
                                </form>
                              @endif
                            </div>
                          </td>
                        </tr>
                      @endfor
                    </tbody>
                  </table>
                </div>
              </section>
            @endif
          </div>
        </main>
      </div>

      <!-- Account Popover Menu -->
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

      <!-- Notifications Popover Layer -->
      <div class="layer notifications-menu" id="notifications-popover" popover aria-label="Notifications">
        <div class="notifications-head">
          <span>Notifications</span>
          <button type="button" onclick="markAllNotificationsRead()">Mark all as read</button>
        </div>
        <ul class="notifications-list" id="notifications-list">
          @if(model.notifications().isEmpty())
            <li class="notifications-empty">No notifications yet.</li>
          @else
            @for(var item : model.notifications())
              <li class="notifications-item" id="notif-item-${item.id()}">
                <a class="notifications-link ${item.read() ? "" : "unread"}" href="/orders/notifications/${item.id()}/open">
                  <div>${item.message()}</div>
                  <div class="notifications-meta">
                    <span>${item.event()}</span>
                    <span>${item.timeAgo()}</span>
                  </div>
                </a>
              </li>
            @endfor
          @endif
        </ul>
      </div>
    </div>

  </body>
</html>
