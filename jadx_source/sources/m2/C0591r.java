package m2;

import android.webkit.DownloadListener;
import q2.AbstractC0646e;

/* JADX INFO: renamed from: m2.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0591r implements DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0584k f5009a;

    public C0591r(C0584k c0584k) {
        this.f5009a = c0584k;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(final String str, final String str2, final String str3, final String str4, final long j3) {
        C0584k c0584k = this.f5009a;
        c0584k.f4989a.f(new Runnable() { // from class: m2.p
            @Override // java.lang.Runnable
            public final void run() {
                C0590q c0590q = new C0590q(0);
                C0591r c0591r = this.f5002f;
                C0584k c0584k2 = c0591r.f5009a;
                String str5 = str;
                A2.i.e(str5, "urlArg");
                String str6 = str2;
                A2.i.e(str6, "userAgentArg");
                String str7 = str3;
                A2.i.e(str7, "contentDispositionArg");
                String str8 = str4;
                A2.i.e(str8, "mimetypeArg");
                I1.E e = c0584k2.f4989a;
                e.getClass();
                if (!((C0577d) e.f520h).d(c0591r)) {
                    k.d0.g("missing-instance-error", "Callback to `DownloadListener.onDownloadStart` failed because native instance was not in the instance manager.", "");
                } else {
                    new I1.C((b2.g) e.f519g, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart", e.d(), (G0.f) null).o(AbstractC0646e.N(c0591r, str5, str6, str7, str8, Long.valueOf(j3)), new C0557C(1, c0590q));
                }
            }
        });
    }
}
