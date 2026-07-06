<section class="page-hero">
  <div class="container">
    <p class="eyebrow">Contact Us</p>
    <h1>Let's Start a Conversation</h1>
    <p>Fill in the form below or reach us directly — a dedicated trade advisor will respond within 24 hours.</p>
  </div>
</section>

<section class="section bg-paper"><div class="container contact-grid">
  <div class="reveal">
    <p class="kicker">Get in Touch</p>
    <h2 class="h2" style="margin-bottom:24px">Here to Help, Anytime</h2>
    <div class="info-item"><div class="ic"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M21 10c0 6-9 12-9 12s-9-6-9-12a9 9 0 0118 0z"/><circle cx="12" cy="10" r="3"/></svg></div><div><b>Address</b><span>Xingang Park, Xieqiao Town, Jingjiang, Jiangsu, China</span></div></div>
    <div class="info-item"><div class="ic"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M4 5h4l2 5-3 2c1 3 3 5 6 6l2-3 5 2v4a2 2 0 01-2 2C10 22 2 14 2 5a2 2 0 012-2z"/></svg></div><div><b>Sales Hotline</b><span>+86 137 3910 9768</span></div></div>
    <div class="info-item"><div class="ic"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M4 5h16v14H4z"/><path d="M4 6l8 6 8-6"/></svg></div><div><b>Business Email</b><span>812757800@qq.com</span></div></div>
    <div class="info-item"><div class="ic"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="9"/><path d="M12 7v5l3 2"/></svg></div><div><b>Working Hours</b><span>Mon – Sat, 9:00 – 18:00 (GMT+8)</span></div></div>
  </div>

  <form class="form reveal d1" onsubmit="return meridianSubmit(event)">
    <div class="row">
      <div class="field"><label>Name</label><input required placeholder="Your name" /></div>
      <div class="field"><label>Company</label><input placeholder="Company name" /></div>
    </div>
    <div class="row">
      <div class="field"><label>Email</label><input type="email" required placeholder="you@company.com" /></div>
      <div class="field"><label>Phone / WhatsApp</label><input placeholder="+00 000 0000" /></div>
    </div>
    <div class="field"><label>Your Requirement</label><textarea required placeholder="Briefly describe the products, specs and quantity you need..."></textarea></div>
    <button class="btn btn-gold" type="submit" style="width:100%;justify-content:center">Send Inquiry <span>→</span></button>
    <p class="form-note" id="formNote">Your information is kept strictly confidential and used only for this inquiry.</p>
  </form>
</div></section>

<script>
function meridianSubmit(e){
  e.preventDefault();
  var n=document.getElementById('formNote');
  if(n){n.textContent='✓ Thank you! Our trade advisor will get back to you shortly.';n.style.color='#1a7f4b';}
  e.target.reset();
  return false;
}
</script>
