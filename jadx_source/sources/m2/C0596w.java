package m2;

import I1.RunnableC0038m;
import android.webkit.JavascriptInterface;

/* JADX INFO: renamed from: m2.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0596w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0588o f5022b;

    public C0596w(String str, C0588o c0588o) {
        this.f5021a = str;
        this.f5022b = c0588o;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        C0588o c0588o = this.f5022b;
        c0588o.f5001a.f(new RunnableC0038m(this, 6, str));
    }
}
