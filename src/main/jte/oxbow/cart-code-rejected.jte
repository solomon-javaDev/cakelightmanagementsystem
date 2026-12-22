@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Discount code not accepted · ${model.brand()}</title>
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

      <main class="page" id="main">
        <header class="page-head">
          <h1 class="page-title">Your cart</h1>
        </header>
        <div class="cart">
          <ul class="lines" aria-label="Items in your cart">
            @for(var l : model.cart().lines())
              <li class="line${l.priceUp() ? " line-price-up" : ""}${l.soldOut() ? " line-sold-out" : ""}">
                <a class="line-photo-link" href="${l.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : l.url()}">@if(!l.photo().isEmpty())<span class="line-photo"><img src="${l.photo()}" alt="${l.photoAlt()}" width="800" height="1000"></span>@else<span class="line-photo line-photo-none"><span class="no-photo">No photo yet</span></span>@endif</a>
                <div class="line-main">
                  <h2 class="line-name"><a href="${l.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : l.url()}">${l.name()}</a></h2>
                  <p class="line-options"><span>${l.options()}</span> · @if(!l.wasPrice().isEmpty())<s class="was"><span class="visually-hidden">Was </span>${l.wasPrice()}</s> @endif<span class="money">${l.unitPrice()}</span> each</p>
                  @if(!l.note().isEmpty())<p class="line-flag">${l.note()}</p>@endif
                  @if(l.soldOut())
                    <div class="line-actions">
                      <form method="post" action="cart.html">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor<input type="hidden" name="line" value="${l.id()}"><input type="hidden" name="quantity" value="0"><button class="button button-secondary button-small" type="submit">Remove to continue</button></form>
                    </div>
                  @else
                    <div class="line-actions">
                      <form class="stepper" method="post" action="cart.html">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
                        <input type="hidden" name="line" value="${l.id()}">
                        <button class="stepper-button" type="submit" name="quantity" value="${l.fewer()}" aria-label="One fewer">−</button>
                        <span class="stepper-value" role="group" aria-label="Quantity"><span>${l.quantity()}</span></span>
                        <button class="stepper-button" type="submit" name="quantity" value="${l.more()}" aria-label="One more">+</button>
                      </form>
                      <form method="post" action="cart.html">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor<input type="hidden" name="line" value="${l.id()}"><input type="hidden" name="quantity" value="0"><button class="link-button" type="submit">Remove</button></form>
                    </div>
                  @endif
                </div>
                <p class="line-total">@if(l.soldOut())<span class="line-excluded">Not included</span>@else<span class="money">${l.total()}</span>@endif</p>
              </li>
            @endfor
          </ul>
          <aside class="summary" aria-labelledby="summary-title">
            <h2 class="visually-hidden" id="summary-title">Order summary</h2>
            !{var t = model.cart().totals();}
            <dl class="totals">
              <div class="total-row"><dt>Subtotal</dt><dd><span class="money">${t.subtotal()}</span></dd></div>
              <div class="total-row"><dt>${t.shippingLabel()}</dt><dd><span class="money">${t.shipping()}</span></dd></div>
              <div class="total-row"><dt>${t.taxLabel()}</dt><dd><span class="money">${t.tax()}</span></dd></div>
              <div class="total-row total-row-grand"><dt>Total</dt><dd><span class="money">${t.total()}</span> <span class="currency">${t.currency()}</span></dd></div>
            </dl>
            @if(!model.cart().freeShippingGap().isEmpty())<p class="free-shipping">Add <span class="money">${model.cart().freeShippingGap()}</span> more for free shipping.</p>@endif
            !{var code = model.rejectedCode();}
            <form class="code-form" method="post" action="cart-code-rejected.html">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <label class="visually-hidden" for="code">Discount code</label>
              <div class="inline-field">
                <input class="field" id="code" name="code" placeholder="Discount code" value="${code.value()}" aria-invalid="${code.error().isEmpty() ? null : "true"}" aria-describedby="${code.error().isEmpty() ? null : "code-error"}">
                <button class="button button-secondary" type="submit">Apply</button>
              </div>
              @if(!code.error().isEmpty())<p class="field-error" id="code-error" role="alert">${code.error()}</p>@endif
            </form>
            @if(!model.cart().blocked().isEmpty())
              <a class="button button-primary button-wide" aria-disabled="true" aria-describedby="checkout-blocked">Go to checkout</a>
              <p class="summary-blocked" id="checkout-blocked">${model.cart().blocked()}</p>
            @else
              <a class="button button-primary button-wide" href="checkout.html">Go to checkout</a>
            @endif
            <p class="summary-note">Shipping and tax are estimates until you enter an address.</p>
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
