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
            @if(model.canCreate())
              <div class="grow"><a class="btn btn-primary" href="/orders/new">Add order</a></div>
            @endif
          </div>
          <div class="content">
            @if(!model.feedbackMessage().isEmpty())
              <p class="flash">${model.feedbackMessage()}</p>
            @endif
            <dl class="stats">
              @for(var stat : model.stats())
                <div class="stat"><dt>${stat.label()}</dt><dd><span class="badge ${stat.badgeClass()}">${stat.count()}</span></dd></div>
              @endfor
            </dl>
            @if(model.orders().isEmpty())
              <section class="card card-pad">
                <p class="muted">No active orders have been recorded.</p>
              </section>
            @else
              <section class="card">
                <div class="table-scroll">
                  <table class="data">
                    <colgroup>
                      <col style="width: 8%">
                      <col style="width: 19%">
                      <col style="width: 16%">
                      <col style="width: 13%">
                      <col style="width: 13%">
                      <col style="width: 13%">
                      <col style="width: 18%">
                    </colgroup>
                    <thead>
                      <tr>
                        <th class="pin" scope="col">ID</th>
                        <th scope="col">Customer</th>
                        <th scope="col">Contact phone</th>
                        <th scope="col">Order date</th>
                        <th scope="col">Delivery date</th>
                        <th scope="col">Status</th>
                        <th scope="col">Actions</th>
                      </tr>
                    </thead>
                    <tbody>
                      @for(var order : model.orders())
                        <tr class="data-row">
                          <td class="pin mono">#${order.id()}</td>
                          <td><span class="trunc">${order.customerName()}</span></td>
                          <td class="muted">${order.contactPhone()}</td>
                          <td class="muted tabular">${order.orderDateFormatted()}</td>
                          <td class="muted tabular">${order.deliveryDateFormatted()}</td>
                          <td>
                            <span class="${order.statusBadgeClass()}">${order.statusDisplayName()}</span>
                            @if(model.canProcess() && !order.nextStatuses().isEmpty())
                              <form action="/orders/${order.id()}/status" method="post">
                                @for(var field : csrf.entrySet())
                                  <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
                                @endfor
                                <select id="status-${order.id()}" name="status"
                                        aria-label="Update status for order ${order.id()}">
                                  @for(var nextStatus : order.nextStatuses())
                                    <option value="${nextStatus.value()}">${nextStatus.label()}</option>
                                  @endfor
                                </select>
                                <button class="btn" type="submit">Update status</button>
                              </form>
                            @endif
                          </td>
                          <td>
                            <div class="row-between">
                              @if(model.canEdit())
                                <a class="btn" href="/orders/${order.id()}/edit">Edit</a>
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
