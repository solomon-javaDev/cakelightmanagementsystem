@import io.sol.cakelightmanagementsystem.order.web.OrderForm
@param OrderForm form
@param boolean editing
@param Long orderId
@param String formAction
@param java.util.Map<String, String> errors
@param String successMessage
@param boolean canViewOrders
@param java.util.Map<String, String> csrf = java.util.Map.of()
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${editing ? "Edit order" : "New order"} — CakeLight Bakery</title>
    <link rel="stylesheet" href="/veriport/veriport.css">
  </head>
  <body>
    <a class="skip" href="#main">Skip to content</a>
    <div class="app">
      <div class="sidebar" role="banner">
        <a class="brand" href="${canViewOrders ? "/orders" : "/products/list"}"><span class="mark" aria-hidden="true">CL</span><span>CakeLight Bakery</span></a>
        <nav class="nav" aria-label="Main">
          @if(canViewOrders)
            <a href="/orders"><span>Orders</span></a>
          @endif
          <a href="/products/list"><span>Catalogue</span></a>
        </nav>
      </div>
      <div class="main">
        <div class="topbar-mobile">
          <a class="brand" href="${canViewOrders ? "/orders" : "/products/list"}"><span class="mark" aria-hidden="true">CL</span><span>CakeLight Bakery</span></a>
        </div>
        <nav class="nav-strip" aria-label="Main">
          <ul>
            @if(canViewOrders)
              <li><a href="/orders">Orders</a></li>
            @endif
            <li><a href="/products/list">Catalogue</a></li>
          </ul>
        </nav>
        <main id="main">
          <div class="topbar">
            <h1>${editing ? "Edit order #" + orderId : "Create order"}</h1>
          </div>
          <div class="content">
            @if(!successMessage.isEmpty())
              <p class="flash">${successMessage}</p>
            @endif
            <section class="card content-narrow">
              <form action="${formAction}" method="post" class="card-body">
                @for(var field : csrf.entrySet())
                  <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
                @endfor
                <div class="field">
                  <label class="label" for="customerName">Customer name</label>
                  <input id="customerName" name="customerName" type="text" required
                         value="${form.customerName() == null ? "" : form.customerName()}"
                         aria-invalid="${errors.containsKey("customerName")}">
                  @if(errors.containsKey("customerName"))
                    <span class="hint" role="alert">${errors.get("customerName")}</span>
                  @endif
                </div>
                <div class="field">
                  <label class="label" for="contactPhone">Contact phone</label>
                  <input id="contactPhone" name="contactPhone" type="tel" required
                         value="${form.contactPhone() == null ? "" : form.contactPhone()}"
                         aria-invalid="${errors.containsKey("contactPhone")}">
                  @if(errors.containsKey("contactPhone"))
                    <span class="hint" role="alert">${errors.get("contactPhone")}</span>
                  @endif
                </div>
                <div class="field">
                  <label class="label" for="orderDate">Order date</label>
                  <input id="orderDate" name="orderDate" type="date" required
                         value="${form.orderDate() == null ? "" : form.orderDate().toString()}">
                  @if(errors.containsKey("orderDate"))
                    <span class="hint" role="alert">${errors.get("orderDate")}</span>
                  @endif
                </div>
                <div class="field">
                  <label class="label" for="deliveryDate">Delivery date <span class="muted">(optional)</span></label>
                  <input id="deliveryDate" name="deliveryDate" type="date"
                         value="${form.deliveryDate() == null ? "" : form.deliveryDate().toString()}">
                  @if(errors.containsKey("deliveryDate"))
                    <span class="hint" role="alert">${errors.get("deliveryDate")}</span>
                  @endif
                </div>
                <div class="field">
                  <label class="label" for="price">Price (UGX)</label>
                  <input id="price" name="price" type="number" min="0.01" step="0.01" required
                         value="${form.price() == null ? "" : form.price().toPlainString()}">
                  @if(errors.containsKey("price"))
                    <span class="hint" role="alert">${errors.get("price")}</span>
                  @endif
                </div>
                <div class="field">
                  <label class="label" for="deposit">Deposit (UGX) <span class="muted">(optional)</span></label>
                  <input id="deposit" name="deposit" type="number" min="0" step="0.01"
                         value="${form.deposit() == null ? "" : form.deposit().toPlainString()}">
                  @if(errors.containsKey("deposit"))
                    <span class="hint" role="alert">${errors.get("deposit")}</span>
                  @endif
                </div>
                <div class="field">
                  <label class="label" for="cakeDetails">Cake description <span class="muted">(notes for baker)</span></label>
                  <textarea id="cakeDetails" name="cakeDetails" rows="3" placeholder="e.g. 2-tier chocolate sponge, blue vanilla frosting, 'Happy Birthday Amina'">${form.cakeDetails() == null ? "" : form.cakeDetails()}</textarea>
                  @if(errors.containsKey("cakeDetails"))
                    <span class="hint" role="alert">${errors.get("cakeDetails")}</span>
                  @endif
                </div>
                <div class="row-between">
                  <a class="btn" href="${canViewOrders ? "/orders" : "/products/list"}">${canViewOrders ? "Back to orders" : "Back to catalogue"}</a>
                  <button class="btn btn-primary" type="submit">${editing ? "Save changes" : "Create order"}</button>
                </div>
              </form>
            </section>
          </div>
        </main>
      </div>
    </div>
  </body>
</html>
