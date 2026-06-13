package p134l2;

import android.content.Context;
import android.util.Log;
import p033I1.C0271C;
import p066R1.AbstractActivityC0657d;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p098b2.InterfaceC1030g;
import p108e1.C1338n;
import p131k2.C1744h;

/* JADX INFO: renamed from: l2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1773f implements InterfaceC0833a, InterfaceC0863a {

    /* JADX INFO: renamed from: f */
    public C1744h f4898f;

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: b */
    public final void mo1140b() {
        C1744h c1744h = this.f4898f;
        if (c1744h == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            c1744h.f4816i = null;
        }
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: c */
    public final void mo1141c() {
        mo1140b();
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        if (this.f4898f == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
        } else {
            C1744h.m3657y((InterfaceC1030g) c0271c.f547g, null);
            this.f4898f = null;
        }
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: e */
    public final void mo1142e(C1338n c1338n) {
        C1744h c1744h = this.f4898f;
        if (c1744h == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            c1744h.f4816i = (AbstractActivityC0657d) c1338n.f3502a;
        }
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: f */
    public final void mo1143f(C1338n c1338n) {
        mo1142e(c1338n);
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        C1744h c1744h = new C1744h((Context) c0271c.f546f);
        this.f4898f = c1744h;
        C1744h.m3657y((InterfaceC1030g) c0271c.f547g, c1744h);
    }
}
