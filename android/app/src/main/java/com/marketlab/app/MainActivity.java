package com.marketlab.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowInsets;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
  private static final String HOME = "file:///android_asset/index.html";
  private static final String ASSET_PREFIX = "file:///android_asset/";
  private WebView view;

  @Override public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    view = new WebView(this);
    view.setBackgroundColor(Color.parseColor("#0b1020"));

    WebSettings s = view.getSettings();
    s.setJavaScriptEnabled(true);          // required by the bundled app
    s.setDomStorageEnabled(true);          // journal notes (localStorage)
    s.setAllowFileAccess(false);           // android_asset URLs do not need this
    s.setAllowContentAccess(false);
    s.setAllowFileAccessFromFileURLs(false);
    s.setAllowUniversalAccessFromFileURLs(false);
    s.setGeolocationEnabled(false);

    // Only bundled pages may load; there is no network use in this release.
    view.setWebViewClient(new WebViewClient() {
      @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
        return !r.getUrl().toString().startsWith(ASSET_PREFIX);
      }
    });

    // Targeting API 35 draws edge-to-edge; keep content clear of system bars.
    view.setOnApplyWindowInsetsListener((v, insets) -> {
      int l, t, r, b;
      if (Build.VERSION.SDK_INT >= 30) {
        android.graphics.Insets i = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        l = i.left; t = i.top; r = i.right; b = i.bottom;
      } else {
        l = insets.getSystemWindowInsetLeft(); t = insets.getSystemWindowInsetTop();
        r = insets.getSystemWindowInsetRight(); b = insets.getSystemWindowInsetBottom();
      }
      v.setPadding(l, t, r, b);
      return insets;
    });

    setContentView(view);
    if (savedInstanceState != null) view.restoreState(savedInstanceState); else view.loadUrl(HOME);
  }

  @Override protected void onSaveInstanceState(Bundle out) {
    super.onSaveInstanceState(out);
    view.saveState(out);
  }

  @Override public void onBackPressed() {
    if (view.canGoBack()) view.goBack(); else super.onBackPressed();
  }
}
