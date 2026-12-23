@import io.sol.cakelightmanagementsystem.VeriportModel
@param io.sol.cakelightmanagementsystem.VeriportModel model
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Check your inbox — ${model.brand()}</title>
    <link rel="stylesheet" href="veriport.css">
  </head>
  <body>
    <a class="skip" href="#main">Skip to content</a>
    <main class="auth auth-single" id="main">
      <div class="auth-main">
        <div class="auth-form">
          <a class="auth-brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
          <p class="status-icon status-ok" aria-hidden="true">✓</p>
          <h1>Check your inbox</h1>
          <p>We sent a reset link to <strong>${model.sentTo()}</strong>. It expires in 60 minutes and can be used once.</p>
          <p class="auth-note">Nothing after a few minutes? Check the spam folder, then confirm with your admin that this address is still on the account. Some corporate filters hold mail from new senders for up to 15 minutes.</p>
          <div class="actions-row">
            <a class="btn" href="#">Send it again</a>
            <a class="btn" href="forgot-password.html">Use a different address</a>
          </div>
          <p class="auth-foot"><a href="login.html">Back to sign in</a></p>
        </div>
      </div>
    </main>
  </body>
</html>
