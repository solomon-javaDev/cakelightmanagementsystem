@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Sign in · ${model.brand()}</title>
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
          <p class="header-account"><a class="nav-link" href="sign-in.html" aria-current="page">Account</a></p>
          <a class="cart-link" href="cart.html">Cart (<span class="cart-count">${model.cartCount()}</span>)</a>
          <button class="menu-button" type="button" popovertarget="menu">Menu</button>
        </div>
        <nav class="menu" id="menu" popover aria-label="Menu">
          <button class="menu-close" type="button" popovertarget="menu" popovertargetaction="hide">Close</button>
          <ul class="menu-list">
            <li><a class="nav-link" href="category.html">Coffee</a></li>
            <li><a class="nav-link" href="index.html#gear">Brewing gear</a></li>
            <li><a class="nav-link" href="sign-in.html" aria-current="page">Account</a></li>
          </ul>
          <form class="menu-search" aria-label="Menu" action="search.html" method="get" role="search">
            <label class="visually-hidden" for="search-menu">Search coffee and gear</label>
            <input class="field" id="search-menu" type="search" name="q" placeholder="Search coffee and gear">
          </form>
        </nav>
      </header>

      <main class="page page-account" id="main">
        <div class="account">
          !{var form = model.signIn();}
          <form class="account-form" method="post" action="orders.html" novalidate>@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
            <h1 class="account-title">Sign in</h1>
            <p class="account-lede">See your orders, follow a parcel and check out with your address filled in.</p>
            @if(!form.notice().isEmpty())<p class="notice notice-success" role="status">${form.notice()}</p>@endif
            @if(!form.problem().isEmpty())
              <section class="error-summary" role="alert" aria-labelledby="error-summary-title" tabindex="-1">
                <h2 class="error-summary-title" id="error-summary-title">We couldn’t sign you in</h2>
                <p class="error-summary-text">${form.problem()}</p>
              </section>
            @endif
            <div class="form-section">
              <div class="form-row${!form.email().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="email">Email</label>
                @if(!form.email().error().isEmpty())<p class="field-error" id="email-error">${form.email().error()}</p>@endif
                <input class="field" id="email" type="email" name="email" value="${form.email().value()}" autocomplete="username" required aria-describedby="${form.email().error().isEmpty() ? null : "email-error"}" aria-invalid="${form.email().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.passwordError().isEmpty() ? " form-row-invalid" : ""}">
                <p class="form-label-row"><label class="form-label" for="password">Password</label> <a class="text-link" href="forgot-password.html">Forgot your password?</a></p>
                @if(!form.passwordError().isEmpty())<p class="field-error" id="password-error">${form.passwordError()}</p>@endif
                <input class="field" id="password" type="password" name="password" autocomplete="current-password" required aria-describedby="${form.passwordError().isEmpty() ? null : "password-error"}" aria-invalid="${form.passwordError().isEmpty() ? null : "true"}">
              </div>
              <label class="check"><input class="check-input" type="checkbox" name="remember"> Keep me signed in on this device</label>
            </div>
            <div class="form-actions">
              <button class="button button-primary" type="submit">Sign in</button>
            </div>
          </form>
          <aside class="account-aside" aria-labelledby="new-here-title">
            <h2 class="account-aside-title" id="new-here-title">New here?</h2>
            <p class="account-aside-text">An account keeps your address for next time and every order in one place.</p>
            <p class="account-aside-action"><a class="button button-secondary" href="register.html">Create an account</a></p>
            <p class="hint">You don’t need one to order. <a class="text-link" href="checkout.html">Check out as a guest</a>.</p>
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
