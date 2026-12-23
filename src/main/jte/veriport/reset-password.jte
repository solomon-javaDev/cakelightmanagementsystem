@import io.sol.cakelightmanagementsystem.VeriportModel
@param io.sol.cakelightmanagementsystem.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Choose a new password — ${model.brand()}</title>
      <link rel="stylesheet" href="veriport.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <main class="auth auth-single" id="main">
        <div class="auth-main">
          <div class="auth-form">
            <a class="auth-brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
            <h1>Choose a new password</h1>
            <p>Signing in again on your other devices will be required.</p>
            <form class="auth-fields" action="overview.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <label class="field"><span class="label">New password</span>
                <input type="password" name="password" autocomplete="new-password"></label>
              <ul class="reqs">
                <li class="met"><span aria-hidden="true">✓</span>At least 12 characters</li>
                <li class="met"><span aria-hidden="true">✓</span>One number or symbol</li>
                <li class="unmet"><i aria-hidden="true">○</i>Not one of your last five passwords</li>
              </ul>
              <label class="field"><span class="label">Confirm new password</span>
                <input type="password" name="password_confirm" autocomplete="new-password"></label>
              <button class="btn btn-primary btn-lg btn-block" type="submit">Set new password and sign in</button>
            </form>
            <p class="auth-foot">Link issued 3 September 2026 at 09:31. It expires at 10:31.</p>
          </div>
        </div>
      </main>
    </body>
  </html>
