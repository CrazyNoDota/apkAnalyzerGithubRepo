package p058P1;

import android.content.Context;
import android.content.Intent;
import p003A2.AbstractC0011i;
import p009C0.C0098d;
import p033I1.C0271C;
import p047M1.C0515c;
import p066R1.AbstractActivityC0657d;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p098b2.C1024a;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1036m;
import p108e1.C1338n;

/* JADX INFO: renamed from: P1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0605a implements InterfaceC0833a, InterfaceC1036m, InterfaceC0863a {

    /* JADX INFO: renamed from: f */
    public C0098d f1399f;

    /* JADX INFO: renamed from: g */
    public AbstractActivityC0657d f1400g;

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: b */
    public final void mo1140b() {
        this.f1400g = null;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: c */
    public final void mo1141c() {
        this.f1400g = null;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        AbstractC0011i.m26e(c0271c, "binding");
        C0098d c0098d = this.f1399f;
        if (c0098d != null) {
            c0098d.m423P(null);
        } else {
            AbstractC0011i.m28g("channel");
            throw null;
        }
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: e */
    public final void mo1142e(C1338n c1338n) {
        AbstractC0011i.m26e(c1338n, "binding");
        this.f1400g = (AbstractActivityC0657d) c1338n.f3502a;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: f */
    public final void mo1143f(C1338n c1338n) {
        AbstractC0011i.m26e(c1338n, "binding");
        this.f1400g = (AbstractActivityC0657d) c1338n.f3502a;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        AbstractC0011i.m26e(c0271c, "flutterPluginBinding");
        AbstractC0011i.m25d((Context) c0271c.f546f, "flutterPluginBinding.applicationContext");
        C0098d c0098d = new C0098d((InterfaceC1030g) c0271c.f547g, "restart");
        this.f1399f = c0098d;
        c0098d.m423P(this);
    }

    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    public final void mo385h(C1024a c1024a, C0515c c0515c) {
        AbstractC0011i.m26e(c1024a, "call");
        if (!AbstractC0011i.m22a((String) c1024a.f2902g, "restartApp")) {
            c0515c.mo1062c();
            return;
        }
        AbstractActivityC0657d abstractActivityC0657d = this.f1400g;
        if (abstractActivityC0657d != null) {
            Intent launchIntentForPackage = abstractActivityC0657d.getPackageManager().getLaunchIntentForPackage(abstractActivityC0657d.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268468224);
            }
            abstractActivityC0657d.startActivity(launchIntentForPackage);
            abstractActivityC0657d.finishAffinity();
        }
        c0515c.mo1061b("ok");
    }
}
