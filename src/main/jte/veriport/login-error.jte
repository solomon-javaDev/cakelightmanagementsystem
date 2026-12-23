@import io.sol.cakelightmanagementsystem.VeriportModel
@param io.sol.cakelightmanagementsystem.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Sign in — ${model.brand()}</title>
      <link rel="stylesheet" href="veriport.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <main class="auth" id="main">
        <div class="auth-main">
          <div class="auth-form">
            <a class="auth-brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
            <h1>Sign in</h1>
            <p>Use your work account.</p>
            <div class="alert alert-bad" role="alert">
              <span class="alert-icon" aria-hidden="true">!</span>
              <div><strong>That email or password is not right</strong>Check them and try again. After five failed attempts we lock the account for 15 minutes.</div>
            </div>
            <form class="auth-fields" action="overview.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <label class="field"><span class="label">Work email</span>
                <input type="email" name="email" autocomplete="username" value="marcus.oyelaran@ridgewaypolymer.com" aria-invalid="true"></label>
              <div class="field"><span class="label-row"><label class="label" for="pw">Password</label><a href="forgot-password.html">Forgot password?</a></span>
                <input type="password" id="pw" name="password" autocomplete="current-password" aria-invalid="true"></div>
              <label class="check"><input type="checkbox" name="remember" checked>Keep me signed in for 30 days</label>
              <button class="btn btn-primary btn-lg btn-block" type="submit">Sign in</button>
            </form>
            <div class="divider">or continue with</div>
            <div class="providers">
              <a class="btn" href="#"><span class="provider-mark" aria-hidden="true"></span>Google</a>
              <a class="btn" href="#"><span class="provider-mark" aria-hidden="true"></span>GitHub</a>
              <a class="btn" href="#"><span class="provider-mark" aria-hidden="true"></span>SAML</a>
            </div>
            <p class="auth-foot">Still locked out? <a href="#">Contact your workspace admin</a></p>
          </div>
        </div>
        <aside class="aside">
          <blockquote>“We cut supplier document review from nine days to under two. The audit trail is the part our regulators actually care about.”</blockquote>
          <cite><strong>Marcus Oyelaran</strong><span>Head of Supplier Assurance, Ridgeway Polymer Group</span></cite>
          <p class="marks">SOC 2 Type II · ISO 27001</p>
        </aside></main>
    </body>
  </html>
