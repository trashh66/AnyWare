// Renders branding/*.svg to PNGs for the Android app. Usage: node branding/render.js
const { chromium } = require('playwright');
const fs = require('fs'), path = require('path');
const dir = __dirname, res = path.join(dir, '..', 'app', 'src', 'main', 'res');
const jobs = [
  ['icon.svg', 512, 512, [['mipmap-mdpi',48],['mipmap-hdpi',72],['mipmap-xhdpi',96],['mipmap-xxhdpi',144],['mipmap-xxxhdpi',192]], 'ic_launcher.png'],
  ['banner.svg', 1280, 720, [['drawable-xhdpi',320],['drawable-xxhdpi',480],['drawable-xxxhdpi',640]], 'banner.png'],
];
(async () => {
  const b = await chromium.launch();
  for (const [svg, w, h, outs, name] of jobs) {
    const markup = fs.readFileSync(path.join(dir, svg), 'utf8');
    for (const [folder, px] of [['preview', w], ...outs]) {
      const scale = px / w;
      const p = await b.newPage({ viewport: { width: Math.round(w * scale), height: Math.round(h * scale) } });
      await p.setContent(`<html><body style="margin:0"><div style="width:${w}px;height:${h}px;transform:scale(${scale});transform-origin:0 0">${markup}</div></body></html>`);
      await p.evaluate(() => document.fonts.ready);
      const out = folder === 'preview' ? path.join(dir, svg.replace('.svg', '-preview.png')) : path.join(res, folder, name);
      fs.mkdirSync(path.dirname(out), { recursive: true });
      await p.screenshot({ path: out });
      await p.close();
    }
  }
  await b.close();
})();
