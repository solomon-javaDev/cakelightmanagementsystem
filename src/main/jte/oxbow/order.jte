@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Order ${model.shipped().number()} · ${model.brand()}</title>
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
      <nav class="breadcrumb" aria-label="Breadcrumb"><a href="orders.html">Your orders</a> / <span>${model.shipped().number()}</span></nav>
      <header class="page-head">
        <h1 class="page-title">Order <span>${model.shipped().number()}</span></h1>
        <p class="page-lede"><span class="status${model.shipped().statusClass().isEmpty() ? "" : " " + model.shipped().statusClass()}">${model.shipped().status()}</span> <span>${model.shipped().summary()}</span></p>
      </header>

      <div class="order-layout">
        <section class="block" aria-labelledby="where-now-title">
          <h2 class="block-title" id="where-now-title">Where it is</h2>
          <ol class="timeline">
            @for(var e : model.shipped().events())
              <li class="event${e.done() ? " event-done" : ""}${e.current() ? " event-current" : ""}"><p class="event-date">${e.date()}</p><p class="event-text"><span>${e.text()}</span>@if(!e.tracking().isEmpty()) Tracking number <a class="text-link tracking" href="${e.trackingUrl().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : e.trackingUrl()}">${e.tracking()}</a>.@endif</p></li>
            @endfor
          </ol>
        </section>

        <section class="block" aria-labelledby="items-title">
          <h2 class="block-title" id="items-title">What you ordered</h2>
          <ul class="lines lines-compact">
            @for(var l : model.shipped().lines())
              <li class="line">
                @if(!l.photo().isEmpty())<span class="line-photo"><img src="${l.photo()}" alt="${l.photoAlt()}" width="800" height="1000"></span>@else<span class="line-photo line-photo-none"><span class="no-photo">No photo yet</span></span>@endif
                <div class="line-main">
                  <p class="line-name">${l.name()}</p>
                  <p class="line-options"><span>${l.options()}</span> · <span>${l.quantity()}</span> × <span class="money">${l.unitPrice()}</span></p>
                </div>
                <p class="line-total"><span class="money">${l.total()}</span></p>
              </li>
            @endfor
          </ul>
          !{var t = model.shipped().totals();}
          <dl class="totals">
            <div class="total-row"><dt>Subtotal</dt><dd><span class="money">${t.subtotal()}</span></dd></div>
            <div class="total-row"><dt>${t.shippingLabel()}</dt><dd><span class="money">${t.shipping()}</span></dd></div>
            <div class="total-row"><dt>${t.taxLabel()}</dt><dd><span class="money">${t.tax()}</span></dd></div>
            <div class="total-row total-row-grand"><dt>Total</dt><dd><span class="money">${t.total()}</span> <span class="currency">${t.currency()}</span></dd></div>
          </dl>
          <p class="paid-with">Paid with the card ending <span>${model.shipped().paidWith()}</span>@if(!model.shipped().paidOn().isEmpty()) on <span>${model.shipped().paidOn()}</span>@endif.</p>
        </section>

        <section class="block" aria-labelledby="where-title">
          <h2 class="block-title" id="where-title">Delivery and returns</h2>
          <div class="review">
            <div class="review-row">
              <h2 class="review-label">Ship to</h2>
              <address class="address">
                <span>${model.shipped().shipTo().name()}</span>
                <span>${model.shipped().shipTo().street()}</span>
                @if(!model.shipped().shipTo().street2().isEmpty())<span>${model.shipped().shipTo().street2()}</span>@endif
                <span>${model.shipped().shipTo().cityLine()}</span>
              </address>
            </div>
            <div class="review-row">
              <h2 class="review-label">Returns</h2>
              <p class="review-value">Unopened gear can come back until <strong>${model.shipped().returnsBy()}</strong>, 30 days after it arrives. Coffee can’t be returned once opened. If something is wrong with it, reply to your order email.</p>
            </div>
          </div>
        </section>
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
