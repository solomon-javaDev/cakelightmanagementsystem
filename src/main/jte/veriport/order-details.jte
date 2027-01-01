@import io.sol.cakelightmanagementsystem.order.web.OrderRowView
@param OrderRowView order
@param boolean canEdit
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Order #${order.id()} — CakeLight Bakery</title>
    <link rel="stylesheet" href="/veriport/veriport.css">
  </head>
  <body>
    <a class="skip" href="#main">Skip to content</a>
    <div class="app">
      <div class="sidebar" role="banner">
        <a class="brand" href="/orders"><span class="mark" aria-hidden="true">CL</span><span>CakeLight Bakery</span></a>
        <nav class="nav" aria-label="Main">
          <a href="/orders"><span>Orders</span></a>
          <a href="/products/list"><span>Catalogue</span></a>
        </nav>
      </div>
      <div class="main">
        <div class="topbar-mobile">
          <a class="brand" href="/orders"><span class="mark" aria-hidden="true">CL</span><span>CakeLight Bakery</span></a>
        </div>
        <nav class="nav-strip" aria-label="Main">
          <ul>
            <li><a href="/orders">Orders</a></li>
            <li><a href="/products/list">Catalogue</a></li>
          </ul>
        </nav>
        <main id="main">
          <div class="topbar">
            <h1>Order #${order.id()}</h1>
            <div class="grow">
              <a class="btn" href="/orders">Back to orders</a>
              @if(canEdit)
                <a class="btn btn-primary" href="/orders/${order.id()}/edit">Edit order</a>
              @endif
            </div>
          </div>
          <div class="content">
            <section class="card card-pad">
              <h2 class="card-title-block">${order.customerName()}</h2>
              <dl class="deflist">
                <div><dt>Contact phone</dt><dd>${order.contactPhone()}</dd></div>
                <div><dt>Price</dt><dd class="tabular">${order.priceFormatted()}</dd></div>
                <div><dt>Price</dt><dd class="tabular">${order.depositFormatted()}</dd></div>
                <div><dt>Order date</dt><dd class="tabular">${order.orderDateFormatted()}</dd></div>
                <div><dt>Delivery date</dt><dd class="tabular">${order.deliveryDateFormatted()}</dd></div>
                <div><dt>Status</dt><dd><span class="${order.statusBadgeClass()}">${order.statusDisplayName()}</span></dd></div>
                <div><dt>Cake description</dt><dd>${order.cakeDetails().isEmpty() ? "—" : order.cakeDetails()}</dd></div>
              </dl>
            </section>
          </div>
        </main>
      </div>
    </div>
  </body>
</html>
