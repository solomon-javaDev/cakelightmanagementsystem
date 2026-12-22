@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Order placed · ${model.brand()}</title>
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
        <p class="header-account"><a class="nav-link" href="sign-in.html">Account</a></p>
        <a class="cart-link" href="cart.html">Cart (<span class="cart-count">${model.emptyCartCount()}</span>)</a>
        <button class="menu-button" type="button" popovertarget="menu">Menu</button>
      </div>
      <nav class="menu" id="menu" popover aria-label="Menu">
        <button class="menu-close" type="button" popovertarget="menu" popovertargetaction="hide">Close</button>
        <ul class="menu-list">
          <li><a class="nav-link" href="category.html">Coffee</a></li>
          <li><a class="nav-link" href="index.html#gear">Brewing gear</a></li>
          <li><a class="nav-link" href="sign-in.html">Account</a></li>
        </ul>
        <form class="menu-search" aria-label="Menu" action="search.html" method="get" role="search">
          <label class="visually-hidden" for="search-menu">Search coffee and gear</label>
          <input class="field" id="search-menu" type="search" name="q" placeholder="Search coffee and gear">
        </form>
      </nav>
    </header>

    <main class="page" id="main">
      <section class="confirmed" aria-labelledby="confirmed-title">
        <p class="eyebrow">Order <span>${model.placed().number()}</span></p>
        <h1 class="page-title" id="confirmed-title">Thank you, <span>${model.customerFirstName()}</span>. Your order is placed.</h1>
        <p class="page-lede">We’ve emailed a receipt to <span class="breakable">${model.customerEmail()}</span>.</p>
      </section>

      <div class="order-layout">
        <section class="block" aria-labelledby="next-title">
          <h2 class="block-title" id="next-title">What happens next</h2>
          <ol class="timeline">
            @for(var e : model.placed().events())
              <li class="event${e.done() ? " event-done" : ""}${e.current() ? " event-current" : ""}"><p class="event-date">${e.date()}</p><p class="event-text"><span>${e.text()}</span>@if(!e.tracking().isEmpty()) Tracking number <a class="text-link tracking" href="${e.trackingUrl().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : e.trackingUrl()}">${e.tracking()}</a>.@endif</p></li>
            @endfor
          </ol>
        </section>

        <section class="block" aria-labelledby="items-title">
          <h2 class="block-title" id="items-title">Your order</h2>
          <ul class="lines lines-compact">
            @for(var l : model.placed().lines())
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
          !{var t = model.placed().totals();}
          <dl class="totals">
            <div class="total-row"><dt>Subtotal</dt><dd><span class="money">${t.subtotal()}</span></dd></div>
            <div class="total-row"><dt>${t.shippingLabel()}</dt><dd><span class="money">${t.shipping()}</span></dd></div>
            <div class="total-row"><dt>${t.taxLabel()}</dt><dd><span class="money">${t.tax()}</span></dd></div>
            <div class="total-row total-row-grand"><dt>Total</dt><dd><span class="money">${t.total()}</span> <span class="currency">${t.currency()}</span></dd></div>
          </dl>
          <p class="paid-with">Paid with the card ending <span>${model.placed().paidWith()}</span>@if(!model.placed().paidOn().isEmpty()) on <span>${model.placed().paidOn()}</span>@endif.</p>
        </section>

        <section class="block" aria-labelledby="where-title">
          <h2 class="block-title" id="where-title">Delivery</h2>
          <div class="review">
            <div class="review-row">
              <h2 class="review-label">Ship to</h2>
              <address class="address">
                <span>${model.placed().shipTo().name()}</span>
                <span>${model.placed().shipTo().street()}</span>
                @if(!model.placed().shipTo().street2().isEmpty())<span>${model.placed().shipTo().street2()}</span>@endif
                <span>${model.placed().shipTo().cityLine()}</span>
              </address>
            </div>
            <div class="review-row">
              <h2 class="review-label">Shipping</h2>
              <p class="review-value">${model.placed().shipping()}</p>
            </div>
          </div>
        </section>
      </div>

      <p class="page-actions"><a class="button button-primary" href="orders.html">See your orders</a> <a class="button button-secondary" href="category.html">Keep shopping</a></p>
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
