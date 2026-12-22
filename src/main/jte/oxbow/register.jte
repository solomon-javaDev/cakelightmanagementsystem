@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Create an account · ${model.brand()}</title>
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

      <main class="page page-account" id="main">
        <div class="account">
          !{var form = model.registration();}
          <form class="account-form" method="post" action="orders.html" novalidate>@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
            <h1 class="account-title">Create an account</h1>
            <p class="account-lede">It takes a minute. You can do it now or after your first order.</p>
            @if(!form.problems().isEmpty())
              <section class="error-summary" role="alert" aria-labelledby="error-summary-title" tabindex="-1">
                <h2 class="error-summary-title" id="error-summary-title">We can’t create your account yet</h2>
                <p class="error-summary-text">Nothing is lost. Fix these and try again.</p>
                <ul class="error-summary-list">
                  @for(var pr : form.problems())
                    <li><a href="#${pr.target()}">${pr.label()}</a></li>
                  @endfor
                </ul>
              </section>
            @endif
            <div class="form-section">
              <div class="form-row${!form.name().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="name">Full name</label>
                @if(!form.name().error().isEmpty())<p class="field-error" id="name-error">${form.name().error()}</p>@endif
                <input class="field" id="name" type="text" name="name" value="${form.name().value()}" autocomplete="name" required aria-describedby="${form.name().error().isEmpty() ? null : "name-error"}" aria-invalid="${form.name().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.email().error().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="email">Email</label>
                <p class="hint" id="email-hint">You sign in with this. We send receipts and tracking here too.</p>
                @if(!form.email().error().isEmpty())<p class="field-error" id="email-error">${form.email().error()}</p>@endif
                <input class="field" id="email" type="email" name="email" value="${form.email().value()}" autocomplete="email" required aria-describedby="email-hint${form.email().error().isEmpty() ? "" : " email-error"}" aria-invalid="${form.email().error().isEmpty() ? null : "true"}">
              </div>
              <div class="form-row${!form.passwordError().isEmpty() ? " form-row-invalid" : ""}">
                <label class="form-label" for="password">Password</label>
                <p class="hint" id="password-hint">At least 10 characters.</p>
                @if(!form.passwordError().isEmpty())<p class="field-error" id="password-error">${form.passwordError()}</p>@endif
                <input class="field" id="password" type="password" name="password" autocomplete="new-password" required aria-describedby="password-hint${form.passwordError().isEmpty() ? "" : " password-error"}" aria-invalid="${form.passwordError().isEmpty() ? null : "true"}">
              </div>
              <label class="check"><input class="check-input" type="checkbox" name="news" checked="${form.news()}"> Email me the roast of the month. One email, on the first Monday.</label>
            </div>
            <div class="form-actions">
              <button class="button button-primary" type="submit">Create account</button>
              <p>Have an account? <a class="text-link" href="sign-in.html">Sign in</a></p>
            </div>
          </form>
          <aside class="account-aside" aria-labelledby="why-title">
            <h2 class="account-aside-title" id="why-title">With an account</h2>
            <ul class="account-perks">
              <li>Checkout fills in your address and delivery choice.</li>
              <li>Every order is in one place, with its tracking.</li>
              <li>You can see the day each return window closes.</li>
            </ul>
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
