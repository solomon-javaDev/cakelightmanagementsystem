@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Fresh coffee, roasted on Tuesdays · ${model.brand()}</title>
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

    <main class="page page-front" id="main">
      <section class="hero" aria-labelledby="hero-title">
        <div class="hero-text">
          <p class="eyebrow">Roast of the month</p>
          <h1 class="hero-title" id="hero-title">${model.featuredHeadline()}</h1>
          <p class="hero-lede">We roast on Tuesdays and ship on Wednesdays, so your beans are never more than a week old when they arrive.</p>
          <p class="hero-action"><a class="button button-primary" href="${model.featured().url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : model.featured().url()}">View ${model.featured().name()}, from <span class="money">${model.featured().price()}</span></a></p>
        </div>
        <span class="hero-photo"><img src="${model.featured().photo()}" alt="${model.featured().photoAlt()}" width="800" height="1000"></span>
      </section>

      <ul class="promises" aria-label="How we ship">
        <li class="promise"><span class="promise-title">Free shipping over $100</span> <span class="promise-text">Otherwise $6.00, anywhere in the US.</span></li>
        <li class="promise"><span class="promise-title">Roasted Tuesday, shipped Wednesday</span> <span class="promise-text">Order by Monday at 6 pm for this week’s roast.</span></li>
        <li class="promise"><span class="promise-title">30 days to return gear</span> <span class="promise-text">Unopened, with the receipt. Coffee is roasted to order, so it can’t come back once opened.</span></li>
      </ul>

      <section class="shelf" aria-labelledby="coffee-title">
        <div class="shelf-head">
          <h2 class="shelf-title" id="coffee-title">Coffee</h2>
          <a class="text-link" href="category.html">All coffee</a>
        </div>
        <ul class="product-grid" aria-label="Coffee">
          @for(var p : model.featuredCoffee())
            <li class="product-card${p.soldOut() ? " product-card-sold-out" : ""}${p.onSale() ? " product-card-sale" : ""}">
              <a class="product-link" href="${p.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : p.url()}">
                @if(!p.photo().isEmpty())<span class="product-photo"><img src="${p.photo()}" alt="${p.photoAlt()}" width="800" height="1000" loading="lazy"></span>@else<span class="product-photo product-photo-none"><span class="no-photo">No photo yet</span></span>@endif
                @if(p.soldOut())<span class="badge badge-sold-out">Sold out</span>@endif
                @if(p.onSale())<span class="badge badge-sale">Sale</span>@endif
                <span class="product-name">${p.name()}</span>
                @if(!p.notes().isEmpty())<span class="product-notes">${p.notes()}</span>@endif
                <span class="product-price">@if(!p.wasPrice().isEmpty())<s class="was"><span class="visually-hidden">Was </span>${p.wasPrice()}</s> @endif@if(p.fromPrice())from @endif<span class="money">${p.price()}</span></span>
              </a>
            </li>
          @endfor
        </ul>
      </section>

      <section class="shelf" id="gear" aria-labelledby="gear-title">
        <div class="shelf-head">
          <h2 class="shelf-title" id="gear-title">Brewing gear</h2>
        </div>
        <ul class="product-grid" aria-label="Brewing gear">
          @for(var p : model.featuredGear())
            <li class="product-card${p.soldOut() ? " product-card-sold-out" : ""}${p.onSale() ? " product-card-sale" : ""}">
              <a class="product-link" href="${p.url().replaceAll("[^!-~]", "").matches("(?is)javascript:.*") ? "#" : p.url()}">
                @if(!p.photo().isEmpty())<span class="product-photo"><img src="${p.photo()}" alt="${p.photoAlt()}" width="800" height="1000" loading="lazy"></span>@else<span class="product-photo product-photo-none"><span class="no-photo">No photo yet</span></span>@endif
                @if(p.soldOut())<span class="badge badge-sold-out">Sold out</span>@endif
                @if(p.onSale())<span class="badge badge-sale">Sale</span>@endif
                <span class="product-name">${p.name()}</span>
                @if(!p.notes().isEmpty())<span class="product-notes">${p.notes()}</span>@endif
                <span class="product-price">@if(!p.wasPrice().isEmpty())<s class="was"><span class="visually-hidden">Was </span>${p.wasPrice()}</s> @endif@if(p.fromPrice())from @endif<span class="money">${p.price()}</span></span>
              </a>
            </li>
          @endfor
        </ul>
      </section>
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
