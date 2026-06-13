package p138m2;

import android.webkit.JavascriptInterface;
import p033I1.RunnableC0300m;

/* JADX INFO: renamed from: m2.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1879w {

    /* JADX INFO: renamed from: a */
    public final String f5254a;

    /* JADX INFO: renamed from: b */
    public final C1871o f5255b;

    public C1879w(String str, C1871o c1871o) {
        this.f5254a = str;
        this.f5255b = c1871o;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        C1871o c1871o = this.f5255b;
        c1871o.f5234a.m706f(new RunnableC0300m(this, 6, str));
    }
}
