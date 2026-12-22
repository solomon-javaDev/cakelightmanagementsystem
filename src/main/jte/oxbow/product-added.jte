@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>${model.product().name()} · ${model.brand()}</title>
      <link rel="stylesheet" href="oxbow.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <header class="site-header">
        <div class="header-inner">
          <a class="logo" href="index.html">${model.brand()}</a>
          <nav class="site-nav" aria-label="Shop">
            <ul class="nav-list">
              <li><a class="nav-link" href="category.html" aria-current="page">Coffee</a></li>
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
            <li><a class="nav-link" href="category.html" aria-current="page">Coffee</a></li>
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
        <nav class="breadcrumb" aria-label="Breadcrumb"><a href="${model.product().categoryUrl().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : model.product().categoryUrl()}">${model.product().category()}</a> / <span>${model.product().name()}</span></nav>
        <div class="product">
          <section class="gallery" aria-label="Photos">
            <ul class="gallery-slides" tabindex="0" aria-label="Photos of this product">
              @for(var ph : model.product().photos())
                <li class="gallery-slide" id="${ph.id()}"><span class="gallery-photo"><img src="${ph.src()}" alt="${ph.alt()}" width="800" height="800"></span></li>
              @endfor
            </ul>
            <ul class="gallery-thumbs">
              @for(var ph : model.product().photos())
                <li><a class="gallery-thumb" href="#${ph.id()}"><img src="${ph.src()}" alt="" width="800" height="800"><span class="visually-hidden">${ph.alt()}</span></a></li>
              @endfor
            </ul>
          </section>

          <div class="product-info">
            <section class="notice notice-success" role="status" aria-labelledby="added-title">
              <p class="notice-title" id="added-title">Added to your cart</p>
              <p class="notice-text"><span>${model.added().quantity()}</span> × <span>${model.added().name()}</span>, <span>${model.added().options()}</span>, <span class="money">${model.added().total()}</span>. Your cart has <span>${model.added().cartItems()}</span> items, <span class="money">${model.added().cartSubtotal()}</span> before shipping and tax.</p>
              <p class="notice-actions"><a class="button button-primary" href="checkout.html">Go to checkout</a> <a class="button button-secondary" href="cart.html">View cart</a> <a class="text-link" href="category.html">Keep shopping</a></p>
            </section>
            <h1 class="product-title">${model.product().name()}</h1>
            <p class="product-meta">${model.product().meta()}</p>
            <p class="product-lead-price"><span class="money">${model.product().price()}</span> <span class="unit">${model.product().unit()}</span></p>

            <form class="buy-form" method="post" action="product-added.html">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <fieldset class="options options-weight">
                <legend class="options-legend">Weight</legend>
                @for(var w : model.product().weights())
                  <label class="option${w.soldOut() ? " option-sold-out" : ""}">
                    <input class="option-input" type="radio" name="weight" value="${w.value()}" checked="${w.chosen()}">
                    <span class="option-label">${w.label()}</span>
                    @if(!w.price().isEmpty())<span class="option-price"><span class="money">${w.price()}</span></span>@endif
                    @if(!w.status().isEmpty())<span class="option-status">${w.status()}</span>@endif
                  </label>
                @endfor
              </fieldset>
              <fieldset class="options options-grind">
                <legend class="options-legend">Grind</legend>
                @for(var g : model.product().grinds())
                  <label class="option${g.soldOut() ? " option-sold-out" : ""}">
                    <input class="option-input" type="radio" name="grind" value="${g.value()}" checked="${g.chosen()}">
                    <span class="option-label">${g.label()}</span>
                    @if(!g.status().isEmpty())<span class="option-status">${g.status()}</span>@endif
                  </label>
                @endfor
              </fieldset>
              @if(!model.product().blocked().isEmpty())
                <div class="buy buy-blocked">
                  <p class="buy-blocked-text" id="buy-blocked">${model.product().blocked()}</p>
                  <button class="button button-primary button-wide" type="submit" disabled aria-describedby="buy-blocked">Add to cart</button>
                </div>
              @else
                <div class="buy">
                  <label class="quantity">
                    <span class="visually-hidden">Quantity</span>
                    <input class="field quantity-input" type="number" name="quantity" value="1" min="1" max="20">
                  </label>
                  <button class="button button-primary button-wide" type="submit">Add to cart</button>
                </div>
              @endif
            </form>
            @if(!model.product().soldOutTitle().isEmpty())
              <section class="notice notice-caution" role="status" aria-labelledby="sold-out-title">
                <h2 class="notice-title" id="sold-out-title">${model.product().soldOutTitle()}</h2>
                <p class="notice-text">${model.product().soldOutText()}</p>
                <form class="notify-form" method="post" action="product-sold-out.html">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
                  <label class="notify-label" for="notify-email">${model.product().notifyLabel()}</label>
                  <div class="inline-field">
                    <input class="field" id="notify-email" type="email" name="email" autocomplete="email" placeholder="you@example.com">
                    <button class="button button-secondary" type="submit">Notify me</button>
                  </div>
                </form>
              </section>
            @endif
            @if(!model.product().dispatch().isEmpty())<p class="dispatch"><span>${model.product().dispatch()}</span> Shipping from <span class="money">$6.00</span>, free over <span class="money">$100.00</span>.</p>@endif

            <div class="description">
              <p>${model.product().description()}</p>
              <p class="description-aside">${model.product().pairing()}</p>
            </div>

            <section class="details" aria-labelledby="details-title">
              <h2 class="details-title" id="details-title">Details</h2>
              <dl class="facts">
                @for(var f : model.product().details())
                  <div class="fact"><dt>${f.label()}</dt><dd>${f.value()}</dd></div>
                @endfor
              </dl>
            </section>

            <section class="details" aria-labelledby="returns-title">
              <h2 class="details-title" id="returns-title">Shipping and returns</h2>
              <p class="details-text">Standard shipping is <span class="money">$6.00</span> and takes 3 to 5 business days. Express is <span class="money">$14.00</span> and takes 1 to 2. Orders over <span class="money">$100.00</span> ship free.</p>
              <p class="details-text">We roast to order, so coffee can’t be returned once it’s opened. If something is wrong with it, tell us and we’ll put it right.</p>
            </section>
          </div>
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
