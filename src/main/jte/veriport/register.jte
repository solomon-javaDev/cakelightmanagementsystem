@import io.sol.cakelightmanagementsystem.VeriportModel
@param io.sol.cakelightmanagementsystem.VeriportModel model
@param java.util.Map<String, String> csrf = java.util.Map.of()
  <!DOCTYPE html>
  <html lang="en">
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Request access — ${model.brand()}</title>
      <link rel="stylesheet" href="veriport.css">
    </head>
    <body>
      <a class="skip" href="#main">Skip to content</a>
      <main class="auth" id="main">
        <div class="auth-main">
          <div class="auth-form">
            <a class="auth-brand" href="overview.html"><span class="mark" aria-hidden="true">${model.brandMark()}</span><span>${model.brand()}</span></a>
            <h1>Request access</h1>
            <p>Your workspace admin approves new accounts.</p>
            <div class="alert alert-bad" role="alert">
              <span class="alert-icon" aria-hidden="true">!</span>
              <div><strong>Three fields need attention</strong></div>
            </div>
            <form class="auth-fields" action="#" method="post">@for(var field : csrf.entrySet())<input type="hidden" name="${field.getKey()}" value="${field.getValue()}">@endfor
              <label class="field"><span class="label">Full name</span>
                <input type="text" name="name" autocomplete="name" value="Margarethe van der Linden-Achterberg"></label>
              <div class="field"><label class="label" for="r-email">Work email</label>
                <input type="email" id="r-email" name="email" autocomplete="username" value="margarethe.van-der-linden@gmail.com" aria-invalid="true" aria-describedby="r-email-err">
                <span class="err" id="r-email-err">Use your company address. Consumer domains cannot be verified against a supplier record.</span></div>
              <label class="field"><span class="label">Company</span>
                <input type="text" name="company" autocomplete="organization" value="Northgate Industrial Supply"></label>
              <div class="field"><label class="label" for="r-pw">Password</label>
                <input type="password" id="r-pw" name="password" autocomplete="new-password" aria-invalid="true" aria-describedby="r-pw-err">
                <span class="err" id="r-pw-err">Too short. Use 12 characters or more.</span></div>
              <div class="field"><label class="label" for="r-pw2">Confirm password</label>
                <input type="password" id="r-pw2" name="password_confirm" autocomplete="new-password" aria-invalid="true" aria-describedby="r-pw2-err">
                <span class="err" id="r-pw2-err">The two passwords do not match.</span></div>
              <label class="check"><input type="checkbox" name="terms"><span>I have read the data processing terms and the supplier confidentiality notice.</span></label>
              <button class="btn btn-primary btn-lg btn-block" type="submit">Request access</button>
            </form>
            <p class="auth-foot">Already have an account? <a href="login.html">Sign in</a></p>
          </div>
        </div>
        <aside class="aside">
          <blockquote>“We cut supplier document review from nine days to under two. The audit trail is the part our regulators actually care about.”</blockquote>
          <cite><strong>Marcus Oyelaran</strong><span>Head of Supplier Assurance, Ridgeway Polymer Group</span></cite>
          <p class="marks">SOC 2 Type II · ISO 27001</p>
        </aside></main>
    </body>
  </html>
