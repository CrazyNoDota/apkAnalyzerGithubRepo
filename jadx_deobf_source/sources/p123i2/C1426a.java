package p123i2;

import android.content.Context;
import p033I1.C0271C;
import p066R1.AbstractActivityC0657d;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p096b0.C1022o;
import p098b2.InterfaceC1030g;
import p108e1.C1338n;
import p136m0.C1796d;
import p180y1.C2169d;

/* JADX INFO: renamed from: i2.a */
/* JADX INFO: loaded from: classes.dex */
public class C1426a implements InterfaceC0833a, InterfaceC0863a {

    /* JADX INFO: renamed from: f */
    public C1425G f3795f;

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: b */
    public final void mo1140b() {
        C1425G c1425g = this.f3795f;
        c1425g.f3791h = null;
        C1796d c1796d = c1425g.f3789f;
        if (c1796d != null) {
            c1796d.mo3682d();
            c1425g.f3789f = null;
        }
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: c */
    public final void mo1141c() {
        this.f3795f.f3791h = null;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        C1425G.m3075d((InterfaceC1030g) c0271c.f547g, null);
        this.f3795f = null;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: e */
    public final void mo1142e(C1338n c1338n) {
        ((AbstractActivityC0657d) c1338n.f3502a).getIntent().putExtra("PROXY_PACKAGE", "io.flutter.plugins.inapppurchase");
        this.f3795f.f3791h = (AbstractActivityC0657d) c1338n.f3502a;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: f */
    public final void mo1143f(C1338n c1338n) {
        mo1142e(c1338n);
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        InterfaceC1030g interfaceC1030g = (InterfaceC1030g) c0271c.f547g;
        C1425G c1425g = new C1425G((Context) c0271c.f546f, new C1022o(3, interfaceC1030g), new C2169d(12));
        this.f3795f = c1425g;
        C1425G.m3075d(interfaceC1030g, c1425g);
    }
}
