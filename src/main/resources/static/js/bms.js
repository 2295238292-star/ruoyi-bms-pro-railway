function confirmDelete(formId) {
  if (confirm('确认删除该记录吗？此操作不可撤销。')) {
    document.getElementById(formId).submit();
  }
}

const batteryScreenState = {
  timer: null,
  activeIndex: 0,
  auto: false,
  batteries: [
    {name:'BAT-01', cluster:'CLUSTER-01', site:'PACK-A01', state:'在线稳定', health:'A', soc:92.4, soh:97.6, balance:88, voltage:3.712, current:8.5, temp:29.4, tempMax:31.2, tempMin:27.8, remain:46.8, cycle:186, packVoltage:51.8, deltaV:18, deltaT:2.4, insulation:'正常', relay:'闭合', balanceText:'开启 6 路', alarm:'运行平稳，无高等级异常', trendSoc:'+0.4%', trendSoh:'稳定', loadTrend:'轻载'},
    {name:'BAT-02', cluster:'CLUSTER-02', site:'PACK-A02', state:'在线稳定', health:'A', soc:86.1, soh:95.3, balance:84, voltage:3.684, current:6.7, temp:30.1, tempMax:32.4, tempMin:28.5, remain:42.9, cycle:224, packVoltage:51.2, deltaV:22, deltaT:2.9, insulation:'正常', relay:'闭合', balanceText:'开启 4 路', alarm:'温度趋势平稳', trendSoc:'+0.2%', trendSoh:'稳定', loadTrend:'中载'},
    {name:'BAT-03', cluster:'CLUSTER-03', site:'PACK-A03', state:'轻载运行', health:'A', soc:78.9, soh:94.1, balance:81, voltage:3.651, current:4.3, temp:28.8, tempMax:30.5, tempMin:27.3, remain:39.1, cycle:267, packVoltage:50.6, deltaV:27, deltaT:3.1, insulation:'正常', relay:'闭合', balanceText:'开启 3 路', alarm:'压差轻微波动', trendSoc:'-0.1%', trendSoh:'稳定', loadTrend:'轻载'},
    {name:'BAT-04', cluster:'CLUSTER-04', site:'PACK-B01', state:'在线稳定', health:'A', soc:88.6, soh:96.8, balance:89, voltage:3.698, current:7.1, temp:29.6, tempMax:31.1, tempMin:28.2, remain:44.1, cycle:173, packVoltage:51.4, deltaV:16, deltaT:2.0, insulation:'正常', relay:'闭合', balanceText:'开启 5 路', alarm:'均衡状态良好', trendSoc:'+0.3%', trendSoh:'稳定', loadTrend:'中载'},
    {name:'BAT-05', cluster:'CLUSTER-05', site:'PACK-B02', state:'巡检观察', health:'B+', soc:73.8, soh:92.7, balance:76, voltage:3.624, current:3.8, temp:31.4, tempMax:33.6, tempMin:29.8, remain:36.2, cycle:301, packVoltage:49.9, deltaV:31, deltaT:3.8, insulation:'正常', relay:'闭合', balanceText:'开启 2 路', alarm:'建议关注温升', trendSoc:'-0.3%', trendSoh:'轻微衰减', loadTrend:'轻载'},
    {name:'BAT-06', cluster:'CLUSTER-06', site:'PACK-B03', state:'在线稳定', health:'A', soc:81.3, soh:95.8, balance:85, voltage:3.667, current:5.4, temp:28.9, tempMax:30.7, tempMin:27.6, remain:40.4, cycle:245, packVoltage:50.8, deltaV:19, deltaT:2.5, insulation:'正常', relay:'闭合', balanceText:'开启 4 路', alarm:'当前无高等级异常', trendSoc:'+0.1%', trendSoh:'稳定', loadTrend:'中载'},
    {name:'BAT-07', cluster:'CLUSTER-07', site:'PACK-C01', state:'在线稳定', health:'A-', soc:84.7, soh:93.9, balance:83, voltage:3.679, current:5.9, temp:29.8, tempMax:31.5, tempMin:28.1, remain:41.2, cycle:288, packVoltage:51.0, deltaV:24, deltaT:2.7, insulation:'正常', relay:'闭合', balanceText:'开启 4 路', alarm:'容量趋势正常', trendSoc:'+0.2%', trendSoh:'稳定', loadTrend:'中载'},
    {name:'BAT-08', cluster:'CLUSTER-08', site:'PACK-C02', state:'待命状态', health:'A', soc:90.2, soh:96.1, balance:87, voltage:3.705, current:2.1, temp:27.9, tempMax:29.0, tempMin:26.7, remain:45.0, cycle:154, packVoltage:51.6, deltaV:15, deltaT:1.9, insulation:'正常', relay:'闭合', balanceText:'开启 1 路', alarm:'待命状态稳定', trendSoc:'+0.1%', trendSoh:'稳定', loadTrend:'待命'}
  ]
};

