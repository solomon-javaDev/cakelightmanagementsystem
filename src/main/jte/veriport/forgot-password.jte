@import io.sol.cakelightmanagementsystem.VeriportModel
@param io.sol.cakelightmanagementsystem.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Reset your password — ${model.brand()}</title>
      <link rel="stylesheet" href="veriport.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <main class="auth auth-single" id="main">
        <div class="auth-main">
          <div class="auth-form">
            <a class="auth-brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
            <h1>Reset your password</h1>
            <p>Enter the address you sign in with. We will send a link that works once and expires after 60 minutes.</p>
            <form class="auth-fields" action="forgot-password-sent.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <label class="field"><span class="label">Work email</span>
                <input type="email" name="email" autocomplete="username" placeholder="you@company.com"></label>
              <button class="btn btn-primary btn-lg btn-block" type="submit">Send reset link</button>
            </form>
            <p class="auth-foot"><a href="login.html">Back to sign in</a></p>
          </div>
        </div>
      </main>
    </body>
  </html>
