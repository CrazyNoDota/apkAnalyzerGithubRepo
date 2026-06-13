package io.flutter.plugins.urllauncher;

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
import p033I1.C0276H;
import p134l2.C1774g;
import p134l2.C1776i;
import p158s.AbstractC2052d;
import p158s.AbstractC2054f;

/* JADX INFO: loaded from: classes.dex */
public class WebViewActivity extends Activity {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f4123j = 0;

    /* JADX INFO: renamed from: h */
    public WebView f4126h;

    /* JADX INFO: renamed from: f */
    public final C0276H f4124f = new C0276H(this);

    /* JADX INFO: renamed from: g */
    public final C1774g f4125g = new C1774g();

    /* JADX INFO: renamed from: i */
    public final IntentFilter f4127i = new IntentFilter("close action");

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map<String, String> mapEmptyMap;
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.f4126h = webView;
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
        this.f4126h.loadUrl(stringExtra, mapEmptyMap);
        this.f4126h.getSettings().setJavaScriptEnabled(booleanExtra);
        this.f4126h.getSettings().setDomStorageEnabled(booleanExtra2);
        this.f4126h.setWebViewClient(this.f4125g);
        this.f4126h.getSettings().setSupportMultipleWindows(true);
        this.f4126h.setWebChromeClient(new C1776i(this));
        IntentFilter intentFilter = this.f4127i;
        int i3 = Build.VERSION.SDK_INT;
        BroadcastReceiver broadcastReceiver = this.f4124f;
        if (i3 >= 33) {
            AbstractC2054f.m3911a(this, broadcastReceiver, intentFilter, null, null, 2);
        } else if (i3 >= 26) {
            AbstractC2052d.m3908a(this, broadcastReceiver, intentFilter, null, null, 2);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f4124f);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 != 4 || !this.f4126h.canGoBack()) {
            return super.onKeyDown(i3, keyEvent);
        }
        this.f4126h.goBack();
        return true;
    }
}