function initBatteryScreen() {
  const switcher = document.getElementById('batterySwitcher');
  if (!switcher) return;
  renderBatterySwitcher();
  renderBatteryScreen();
  initInteractiveHud(document);
  updateScreenClock();
  if (!window.__screenClockTimer) {
    window.__screenClockTimer = setInterval(updateScreenClock, 1000);
  }
}

function updateScreenClock() {
  const el = document.getElementById('screenClock');
  if (el) {
    el.textContent = new Date().toLocaleTimeString('zh-CN', { hour12: false });
  }
}


function initInteractiveHud(scope = document) {
  if (!scope || window.matchMedia('(pointer: coarse)').matches) return;
  const selectors = [
    '.battery-chip', '.screen-link-btn', '.view-mode-chip', '.interactive-float', '.interactive-chip',
    '.ring-tech-card', '.hero-stat-card', '.quick-module-card', '.command-cap-item', '.nav-link',
    '.cluster-mini-panel', '.cluster-side-data div', '.cluster-badge', '.user-pill', '.btn'
  ];
  scope.querySelectorAll(selectors.join(',')).forEach((el) => {
    if (el.dataset.hoverBound === '1') return;
    el.dataset.hoverBound = '1';
    el.addEventListener('mousemove', (e) => {
      const r = el.getBoundingClientRect();
      const px = ((e.clientX - r.left) / r.width) - 0.5;
      const py = ((e.clientY - r.top) / r.height) - 0.5;
      const tx = px * 10;
      const ty = py * 8;
      const rx = -py * 7;
      const ry = px * 9;
      el.style.transform = `translate3d(${tx}px, ${ty}px, 0) rotateX(${rx}deg) rotateY(${ry}deg)`;
      el.style.boxShadow = '0 22px 40px rgba(0,0,0,.34), 0 0 24px rgba(61,232,255,.12)';
    });
    el.addEventListener('mouseleave', () => {
      el.style.transform = '';
      el.style.boxShadow = '';
    });
  });
}

function renderBatterySwitcher() {
  const switcher = document.getElementById('batterySwitcher');
  if (!switcher) return;
  switcher.innerHTML = '';
  batteryScreenState.batteries.forEach((battery, index) => {
    const btn = document.createElement('button');
    btn.className = 'battery-chip' + (index === batteryScreenState.activeIndex ? ' active' : '');
    btn.type = 'button';
    btn.textContent = battery.name;
    btn.onclick = () => {
      batteryScreenState.activeIndex = index;
      renderBatterySwitcher();
      renderBatteryScreen();
      initInteractiveHud(document);
    };
    switcher.appendChild(btn);
  });
}

function randomizeBattery(b) {
  const n = (v, min, max, step = 0.1) => Math.max(min, Math.min(max, +(v + (Math.random() - 0.5) * step * 6).toFixed(1)));
  b.soc = n(b.soc, 65, 98, 0.25);
  b.soh = n(b.soh, 88, 99, 0.1);
  b.balance = Math.round(n(b.balance, 70, 96, 1));
  b.voltage = +(Math.max(3.55, Math.min(3.75, b.voltage + (Math.random() - 0.5) * 0.015)).toFixed(3));
  b.current = +(Math.max(0.8, Math.min(12.0, b.current + (Math.random() - 0.5) * 1.6)).toFixed(1));
  b.temp = n(b.temp, 26, 34, 0.22);
  b.tempMax = +(b.temp + 1.1 + Math.random() * 1.6).toFixed(1);
  b.tempMin = +(b.temp - 0.9 - Math.random() * 1.0).toFixed(1);
  b.remain = +(b.remain + (Math.random() - 0.5) * 0.8).toFixed(1);
  b.packVoltage = +(b.voltage * 14).toFixed(1);
  b.deltaV = Math.round(12 + Math.random() * 22);
  b.deltaT = +(1.5 + Math.random() * 3.0).toFixed(1);
  b.trendSoc = `${(Math.random() > 0.5 ? '+' : '-')}${(Math.random() * 0.6).toFixed(1)}%`;
  b.loadTrend = b.current > 7 ? '中高载' : (b.current > 4 ? '中载' : '轻载');
}

