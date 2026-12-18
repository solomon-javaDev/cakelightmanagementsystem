# Oxbow, page by page

What each page reads from `OxbowModel`, which pages it links to, and where its forms send.
It is written from the pages themselves, so it matches them. The field names are the same
in every edition: JTE calls them on `OxbowModel`, and Thymeleaf and FreeMarker read them by
name, from `OxbowModel.asMap()` or from your own model attributes.

To serve a page from your own data, set the fields it reads and leave the rest. In JTE,
start from `OxbowModel.from(OxbowModel.sample())`, set those fields and call `build()`.
The guide for your framework walks through one page in full.

Text a page shows that is not in its table, such as its headings, labels and help, is
written into the page file itself. Change it there.

## On every page

Every page reads these. Set them once, in one place, and every page shows them.

| Field | Type | What it is |
|---|---|---|
| `brand` | `String` | every page, the shop's name in the header and the title |
| `legalName` | `String` | every page, the footer |
| `address` | `String` | every page, the footer |

Every page links to `cart`, `category`, `index`.

## cart

Your cart · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `cart` | `Cart` | cart, cart-code-rejected and every checkout page |
| `codeEntry` | `Field` | cart and cart-changed, the discount code box |

Records it builds: [`Cart`](#cart-record), [`Field`](#field-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record).

Links to `sign-in`, `product`, `checkout`.

Forms send GET to `search` with `q`, POST to `cart` with `line`, POST to `cart` with `line`, `quantity`, POST to `cart-code-rejected` with `code`.

## cart-changed

Your cart changed · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `codeEntry` | `Field` | cart and cart-changed, the discount code box |
| `changedCart` | `Cart` | cart-changed |
| `changes` | `List<Change>` | cart-changed, what changed and how |

Records it builds: [`Field`](#field-record), [`Cart`](#cart-record), [`Change`](#change-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record).

Links to `sign-in`, `product`.

Forms send GET to `search` with `q`, POST to `cart` with `line`, POST to `cart` with `line`, `quantity`, POST to `cart-code-rejected` with `code`.

## cart-code-rejected

Discount code not accepted · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `cart` | `Cart` | cart, cart-code-rejected and every checkout page |
| `rejectedCode` | `Field` | cart-code-rejected |

Records it builds: [`Cart`](#cart-record), [`Field`](#field-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record).

Links to `sign-in`, `product`, `checkout`.

Forms send GET to `search` with `q`, POST to `cart` with `line`, POST to `cart` with `line`, `quantity`, POST to `cart-code-rejected` with `code`.

## cart-empty

Your cart · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `emptyCartCount` | `String` | the header on cart-empty and after the order; deliberately "0" |
| `thisMonth` | `List<Product>` | cart-empty |

Records it builds: [`Product`](#product-record).

Links to `sign-in`, `product`.

Forms send GET to `search` with `q`.

## category

Coffee · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `categoryName` | `String` | category |
| `categoryIntro` | `String` | category |
| `origins` | `List<Filter>` | category |
| `roasts` | `List<Filter>` | category |
| `sorts` | `List<Filter>` | category |
| `coffee` | `List<Product>` | category, its first page |
| `pageRange` | `String` | category |
| `pages` | `List<Filter>` | category, the numbered page links |
| `nextPage` | `String` | category, the link to the next page |

Records it builds: [`Filter`](#filter-record), [`Product`](#product-record).

Links to `sign-in`, `product`.

Forms send GET to `search` with `q`.

## checkout

Checkout: address · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `cart` | `Cart` | cart, cart-code-rejected and every checkout page |
| `addressForm` | `AddressForm` | checkout |

Records it builds: [`Cart`](#cart-record), [`AddressForm`](#addressform-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record), [`Problem`](#problem-record), [`Field`](#field-record), [`Options`](#options-record), [`Option`](#option-record).

Links to `sign-in`, `register`.

Forms send GET to `search` with `q`, POST to `checkout-delivery` with `email`, `name`, `street`, `street2`, `city`, `state`, `zip`, `phone`.

## checkout-delivery

Checkout: delivery · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `cart` | `Cart` | cart, cart-code-rejected and every checkout page |
| `contactEmail` | `String` | checkout-delivery, checkout-review and checkout-not-paid |
| `shipTo` | `Address` | checkout-delivery, checkout-review and checkout-not-paid |
| `deliveryOptions` | `List<DeliveryOption>` | checkout-delivery |

Records it builds: [`Cart`](#cart-record), [`Address`](#address-record), [`DeliveryOption`](#deliveryoption-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record).

Links to `sign-in`, `checkout`.

Forms send GET to `search` with `q`, POST to `checkout-review` with `delivery`.

## checkout-not-paid

Payment didn’t go through · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `cart` | `Cart` | cart, cart-code-rejected and every checkout page |
| `contactEmail` | `String` | checkout-delivery, checkout-review and checkout-not-paid |
| `shipTo` | `Address` | checkout-delivery, checkout-review and checkout-not-paid |
| `paymentProblem` | `Notice` | checkout-not-paid |

Records it builds: [`Cart`](#cart-record), [`Address`](#address-record), [`Notice`](#notice-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record).

Links to `sign-in`, `checkout`, `checkout-delivery`, `checkout-review`.

Forms send GET to `search` with `q`, POST to `order-confirmed`.

## checkout-rejected

Checkout: check your address · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `cart` | `Cart` | cart, cart-code-rejected and every checkout page |
| `rejectedAddress` | `AddressForm` | checkout-rejected |

Records it builds: [`Cart`](#cart-record), [`AddressForm`](#addressform-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record), [`Problem`](#problem-record), [`Field`](#field-record), [`Options`](#options-record), [`Option`](#option-record).

Links to `sign-in`, `register`.

Forms send GET to `search` with `q`, POST to `checkout-delivery` with `email`, `name`, `street`, `street2`, `city`, `state`, `zip`, `phone`.

## checkout-review

Checkout: review and pay · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `cart` | `Cart` | cart, cart-code-rejected and every checkout page |
| `contactEmail` | `String` | checkout-delivery, checkout-review and checkout-not-paid |
| `shipTo` | `Address` | checkout-delivery, checkout-review and checkout-not-paid |
| `delivery` | `String` | checkout-review, the chosen delivery in a sentence |

Records it builds: [`Cart`](#cart-record), [`Address`](#address-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record).

Links to `sign-in`, `checkout`, `checkout-delivery`.

Forms send GET to `search` with `q`, POST to `order-confirmed`.

## forgot-password

Reset your password · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `resetRequest` | `ResetForm` | forgot-password |

Records it builds: [`ResetForm`](#resetform-record), [`Field`](#field-record).

Links to `sign-in`.

Forms send GET to `search` with `q`, POST to `sign-in` with `email`.

## index

Fresh coffee, roasted on Tuesdays · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `featuredHeadline` | `String` | index, the hero |
| `featuredCoffee` | `List<Product>` | index |
| `featuredGear` | `List<Product>` | index |
| `featured` | `Product` | index, the product in the hero |

Records it builds: [`Product`](#product-record).

Links to `sign-in`, `product`.

Forms send GET to `search` with `q`.

## not-found

No longer sold · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `gone` | `String` | not-found, the product no longer sold |
| `nearest` | `List<Product>` | not-found |

Records it builds: [`Product`](#product-record).

Links to `sign-in`, `product`.

Forms send GET to `search` with `q`.

## order

Order OX-1161 · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `emptyCartCount` | `String` | the header on cart-empty and after the order; deliberately "0" |
| `shipped` | `Order` | order, one order on its way |

Records it builds: [`Order`](#order-record), [`Event`](#event-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record), [`Address`](#address-record).

Links to `orders`.

Forms send GET to `search` with `q`.

## order-confirmed

Order placed · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `emptyCartCount` | `String` | the header on cart-empty and after the order; deliberately "0" |
| `customerFirstName` | `String` | order-confirmed |
| `customerEmail` | `String` | order-confirmed and orders |
| `placed` | `Order` | order-confirmed, the order just placed |

Records it builds: [`Order`](#order-record), [`Event`](#event-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record), [`Address`](#address-record).

Links to `sign-in`, `orders`.

Forms send GET to `search` with `q`.

## orders

Your orders · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `emptyCartCount` | `String` | the header on cart-empty and after the order; deliberately "0" |
| `customerEmail` | `String` | order-confirmed and orders |
| `orders` | `List<Order>` | orders, newest first |

Records it builds: [`Order`](#order-record), [`Event`](#event-record), [`CartLine`](#cartline-record), [`Totals`](#totals-record), [`Address`](#address-record).

Links to `order`.

Forms send GET to `search` with `q`, POST to `sign-in`.

## product

Kiambu AA · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `product` | `ProductDetail` | product and product-added |

Records it builds: [`ProductDetail`](#productdetail-record), [`Photo`](#photo-record), [`Choice`](#choice-record), [`Fact`](#fact-record).

Links to `sign-in`.

Forms send GET to `search` with `q`, POST to `product-added` with `weight`, `grind`, `quantity`.

## product-added

Kiambu AA · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `product` | `ProductDetail` | product and product-added |
| `added` | `Addition` | product-added |

Records it builds: [`ProductDetail`](#productdetail-record), [`Addition`](#addition-record), [`Photo`](#photo-record), [`Choice`](#choice-record), [`Fact`](#fact-record).

Links to `sign-in`, `checkout`.

Forms send GET to `search` with `q`, POST to `product-added` with `weight`, `grind`, `quantity`.

## product-sold-out

Kiambu AA · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `soldOutProduct` | `ProductDetail` | product-sold-out, the same product with its 1 kg bag sold out |

Records it builds: [`ProductDetail`](#productdetail-record), [`Photo`](#photo-record), [`Choice`](#choice-record), [`Fact`](#fact-record).

Links to `sign-in`.

Forms send GET to `search` with `q`, POST to `product-added` with `weight`, `grind`, POST to `product-sold-out` with `email`.

## register

Create an account · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `registration` | `RegisterForm` | register |

Records it builds: [`RegisterForm`](#registerform-record), [`Problem`](#problem-record), [`Field`](#field-record).

Links to `sign-in`.

Forms send GET to `search` with `q`, POST to `orders` with `name`, `email`, `password`, `news`.

## search

Search: fruity · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `query` | `String` | search |
| `resultCount` | `String` | search |
| `results` | `List<Product>` | search |

Records it builds: [`Product`](#product-record).

Links to `sign-in`, `product`.

Forms send GET to `search` with `q`.

## search-empty

Search: cold brew concentrate · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `emptyQuery` | `String` | search-empty |
| `emptyAdvice` | `String` | search-empty, a line on what to try instead |
| `popular` | `List<Product>` | search-empty |

Records it builds: [`Product`](#product-record).

Links to `sign-in`, `product`.

Forms send GET to `search` with `q`.

## sign-in

Sign in · Oxbow Coffee

| Field | Type | What it is |
|---|---|---|
| `cartCount` | `String` | the header, on every page with something in the cart |
| `signIn` | `SignInForm` | sign-in |

Records it builds: [`SignInForm`](#signinform-record), [`Field`](#field-record).

Links to `forgot-password`, `register`, `checkout`.

Forms send GET to `search` with `q`, POST to `orders` with `email`, `password`, `remember`.

## The records

What is inside each type above, in the order its constructor takes them, with a value from
the sample. Every value a page shows is a `String`, already as it should read: format dates
and amounts before you set them. Pass `""` or an empty list for anything you have none of.

### Product record

A product as a card on a shelf, in a grid or in search results.

| Field | Type | What it is | For example |
|---|---|---|---|
| `name` | `String` |  | `House Blend` |
| `url` | `String` | its page | `product.html` |
| `photo` | `String` | the picture's address, or empty when it has none | `images/house-blend.svg` |
| `photoAlt` | `String` |  | `A bag of House Blend on white` |
| `notes` | `String` | origin and tasting notes, or empty | `Brazil & Colombia · milk chocolate, hazelnut` |
| `fromPrice` | `boolean` | the price is the smallest size's, so it reads "from" | `true` |
| `price` | `String` |  | `$14.00` |
| `wasPrice` | `String` | the price before a sale, or empty | `""` |
| `onSale` | `boolean` |  | `false` |
| `soldOut` | `boolean` |  | `false` |

### Filter record

One link in a row of filters, sorts or page numbers.

| Field | Type | What it is | For example |
|---|---|---|---|
| `label` | `String` |  | `All` |
| `url` | `String` |  | `category.html` |
| `current` | `boolean` |  | `true` |

### ProductDetail record

One product on its own page.

| Field | Type | What it is | For example |
|---|---|---|---|
| `name` | `String` |  | `Kiambu AA` |
| `category` | `String` | the breadcrumb | `Coffee` |
| `categoryUrl` | `String` |  | `category.html` |
| `meta` | `String` | origin, process and roast in one line | `Kenya · Washed · Light roast` |
| `price` | `String` | the smallest size's | `$18.50` |
| `unit` | `String` | what that price buys | `for 250 g` |
| `photos` | `List<Photo>` |  | 3 items |
| `weights` | `List<Choice>` |  | 3 items |
| `grinds` | `List<Choice>` |  | 4 items |
| `blocked` | `String` | why the chosen options cannot go in the cart, or empty | `""` |
| `soldOutTitle` | `String` | the sold-out notice's heading, or empty | `""` |
| `soldOutText` | `String` |  | `""` |
| `notifyLabel` | `String` |  | `""` |
| `dispatch` | `String` | when it ships, or empty when the chosen option cannot | `In stock. Order by Monday 28 September at 6 p...` |
| `description` | `String` |  | `Blackcurrant, grapefruit and brown sugar. SL2...` |
| `pairing` | `String` | a line on what it suits | `Good for filter and AeroPress. For espresso, ...` |
| `details` | `List<Fact>` |  | 6 items |

### Photo record

One picture in a product's gallery.

| Field | Type | What it is | For example |
|---|---|---|---|
| `id` | `String` | the anchor its thumbnail links to | `photo-1` |
| `src` | `String` |  | `images/kiambu-aa.svg` |
| `alt` | `String` |  | `A bag of Kiambu AA on a dark table` |

### Choice record

One option a product comes in: a weight or a grind.

| Field | Type | What it is | For example |
|---|---|---|---|
| `value` | `String` |  | `250` |
| `label` | `String` |  | `250 g` |
| `price` | `String` | empty where the option does not change the price | `$18.50` |
| `status` | `String` | a word on its availability, or empty | `""` |
| `chosen` | `boolean` |  | `true` |
| `soldOut` | `boolean` |  | `false` |

### Fact record

One line in a product's details.

| Field | Type | What it is | For example |
|---|---|---|---|
| `label` | `String` |  | `Origin` |
| `value` | `String` |  | `Kiambu County, Kenya` |

### Addition record

What "Add to cart" just added.

| Field | Type | What it is | For example |
|---|---|---|---|
| `quantity` | `String` |  | `2` |
| `name` | `String` |  | `Kiambu AA` |
| `options` | `String` |  | `250 g, whole bean` |
| `total` | `String` |  | `$37.00` |
| `cartItems` | `String` | how many items the cart has now | `3` |
| `cartSubtotal` | `String` |  | `$91.50` |

### Cart record

The cart, as the cart page and every checkout page show it.

| Field | Type | What it is | For example |
|---|---|---|---|
| `lines` | `List<CartLine>` |  | 3 items |
| `count` | `String` | how many items, for the phone's checkout summary | `3` |
| `totals` | `Totals` |  | a `Totals` |
| `freeShippingGap` | `String` | how far from free shipping, or empty once there | `$8.50` |
| `nextStep` | `String` | what a changed cart needs before checkout, or empty | `""` |
| `blocked` | `String` | why checkout is off, or empty | `""` |

### CartLine record

One product in a cart or an order.

| Field | Type | What it is | For example |
|---|---|---|---|
| `id` | `String` | what the line's buttons post | `kiambu-250-whole` |
| `name` | `String` |  | `Kiambu AA` |
| `url` | `String` |  | `product.html` |
| `photo` | `String` | or empty | `images/kiambu-aa.svg` |
| `photoAlt` | `String` |  | `A bag of Kiambu AA on a dark table` |
| `options` | `String` |  | `250 g, whole bean` |
| `wasPrice` | `String` | the price before it went up, or empty | `""` |
| `unitPrice` | `String` |  | `$18.50` |
| `note` | `String` | what changed about it, or empty | `""` |
| `fewer` | `String` | the quantity the minus button asks for | `1` |
| `quantity` | `String` |  | `2` |
| `more` | `String` | the quantity the plus button asks for | `3` |
| `total` | `String` |  | `$37.00` |
| `priceUp` | `boolean` |  | `false` |
| `soldOut` | `boolean` |  | `false` |

### Totals record

The sums under a cart or an order.

| Field | Type | What it is | For example |
|---|---|---|---|
| `subtotal` | `String` |  | `$91.50` |
| `shippingLabel` | `String` |  | `Shipping, standard 3–5 days` |
| `shipping` | `String` |  | `$6.00` |
| `taxLabel` | `String` |  | `Sales tax (8% of items)` |
| `tax` | `String` |  | `$7.32` |
| `total` | `String` |  | `$104.82` |
| `currency` | `String` |  | `USD` |

### Field record

One text field: what is in it, and what is wrong with it.

| Field | Type | What it is | For example |
|---|---|---|---|
| `value` | `String` |  | `""` |
| `error` | `String` | empty when the value is fine | `""` |

### Change record

One thing that changed in the cart since it was last seen.

| Field | Type | What it is | For example |
|---|---|---|---|
| `name` | `String` |  | `Tarrazú Honey` |
| `text` | `String` |  | `sold out, so it’s no longer in your total.` |

### AddressForm record

The address form, as checkout fills it in and as it comes back rejected.

| Field | Type | What it is | For example |
|---|---|---|---|
| `problems` | `List<Problem>` | one link per bad field, in page order | 0 items |
| `email` | `Field` |  | a `Field` |
| `name` | `Field` |  | a `Field` |
| `street` | `Field` |  | a `Field` |
| `street2` | `Field` |  | a `Field` |
| `city` | `Field` |  | a `Field` |
| `state` | `Options` |  | a `Options` |
| `zip` | `Field` |  | a `Field` |
| `phone` | `Field` |  | a `Field` |

### Options record

A select's choices, and what is wrong with the one chosen.

| Field | Type | What it is | For example |
|---|---|---|---|
| `items` | `List<Option>` |  | 7 items |
| `error` | `String` | empty when the choice is fine | `""` |

### Option record

One choice in a select.

| Field | Type | What it is | For example |
|---|---|---|---|
| `value` | `String` |  | `AL` |
| `label` | `String` |  | `Alabama` |
| `chosen` | `boolean` |  | `false` |

### Problem record

A link from the error summary to the field that needs correcting.

| Field | Type | What it is | For example |
|---|---|---|---|
| `target` | `String` | the id of the field to jump to | `email` |
| `label` | `String` |  | `The email address is missing its ending` |

### Address record

Where an order goes.

| Field | Type | What it is | For example |
|---|---|---|---|
| `name` | `String` |  | `Priya Raman-Castellanos` |
| `street` | `String` |  | `2718 North Kedzie Boulevard` |
| `street2` | `String` | or empty | `Riverbend Architecture, 3rd floor` |
| `cityLine` | `String` | city, state and ZIP code | `Chicago, IL 60647` |

### DeliveryOption record

One way to get the order.

| Field | Type | What it is | For example |
|---|---|---|---|
| `value` | `String` |  | `standard` |
| `name` | `String` |  | `Standard, 3–5 business days` |
| `when` | `String` |  | `Arrives Monday 5 October to Wednesday 7 October.` |
| `price` | `String` |  | `$6.00` |
| `chosen` | `boolean` |  | `true` |

### Notice record

An unhappy page's three answers.

| Field | Type | What it is | For example |
|---|---|---|---|
| `happened` | `String` |  | `Your card was declined on the payment page, s...` |
| `meansNow` | `String` |  | `Your cart, your address and your delivery cho...` |
| `whatToDo` | `String` |  | `Try again, or use a different card on the nex...` |

### Order record

An order, as a row in the history and on its own page.

| Field | Type | What it is | For example |
|---|---|---|---|
| `number` | `String` |  | `OX-1184` |
| `url` | `String` |  | `order.html` |
| `placedOn` | `String` |  | `24 September 2026` |
| `itemCount` | `String` |  | `3 items` |
| `status` | `String` |  | `Processing` |
| `statusClass` | `String` | the badge colour | `status-processing` |
| `note` | `String` | a word on a refund or a cancellation, or empty | `""` |
| `summary` | `String` | where it is, in a sentence, or empty | `""` |
| `events` | `List<Event>` |  | 0 items |
| `lines` | `List<CartLine>` |  | 0 items |
| `totals` | `Totals` |  | a `Totals` |
| `paidWith` | `String` | the card's last four digits | `""` |
| `paidOn` | `String` | or empty | `""` |
| `shipTo` | `Address` |  | a `Address` |
| `shipping` | `String` |  | `""` |
| `returnsBy` | `String` | the day the return window closes, or empty | `""` |

### Event record

One step in an order's life.

| Field | Type | What it is | For example |
|---|---|---|---|
| `date` | `String` |  | `Tuesday 29 September` |
| `text` | `String` |  | `We roast your coffee.` |
| `tracking` | `String` | a tracking number, or empty | `""` |
| `trackingUrl` | `String` |  | `""` |
| `done` | `boolean` |  | `false` |
| `current` | `boolean` |  | `false` |

### SignInForm record

The sign-in form, as it first shows and as it comes back.

| Field | Type | What it is | For example |
|---|---|---|---|
| `notice` | `String` | a line above the form, like the reset link just sent, or empty | `""` |
| `problem` | `String` | why the email and password did not sign in, or empty | `""` |
| `email` | `Field` |  | a `Field` |
| `passwordError` | `String` | empty when the password is fine; a password is never sent back | `""` |

### RegisterForm record

The form that creates an account, as it first shows and as it comes back.

| Field | Type | What it is | For example |
|---|---|---|---|
| `problems` | `List<Problem>` | one link per bad field, in page order | 0 items |
| `name` | `Field` |  | a `Field` |
| `email` | `Field` |  | a `Field` |
| `passwordError` | `String` | empty when the password is fine; a password is never sent back | `""` |
| `news` | `boolean` | ticked to get the roast of the month by email | `false` |

### ResetForm record

The form that asks for a reset link.

| Field | Type | What it is | For example |
|---|---|---|---|
| `email` | `Field` |  | a `Field` |
