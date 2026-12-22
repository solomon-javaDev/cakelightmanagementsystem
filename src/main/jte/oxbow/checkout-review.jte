@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Checkout: review and pay · ${model.brand()}</title>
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
          <a class="cart-link" href="cart.html">Cart (<span class="cart-count">${model.cartCount()}</span>)</a>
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

      <main class="page page-checkout" id="main">
        <ol class="steps" aria-label="Checkout">
          <li class="step step-done"><a href="checkout.html">Address</a></li>
          <li class="step step-done"><a href="checkout-delivery.html">Delivery</a></li>
          <li class="step step-current" aria-current="step">Review and pay</li>
        </ol>
        <p class="glance"><span><span>${model.cart().count()}</span> items</span> <span class="money">${model.cart().totals().total()}</span> <a class="text-link" href="#order-summary">Order summary</a></p>
        <div class="checkout">
          <div class="checkout-form">
            <h1 class="checkout-title">Check your order, then pay</h1>
            <div class="review">
              <div class="review-row">
                <h2 class="review-label">Contact</h2>
                <p class="review-value breakable">${model.contactEmail()}</p>
                <a class="text-link" href="checkout.html">Change</a>
              </div>
              <div class="review-row">
                <h2 class="review-label">Ship to</h2>
                <address class="address">
                  <span>${model.shipTo().name()}</span>
                  <span>${model.shipTo().street()}</span>
                  @if(!model.shipTo().street2().isEmpty())<span>${model.shipTo().street2()}</span>@endif
                  <span>${model.shipTo().cityLine()}</span>
                </address>
                <a class="text-link" href="checkout.html">Change</a>
              </div>
              <div class="review-row">
                <h2 class="review-label">Delivery</h2>
                <p class="review-value">${model.delivery()}</p>
                <a class="text-link" href="checkout-delivery.html">Change</a>
              </div>
            </div>
            <section class="agree" aria-labelledby="agree-title">
              <h2 class="agree-title" id="agree-title">What you’re agreeing to</h2>
              <p>We roast your coffee to order, so it can’t be returned once it’s opened. Unopened gear can come back within 30 days of delivery. If something arrives wrong, tell us and we’ll put it right.</p>
            </section>
            <form class="pay-form" method="post" action="order-confirmed.html">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <button class="button button-primary button-wide button-large" type="submit">Pay <span class="money">${model.cart().totals().total()}</span></button>
            </form>
            <p class="pay-note">You’ll pay on our payment provider’s secure page. It brings you back here when you’re done. We never see your card number.</p>
          </div>
          <aside class="order-summary" id="order-summary" aria-labelledby="order-summary-title">
            <h2 class="order-summary-title" id="order-summary-title">Order summary</h2>
            <ul class="lines lines-compact">
              @for(var l : model.cart().lines())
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
            !{var t = model.cart().totals();}
            <dl class="totals">
              <div class="total-row"><dt>Subtotal</dt><dd><span class="money">${t.subtotal()}</span></dd></div>
              <div class="total-row"><dt>${t.shippingLabel()}</dt><dd><span class="money">${t.shipping()}</span></dd></div>
              <div class="total-row"><dt>${t.taxLabel()}</dt><dd><span class="money">${t.tax()}</span></dd></div>
              <div class="total-row total-row-grand"><dt>Total</dt><dd><span class="money">${t.total()}</span> <span class="currency">${t.currency()}</span></dd></div>
            </dl>
          </aside>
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
