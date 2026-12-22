@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Reset your password · ${model.brand()}</title>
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
        !{var form = model.resetRequest();}
        <form class="account-form" method="post" action="sign-in.html" novalidate>@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
          <h1 class="account-title">Reset your password</h1>
          <p class="account-lede">Enter the email you signed up with. We’ll send a link to choose a new password. It works once, for the next hour.</p>
          <div class="form-section">
            <div class="form-row${!form.email().error().isEmpty() ? " form-row-invalid" : ""}">
              <label class="form-label" for="email">Email</label>
              @if(!form.email().error().isEmpty())<p class="field-error" id="email-error">${form.email().error()}</p>@endif
              <input class="field" id="email" type="email" name="email" value="${form.email().value()}" autocomplete="username" required aria-describedby="${form.email().error().isEmpty() ? null : "email-error"}" aria-invalid="${form.email().error().isEmpty() ? null : "true"}">
            </div>
          </div>
          <div class="form-actions">
            <button class="button button-primary" type="submit">Send the link</button>
            <a class="text-link" href="sign-in.html">Back to sign in</a>
          </div>
          <p class="hint account-note">No email after a few minutes? Check your spam folder. We only send the link if the address has an account.</p>
        </form>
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