function refreshScreenNow() {
  batteryScreenState.batteries.forEach(randomizeBattery);
  renderBatteryScreen();
}

function toggleScreenAuto() {
  batteryScreenState.auto = !batteryScreenState.auto;
  if (batteryScreenState.auto) {
    batteryScreenState.timer = setInterval(() => {
      batteryScreenState.activeIndex = (batteryScreenState.activeIndex + 1) % batteryScreenState.batteries.length;
      batteryScreenState.batteries.forEach(randomizeBattery);
      renderBatterySwitcher();
      renderBatteryScreen();
      initInteractiveHud(document);
    }, 3500);
  } else if (batteryScreenState.timer) {
    clearInterval(batteryScreenState.timer);
    batteryScreenState.timer = null;
  }
}

function renderBatteryScreen() {
  const b = batteryScreenState.batteries[batteryScreenState.activeIndex];
  if (!b) return;
  const set = (id, value) => {
    const el = document.getElementById(id);
    if (el) el.textContent = value;
  };

  set('screenBatteryName', b.name);
  set('heroBatteryName', b.name);
  set('screenStatePill', b.state);
  set('planetSoc', `${b.soc.toFixed(1)}%`);
  set('planetSoh', `${b.soh.toFixed(1)}%`);
  set('planetTemp', `${b.temp.toFixed(1)}℃`);
  set('planetVolt', `${b.voltage.toFixed(3)}V`);
  set('statSoc', `${b.soc.toFixed(1)}%`);
  set('statSoh', `${b.soh.toFixed(1)}%`);
  set('statCurrent', `${b.current.toFixed(1)}A`);
  set('statTempMax', `${b.tempMax.toFixed(1)}℃`);
  set('statTempMin', `${b.tempMin.toFixed(1)}℃`);
  set('kvCluster', b.cluster);
  set('kvSite', b.site);
  set('kvCycle', `${b.cycle}`);
  set('kvRemain', `${b.remain.toFixed(1)}Ah`);
  set('detailPackVoltage', `${b.packVoltage.toFixed(1)}V`);
  set('detailPackCurrent', `${b.current.toFixed(1)}A`);
  set('detailDeltaV', `${b.deltaV}mV`);
  set('orbDeltaV', `${b.deltaV}mV`);
  set('detailDeltaT', `${b.deltaT.toFixed(1)}℃`);
  set('detailInsulation', b.insulation);
  set('detailRelay', b.relay);
  set('detailBalance', b.balanceText);
  set('detailTime', new Date().toLocaleTimeString('zh-CN', { hour12: false }));
  set('alarmBanner', b.alarm);
  set('socTrend', b.trendSoc);
  set('sohTrend', b.trendSoh);
  set('loadTrend', b.loadTrend);
  set('ringBalanceText', `${Math.round(b.balance)}%`);
  set('healthGradeText', b.health);
  set('tagThermal', b.deltaT > 3 ? '关注' : '稳定');

  setRing('ringSoc', b.soc);
  setRing('ringSoh', b.soh);
  setRing('ringBalance', b.balance);
  const health = document.querySelector('#ringHealth span');
  if (health) health.textContent = b.health;

  renderBars('cellBars', 16, () => 3.61 + Math.random() * 0.12, false);
  renderBars('powerBars', 12, (i) => 28 + Math.random() * 58 + (i % 4) * 4, true);
  drawLines(b);
  renderVoltageRank();
  renderEventFeed(b);
  renderRadarShape(b);
}

function setRing(id, value) {
  const el = document.getElementById(id);
  if (!el) return;
  el.style.setProperty('--pct', `${Math.round(value)}`);
  const span = el.querySelector('span');
  if (span && id !== 'ringHealth') span.textContent = `${Math.round(value)}%`;
}

function renderBars(id, count, gen, isPower) {
  const box = document.getElementById(id);
  if (!box) return;
  box.innerHTML = '';
  for (let i = 0; i < count; i++) {
    const value = gen(i);
    const item = document.createElement('div');
    item.className = isPower ? 'power-bar' : 'cell-bar';
    const inner = document.createElement('div');
    inner.className = isPower ? 'power-fill' : 'cell-fill';
    inner.style.height = `${isPower ? Math.min(100, value) : ((value - 3.55) / 0.22) * 100}%`;
    const glow = document.createElement('i');
    glow.className = isPower ? 'power-glow' : 'cell-glow';
    const label = document.createElement('span');
    label.className = isPower ? 'power-label' : 'cell-label';
    label.textContent = `${i + 1}`;
    const val = document.createElement('strong');
    val.className = isPower ? 'power-value' : 'cell-value';
    val.textContent = isPower ? `${Math.round(value)}` : value.toFixed(3);
    item.appendChild(inner);
    item.appendChild(glow);
    item.appendChild(label);
    item.appendChild(val);
    box.appendChild(item);
  }
}

