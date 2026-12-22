@import io.sol.cakelightmanagementsystem.OxbowModel
@param io.sol.cakelightmanagementsystem.OxbowModel model
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Search: ${model.emptyQuery()} · ${model.brand()}</title>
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
        <h1 class="page-title">Search</h1>
      </header>
      <form class="search-page-form" action="search.html" method="get" role="search">
        <label class="visually-hidden" for="search-page">Search coffee and gear</label>
        <input class="field" id="search-page" type="search" name="q" value="${model.emptyQuery()}">
        <button class="button button-secondary" type="submit">Search</button>
      </form>
      <section class="empty" aria-labelledby="empty-title">
        <h2 class="empty-title" id="empty-title">Nothing matches “<span>${model.emptyQuery()}</span>”</h2>
        <p class="empty-text">${model.emptyAdvice()}</p>
        <p class="empty-text">A shorter search often finds more. Or look through everything:</p>
        <p class="empty-actions"><a class="button button-secondary" href="category.html">All coffee</a> <a class="button button-secondary" href="index.html#gear">Brewing gear</a></p>
      </section>
      <section class="shelf" aria-labelledby="popular-title">
        <div class="shelf-head">
          <h2 class="shelf-title" id="popular-title">Popular this week</h2>
        </div>
        <ul class="product-grid" aria-label="Popular this week">
          @for(var p : model.popular())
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
