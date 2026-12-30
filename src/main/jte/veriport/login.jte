@param boolean loginError = false
@param boolean loggedOut = false
@param java.util.Map<String, String> csrf = java.util.Map.of()
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Sign in — CakeLight Bakery</title>
    <link rel="stylesheet" href="/veriport/veriport.css">
  </head>
  <body>
    <a class="skip" href="#main">Skip to content</a>
    <main class="auth" id="main">
      <div class="auth-main">
        <div class="auth-form">
          <a class="auth-brand" href="/products/list"><span class="mark" aria-hidden="true">CL</span><span>CakeLight Bakery</span></a>
          <h1>Staff sign in</h1>
          <p>Sign in with your CakeLight account to continue.</p>
          @if(loginError)
            <div class="alert alert-bad" role="alert">
              <span class="alert-icon" aria-hidden="true">!</span>
              <div><strong>Sign in failed</strong>Check your email and password, or contact an administrator if your account is locked.</div>
            </div>
          @endif
          @if(loggedOut)
            <div class="alert alert-ok" role="status">
              <div>You have been signed out.</div>
            </div>
          @endif
          <form class="auth-fields" action="/login" method="post">
            @for(var field : csrf.entrySet())
              <input type="hidden" name="${field.getKey()}" value="${field.getValue()}">
            @endfor
            <label class="field">
              <span class="label">Email</span>
              <input type="email" name="email" autocomplete="username" required autofocus>
            </label>
            <div class="field">
              <label class="label" for="password">Password</label>
              <input type="password" id="password" name="password" autocomplete="current-password" required>
            </div>
            <button class="btn btn-primary btn-lg btn-block" type="submit">Sign in</button>
          </form>
          <p class="auth-foot"><a href="/products/list">Return to catalogue</a></p>
        </div>
      </div>
      <aside class="aside">
        <blockquote>Manage CakeLight orders and bakery operations from one place.</blockquote>
        <p class="marks">CakeLight Bakery · Staff workspace</p>
      </aside>
    </main>
  </body>
</html>
