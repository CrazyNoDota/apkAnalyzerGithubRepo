package p138m2;

import android.webkit.DownloadListener;
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p098b2.InterfaceC1030g;
import p128k.AbstractC1664d0;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: m2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1874r implements DownloadListener {

    /* JADX INFO: renamed from: a */
    public final C1867k f5242a;

    public C1874r(C1867k c1867k) {
        this.f5242a = c1867k;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(final String str, final String str2, final String str3, final String str4, final long j3) {
        C1867k c1867k = this.f5242a;
        c1867k.f5222a.m706f(new Runnable() { // from class: m2.p
            @Override // java.lang.Runnable
            public final void run() {
                C1873q c1873q = new C1873q(0);
                C1874r c1874r = this.f5235f;
                C1867k c1867k2 = c1874r.f5242a;
                String str5 = str;
                AbstractC0011i.m26e(str5, "urlArg");
                String str6 = str2;
                AbstractC0011i.m26e(str6, "userAgentArg");
                String str7 = str3;
                AbstractC0011i.m26e(str7, "contentDispositionArg");
                String str8 = str4;
                AbstractC0011i.m26e(str8, "mimetypeArg");
                C0273E c0273e = c1867k2.f5222a;
                c0273e.getClass();
                if (!((C1858d) c0273e.f554h).m3754d(c1874r)) {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `DownloadListener.onDownloadStart` failed because native instance was not in the instance manager.", "");
                } else {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1874r, str5, str6, str7, str8, Long.valueOf(j3)), new C1829C(1, c1873q));
                }
            }
        });
    }
}
