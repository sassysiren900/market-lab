# Source overview
- Front end: single-page HTML/CSS/JavaScript, no external runtime dependencies.
- Data: locally generated synthetic price series; no network calls.
- Indicators: EMA 9/21 over the full series and a 14-period RSI with Wilder smoothing. The timeframe selector scales simulated volatility; each instrument has its own price level and decimals.
- Notes: browser localStorage only, with per-note and delete-all controls and guarded storage calls.
- Android: minimal Java Activity hosting the same static UI in WebView, with file access off, navigation limited to bundled pages, back-button handling, state restore on rotation and edge-to-edge inset padding.
- Security posture: no INTERNET permission, no broker integration, no credential fields, no payment flows.
- Known limitation: not a live market terminal; no backend, account system, push notifications, market feed, or trade execution.
