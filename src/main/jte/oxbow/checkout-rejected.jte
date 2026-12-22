@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Checkout: check your address · ${model.brand()}</title>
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
          <li class="step step-current" aria-current="step">Address</li>
          <li class="step">Delivery</li>
          <li class="step">Review and pay</li>
        </ol>
        <p class="glance"><span><span>${model.cart().count()}</span> items</span> <span class="money">${model.cart().totals().total()}</span> <a class="text-link" href="#order-summary">Order summary</a></p>
        <div class="checkout">
          !{var form = model.rejectedAddress();}
          <form class="checkout-form" method="post" action="checkout-delivery.html" novalidate>@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
            <h1 class="checkout-title">Where should we send it?</h1>
            <p class="checkout-account">Have an account? <a class="text-link" href="sign-in.html">Sign in</a> to use your saved address. New here? <a class="text-link" href="register.html">Create an account</a>, or carry on as a guest.</p>
            @if(!form.problems().isEmpty())
              <section class="error-summary" role="alert" aria-labelledby="error-summary-title" tabindex="-1">
                <h2 class="error-summary-title" id="error-summary-title">We can’t use this address yet</h2>
                <p class="error-summary-text">Nothing is lost. Fix these and continue.</p>
                <ul class="error-summary-list">
                  @for(var pr : form.problems())
                    <li><a href="#${pr.target()}">${pr.label()}</a></li>
                  @endfor
                </ul>
              </section>
            @endif
            <fieldset class="form-section">
              <legend class="form-section-title">Contact and delivery address</legend>
              <p class="form-note">We deliver in the United States only.</p>
              <div class="form-row${!form.email().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="email">Email</label>
                <p class="hint" id="email-hint">We send the receipt and tracking here.</p>
                @if(!form.email().error().isEmpty())<p class="field-error" id="email-error">${form.email().error()}</p>@endif
                <input class="field" id="email" type="email" name="email" value="${form.email().value()}" autocomplete="email" required aria-describedby="email-hint${form.email().error().isEmpty() ? "" : " email-error"}" aria-invalid="${form.email().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.name().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="name">Full name</label>
                @if(!form.name().error().isEmpty())<p class="field-error" id="name-error">${form.name().error()}</p>@endif
                <input class="field" id="name" type="text" name="name" value="${form.name().value()}" autocomplete="name" required aria-describedby="${form.name().error().isEmpty() ? null : "name-error"}" aria-invalid="${form.name().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.street().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="street">Street address</label>
                @if(!form.street().error().isEmpty())<p class="field-error" id="street-error">${form.street().error()}</p>@endif
                <input class="field" id="street" type="text" name="street" value="${form.street().value()}" autocomplete="address-line1" required aria-describedby="${form.street().error().isEmpty() ? null : "street-error"}" aria-invalid="${form.street().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.street2().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="street2">Apartment, suite or company <span class="optional">(optional)</span></label>
                @if(!form.street2().error().isEmpty())<p class="field-error" id="street2-error">${form.street2().error()}</p>@endif
                <input class="field" id="street2" type="text" name="street2" value="${form.street2().value()}" autocomplete="address-line2" aria-describedby="${form.street2().error().isEmpty() ? null : "street2-error"}" aria-invalid="${form.street2().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.city().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="city">City</label>
                @if(!form.city().error().isEmpty())<p class="field-error" id="city-error">${form.city().error()}</p>@endif
                <input class="field" id="city" type="text" name="city" value="${form.city().value()}" autocomplete="address-level2" required aria-describedby="${form.city().error().isEmpty() ? null : "city-error"}" aria-invalid="${form.city().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.state().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="state">State</label>
                @if(!form.state().error().isEmpty())<p class="field-error" id="state-error">${form.state().error()}</p>@endif
                <select class="field" id="state" name="state" autocomplete="address-level1" aria-describedby="${form.state().error().isEmpty() ? null : "state-error"}" aria-invalid="${form.state().error().isEmpty() ? null : "true"}">
                  @for(var o : form.state().items())
                    <option value="${o.value()}" selected="${o.chosen()}">${o.label()}</option>
                  @endfor
                </select>
              </div>
              <div class="form-row${!form.zip().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="zip">ZIP code</label>
                @if(!form.zip().error().isEmpty())<p class="field-error" id="zip-error">${form.zip().error()}</p>@endif
                <input class="field" id="zip" type="text" name="zip" value="${form.zip().value()}" autocomplete="postal-code" required inputmode="numeric" aria-describedby="${form.zip().error().isEmpty() ? null : "zip-error"}" aria-invalid="${form.zip().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.phone().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="phone">Phone <span class="optional">(optional)</span></label>
                <p class="hint" id="phone-hint">Only for the carrier, if they can’t find you.</p>
                @if(!form.phone().error().isEmpty())<p class="field-error" id="phone-error">${form.phone().error()}</p>@endif
                <input class="field" id="phone" type="tel" name="phone" value="${form.phone().value()}" autocomplete="tel" aria-describedby="phone-hint${form.phone().error().isEmpty() ? "" : " phone-error"}" aria-invalid="${form.phone().error().isEmpty() ? null : "true"}">
              </div>
            </fieldset>
            <div class="form-actions">
              <button class="button button-primary" type="submit">Continue to delivery</button>
              <a class="text-link" href="cart.html">Back to cart</a>
            </div>
          </form>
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
