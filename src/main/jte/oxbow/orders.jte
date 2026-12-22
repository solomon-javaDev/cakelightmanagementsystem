@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Your orders · ${model.brand()}</title>
      <link rel="stylesheet" href="oxbow.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <header class="site-header">
        <div class="header-inner">
          <a class="logo" href="index.html">${model.brand()}</a>
          <nav class="site-nav" aria-label="Shop">
            <ul class="nav-list">
              <li><a class="nav-link" href="category.html">Coffee</a></li>
              <li><a class="nav-link" href="index.html#gear">Brewing gear</a></li>
            </ul>
          </nav>
          <form class="site-search" aria-label="Site" action="search.html" method="get" role="search">
            <label class="visually-hidden" for="search-top">Search coffee and gear</label>
            <input class="field" id="search-top" type="search" name="q" placeholder="Search">
          </form>
          <p class="header-account"><a class="nav-link" href="orders.html" aria-current="page">Account</a></p>
          <a class="cart-link" href="cart.html">Cart (<span class="cart-count">${model.emptyCartCount()}</span>)</a>
          <button class="menu-button" type="button" popovertarget="menu">Menu</button>
        </div>
        <nav class="menu" id="menu" popover aria-label="Menu">
          <button class="menu-close" type="button" popovertarget="menu" popovertargetaction="hide">Close</button>
          <ul class="menu-list">
            <li><a class="nav-link" href="category.html">Coffee</a></li>
            <li><a class="nav-link" href="index.html#gear">Brewing gear</a></li>
            <li><a class="nav-link" href="orders.html" aria-current="page">Account</a></li>
          </ul>
          <form class="menu-search" aria-label="Menu" action="search.html" method="get" role="search">
            <label class="visually-hidden" for="search-menu">Search coffee and gear</label>
            <input class="field" id="search-menu" type="search" name="q" placeholder="Search coffee and gear">
          </form>
        </nav>
      </header>

      <main class="page" id="main">
        <header class="page-head page-head-account">
          <div>
            <h1 class="page-title">Your orders</h1>
            <p class="page-lede">Signed in as <span class="breakable">${model.customerEmail()}</span></p>
          </div>
          <form method="post" action="sign-in.html">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor<button class="button button-secondary" type="submit">Sign out</button></form>
        </header>
        <div class="table-wrap order-history">
          <table>
            <caption class="visually-hidden">Your orders, newest first</caption>
            <thead>
              <tr>
                <th class="col-number" scope="col">Order</th>
                <th class="col-date" scope="col">Placed</th>
                <th class="col-items" scope="col">Items</th>
                <th class="col-total" scope="col">Total</th>
                <th class="col-status" scope="col">Status</th>
              </tr>
            </thead>
            <tbody>
              @for(var o : model.orders())
                <tr class="order">
                  <td class="col-number"><a class="order-link" href="${o.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : o.url()}">${o.number()}</a></td>
                  <td class="col-date">${o.placedOn()}</td>
                  <td class="col-items">${o.itemCount()}</td>
                  <td class="col-total"><span class="money">${o.totals().total()}</span></td>
                  <td class="col-status"><span class="status${o.statusClass().isEmpty() ? "" : " " + o.statusClass()}">${o.status()}</span>@if(!o.note().isEmpty())<span class="status-note">${o.note()}</span>@endif</td>
                </tr>
              @endfor
            </tbody>
          </table>
        </div>
      </main>

      <footer class="site-footer">
        <div class="footer-inner">
          <p class="footer-address"><span>${model.legalName()}</span> · <span>${model.address()}</span></p>
          <ul class="footer-links">
            <li><a>Shipping</a></li>
            <li><a>Returns</a></li>
            <li><a>Contact</a></li>
          </ul>
          <p class="footer-currency">Prices in US dollars (USD)</p>
        </div>
      </footer>
    </body>
  </html>