function drawLines(battery) {
  const baseV = battery ? battery.voltage : 3.68;
  const baseT = battery ? battery.temp : 29.4;
  const vValues = [baseV-0.014, baseV-0.006, baseV+0.004, baseV-0.003, baseV+0.012, baseV+0.007, baseV+0.018, baseV+0.011, baseV-0.001, baseV+0.008, baseV+0.005, baseV+0.013, baseV+0.019].map(v => +v.toFixed(3));
  const tValues = [baseT-1.2, baseT-0.7, baseT+0.2, baseT-0.1, baseT+0.8, baseT+0.4, baseT+1.1, baseT+0.6, baseT+0.0, baseT+0.4, baseT+0.2, baseT+0.7, baseT+1.0].map(v => +v.toFixed(1));

  const chartW = 720;
  const chartH = 208;
  const topPad = 12;
  const bottomPad = 26;
  const voltageSeries = makeSeries(vValues, chartW, chartH, topPad, bottomPad, 0.18);
  const temperatureSeries = makeSeries(tValues, chartW, chartH, topPad, bottomPad, 0.18);
  const setPoints = (id, series) => {
    const line = document.getElementById(id);
    if (line) line.setAttribute('points', series.map(p => `${p.x},${p.y}`).join(' '));
  };
  setPoints('voltageLine', voltageSeries);
  setPoints('temperatureLine', temperatureSeries);
  setAreaPath('voltageArea', voltageSeries, chartH - bottomPad);
  setAreaPath('temperatureArea', temperatureSeries, chartH - bottomPad);
  renderDots('voltageDots', voltageSeries, '#57efff');
  renderDots('temperatureDots', temperatureSeries, '#7a72ff');

  const trendBadges = document.querySelectorAll('.trend-stat-badge strong');
  if (trendBadges[0]) trendBadges[0].textContent = `${Math.max(...vValues).toFixed(3)}V`;
  if (trendBadges[1]) trendBadges[1].textContent = `${Math.max(...tValues).toFixed(1)}℃`;
  if (trendBadges[2]) trendBadges[2].textContent = battery && battery.deltaT > 3 ? '中波动' : '轻波动';

  updateTrendAxis('trendLeftAxis', vValues, 'V', 3);
  updateTrendAxis('trendRightAxis', tValues, '℃', 1);
  updateTrendXAxis('trendXAxis', vValues.length);
}

function makeSeries(values, w, h, topPad = 18, bottomPad = 22, padRatio = 0.14) {
  const series = [];
  const min = Math.min(...values);
  const max = Math.max(...values);
  const span = Math.max(0.001, max - min);
  const paddedMin = min - span * padRatio;
  const paddedMax = max + span * padRatio;
  const paddedSpan = Math.max(0.001, paddedMax - paddedMin);
  const drawHeight = h - topPad - bottomPad;
  for (let i = 0; i < values.length; i++) {
    const x = 34 + ((w - 68) / (values.length - 1)) * i;
    const ratio = (values[i] - paddedMin) / paddedSpan;
    const y = h - bottomPad - ratio * drawHeight;
    series.push({ x: +x.toFixed(1), y: +y.toFixed(1), value: +values[i] });
  }
  return series;
}

function updateTrendAxis(id, values, suffix, decimals = 1) {
  const box = document.getElementById(id);
  if (!box) return;
  const spans = box.querySelectorAll('span');
  if (!spans.length) return;
  const min = Math.min(...values);
  const max = Math.max(...values);
  const step = (max - min) / Math.max(1, spans.length - 1);
  spans.forEach((span, idx) => {
    const value = max - step * idx;
    span.textContent = `${value.toFixed(decimals)}${suffix}`;
  });
}

function updateTrendXAxis(id, len) {
  const box = document.getElementById(id);
  if (!box) return;
  const spans = box.querySelectorAll('span');
  spans.forEach((span, idx) => {
    const t = 1 + Math.round((len - 1) * (idx / Math.max(1, spans.length - 1)));
    span.textContent = `T${t}`;
  });
}

function setAreaPath(id, series, baseY) {
  const area = document.getElementById(id);
  if (!area || !series.length) return;
  const path = [`M ${series[0].x} ${baseY}`, `L ${series[0].x} ${series[0].y}`];
  series.forEach((p, idx) => {
    if (idx > 0) path.push(`L ${p.x} ${p.y}`);
  });
  path.push(`L ${series[series.length - 1].x} ${baseY} Z`);
  area.setAttribute('d', path.join(' '));
}

