@import io.sol.cakelightmanagementsystem.VeriportModel
@param io.sol.cakelightmanagementsystem.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Two-factor code — ${model.brand()}</title>
      <link rel="stylesheet" href="veriport.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <main class="auth auth-single" id="main">
        <div class="auth-main">
          <div class="auth-form">
            <a class="auth-brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
            <h1>Enter your six-digit code</h1>
            <p>From your authenticator app.</p>
            <div class="alert alert-bad" role="alert">
              <span class="alert-icon" aria-hidden="true">!</span>
              <div><strong>That code is not valid</strong>Codes change every 30 seconds — wait for a new one rather than retyping. Two attempts left before this sign-in is blocked.</div>
            </div>
            <form class="auth-fields" action="overview.html" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <div class="code-group" role="group" aria-label="Six-digit verification code"><input inputmode="numeric" maxlength="1" name="digit-1" aria-label="Digit 1" value="8" aria-invalid="true">
                <input inputmode="numeric" maxlength="1" name="digit-2" aria-label="Digit 2" value="1" aria-invalid="true">
                <input inputmode="numeric" maxlength="1" name="digit-3" aria-label="Digit 3" value="9" aria-invalid="true">
                <input inputmode="numeric" maxlength="1" name="digit-4" aria-label="Digit 4" value="0" aria-invalid="true">
                <input inputmode="numeric" maxlength="1" name="digit-5" aria-label="Digit 5" value="4" aria-invalid="true">
                <input inputmode="numeric" maxlength="1" name="digit-6" aria-label="Digit 6" value="2" aria-invalid="true"></div>
              <button class="btn btn-primary btn-lg btn-block" type="submit">Verify</button>
            </form>
            <p class="auth-foot">Lost the device? <a href="#">Use a recovery code</a></p>
          </div>
        </div>
      </main>
    </body>
  </html>
