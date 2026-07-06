<section class="page-hero">
  <div class="container">
    <p class="eyebrow">联系我们</p>
    <h1>开启一次对话</h1>
    <p>填写下方表单或通过以下方式联系我们，专属贸易顾问将在 24 小时内与您取得联系。</p>
  </div>
</section>

<section class="section bg-paper"><div class="container contact-grid">
  <div class="reveal">
    <p class="kicker">联系方式</p>
    <h2 class="h2" style="margin-bottom:24px">随时为您服务</h2>
    <div class="info-item"><div class="ic"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M21 10c0 6-9 12-9 12s-9-6-9-12a9 9 0 0118 0z"/><circle cx="12" cy="10" r="3"/></svg></div><div><b>公司地址</b><span>中国 · 江苏省靖江市斜桥镇新港园区</span></div></div>
    <div class="info-item"><div class="ic"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M4 5h4l2 5-3 2c1 3 3 5 6 6l2-3 5 2v4a2 2 0 01-2 2C10 22 2 14 2 5a2 2 0 012-2z"/></svg></div><div><b>销售热线</b><span>+86 137 3910 9768</span></div></div>
    <div class="info-item"><div class="ic"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><path d="M4 5h16v14H4z"/><path d="M4 6l8 6 8-6"/></svg></div><div><b>商务邮箱</b><span>812757800@qq.com</span></div></div>
    <div class="info-item"><div class="ic"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="9"/><path d="M12 7v5l3 2"/></svg></div><div><b>工作时间</b><span>周一至周六 9:00 – 18:00（GMT+8）</span></div></div>
  </div>

  <form class="form reveal d1" onsubmit="return meridianSubmit(event)">
    <div class="row">
      <div class="field"><label>姓名</label><input required placeholder="您的称呼" /></div>
      <div class="field"><label>公司</label><input placeholder="公司名称" /></div>
    </div>
    <div class="row">
      <div class="field"><label>邮箱</label><input type="email" required placeholder="you@company.com" /></div>
      <div class="field"><label>电话 / WhatsApp</label><input placeholder="+00 000 0000" /></div>
    </div>
    <div class="field"><label>采购需求</label><textarea required placeholder="请简要描述您需要的产品、规格与数量……"></textarea></div>
    <button class="btn btn-gold" type="submit" style="width:100%;justify-content:center">发送需求 <span>→</span></button>
    <p class="form-note" id="formNote">我们承诺对您的信息严格保密，仅用于本次业务沟通。</p>
  </form>
</div></section>

<script>
function meridianSubmit(e){
  e.preventDefault();
  var n=document.getElementById('formNote');
  if(n){n.textContent='✓ 感谢您的留言！我们的贸易顾问将尽快与您联系。';n.style.color='#1a7f4b';}
  e.target.reset();
  return false;
}
</script>