function renderDots(id, series, color) {
  const group = document.getElementById(id);
  if (!group) return;
  group.innerHTML = '';
  series.forEach((p) => {
    const outer = document.createElementNS('http://www.w3.org/2000/svg', 'circle');
    outer.setAttribute('cx', p.x);
    outer.setAttribute('cy', p.y);
    outer.setAttribute('r', 5.6);
    outer.setAttribute('fill', 'rgba(255,255,255,0.02)');
    outer.setAttribute('stroke', color);
    outer.setAttribute('stroke-width', '1.8');
    outer.setAttribute('opacity', '0.32');
    const inner = document.createElementNS('http://www.w3.org/2000/svg', 'circle');
    inner.setAttribute('cx', p.x);
    inner.setAttribute('cy', p.y);
    inner.setAttribute('r', 3.2);
    inner.setAttribute('fill', color);
    group.appendChild(outer);
    group.appendChild(inner);
  });
}

function renderVoltageRank() {
  const box = document.getElementById('voltageRankList');
  if (!box) return;
  const items = Array.from({ length: 8 }, (_, i) => ({
    label: `CELL-${String(i + 1).padStart(2, '0')}`,
    value: +(3.62 + Math.random() * 0.11).toFixed(3)
  })).sort((a, b) => b.value - a.value);
  box.innerHTML = '';
  items.forEach((item, idx) => {
    const row = document.createElement('div');
    row.className = 'rank-row';
    const index = document.createElement('div');
    index.className = 'rank-index';
    index.textContent = idx + 1;
    const wrap = document.createElement('div');
    wrap.className = 'rank-bar-wrap';
    const bar = document.createElement('div');
    bar.className = 'rank-bar';
    bar.style.width = `${72 + (item.value - 3.62) * 220}%`;
    const label = document.createElement('span');
    label.className = 'rank-label';
    label.textContent = item.label;
    wrap.appendChild(bar);
    wrap.appendChild(label);
    const value = document.createElement('div');
    value.className = 'rank-value';
    value.textContent = `${item.value.toFixed(3)}V`;
    row.appendChild(index);
    row.appendChild(wrap);
    row.appendChild(value);
    box.appendChild(row);
  });
}

function renderEventFeed(b) {
  const feed = document.getElementById('eventFeed');
  if (!feed) return;
  const now = new Date();
  const msgs = [
    `${b.name} 数据链路正常，通信延时 < 20ms`,
    `${b.site} 均衡通道 ${b.balanceText}`,
    `${b.name} 当前温差 ${b.deltaT.toFixed(1)}℃，压差 ${b.deltaV}mV`
  ];
  feed.innerHTML = '';
  msgs.forEach((msg, idx) => {
    const row = document.createElement('div');
    row.className = 'event-row';
    const t = document.createElement('div');
    t.className = 'event-time';
    const dt = new Date(now.getTime() - idx * 60000);
    t.textContent = dt.toLocaleTimeString('zh-CN', { hour12: false });
    const txt = document.createElement('div');
    txt.className = 'event-text';
    txt.textContent = msg;
    row.appendChild(t);
    row.appendChild(txt);
    feed.appendChild(row);
  });
}

function renderRadarShape(b) {
  const radar = document.getElementById('radarShape');
  if (!radar) return;
  const capacity = Math.max(56, Math.min(90, Math.round(b.soh)));
  const tempCtrl = Math.max(52, Math.min(92, 100 - Math.round((b.tempMax - 26) * 7)));
  const insulation = b.insulation === '正常' ? 88 : 62;
  const balance = Math.max(55, Math.min(92, Math.round(b.balance)));
  const deltaV = Math.max(45, Math.min(90, 100 - b.deltaV));
  const life = Math.max(55, Math.min(92, Math.round(b.soh - 3)));
  const vals = [capacity, tempCtrl, insulation, balance, deltaV, life];
  const pts = vals.map((v, i) => {
    const angle = (-90 + i * 60) * Math.PI / 180;
    const r = 95 * (v / 100);
    const x = 50 + (r * Math.cos(angle)) / 1.9;
    const y = 50 + (r * Math.sin(angle)) / 1.9;
    return `${x}% ${y}%`;
  }).join(', ');
  radar.style.clipPath = `polygon(${pts})`;
}


document.addEventListener('DOMContentLoaded', () => {
  initInteractiveHud(document);
});
