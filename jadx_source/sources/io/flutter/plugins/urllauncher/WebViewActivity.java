package io.flutter.plugins.urllauncher;

import I1.H;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import l2.C0529g;
import l2.C0531i;
import s.d;
import s.f;

/* JADX INFO: loaded from: classes.dex */
public class WebViewActivity extends Activity {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f3943j = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WebView f3946h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H f3944f = new H(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0529g f3945g = new C0529g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IntentFilter f3947i = new IntentFilter("close action");

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map<String, String> mapEmptyMap;
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.f3946h = webView;
        setContentView(webView);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        boolean booleanExtra = intent.getBooleanExtra("enableJavaScript", false);
        boolean booleanExtra2 = intent.getBooleanExtra("enableDomStorage", false);
        Bundle bundleExtra = intent.getBundleExtra("com.android.browser.headers");
        if (bundleExtra == null) {
            mapEmptyMap = Collections.emptyMap();
        } else {
            HashMap map = new HashMap();
            for (String str : bundleExtra.keySet()) {
                map.put(str, bundleExtra.getString(str));
            }
            mapEmptyMap = map;
        }
        this.f3946h.loadUrl(stringExtra, mapEmptyMap);
        this.f3946h.getSettings().setJavaScriptEnabled(booleanExtra);
        this.f3946h.getSettings().setDomStorageEnabled(booleanExtra2);
        this.f3946h.setWebViewClient(this.f3945g);
        this.f3946h.getSettings().setSupportMultipleWindows(true);
        this.f3946h.setWebChromeClient(new C0531i(this));
        IntentFilter intentFilter = this.f3947i;
        int i3 = Build.VERSION.SDK_INT;
        BroadcastReceiver broadcastReceiver = this.f3944f;
        if (i3 >= 33) {
            f.a(this, broadcastReceiver, intentFilter, null, null, 2);
        } else if (i3 >= 26) {
            d.a(this, broadcastReceiver, intentFilter, null, null, 2);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f3944f);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 != 4 || !this.f3946h.canGoBack()) {
            return super.onKeyDown(i3, keyEvent);
        }
        this.f3946h.goBack();
        return true;
    }
}
