@import io.sol.cakelightmanagementsystem.VeriportModel
@param io.sol.cakelightmanagementsystem.VeriportModel model
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Account locked — ${model.brand()}</title>
    <link rel="stylesheet" href="veriport.css">
  </head>
  <body>
    <a class="skip" href="#main">Skip to content</a>
    <main class="auth auth-single" id="main">
      <div class="auth-main">
        <div class="auth-form">
          <a class="auth-brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
          <p class="status-icon status-bad" aria-hidden="true">!</p>
          <h1>This account is locked for 15 minutes</h1>
          <p>Five sign-in attempts failed for <strong>${model.lockedEmail()}</strong>. The lock is automatic and clears on its own — nobody needs to release it.</p>
          <div class="kv">
            <div class="pair"><span>Locked at</span><span class="tabular">09:44 UTC</span></div>
            <div class="pair"><span>Unlocks at</span><span class="tabular"><strong>09:59 UTC</strong></span></div>
            <div class="pair"><span>Attempts from</span><span class="mono">2 devices</span></div>
          </div>
          <p class="auth-note">If those attempts were not you, reset your password as soon as the lock clears and tell your workspace admin. Resetting your password also clears the lock immediately.</p>
          <div class="stacked-actions">
            <a class="btn btn-primary btn-lg btn-block" href="forgot-password.html">Reset password and unlock</a>
            <a class="btn btn-lg btn-block" href="login.html">Back to sign in</a>
          </div>
          <p class="auth-foot">Locked out of a shared account? <a href="#">Contact your workspace admin</a></p>
        </div>
      </div>
    </main>
  </body>
</html>
