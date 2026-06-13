package p066R1;

import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.embedding.engine.renderer.InterfaceC1462k;
import p033I1.RunnableC0272D;

/* JADX INFO: renamed from: R1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0667n implements InterfaceC1462k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1461j f1584a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC0272D f1585b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0668o f1586c;

    public C0667n(C0668o c0668o, C1461j c1461j, RunnableC0272D runnableC0272D) {
        this.f1586c = c0668o;
        this.f1584a = c1461j;
        this.f1585b = runnableC0272D;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1462k
    /* JADX INFO: renamed from: b */
    public final void mo1215b() {
        C0661h c0661h;
        this.f1584a.m3090g(this);
        this.f1585b.run();
        C0668o c0668o = this.f1586c;
        if ((c0668o.f1593i instanceof C0661h) || (c0661h = c0668o.f1592h) == null) {
            return;
        }
        c0661h.mo1240c();
        C0661h c0661h2 = c0668o.f1592h;
        if (c0661h2 != null) {
            c0661h2.f1566f.close();
            c0668o.removeView(c0668o.f1592h);
            c0668o.f1592h = null;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1462k
    /* JADX INFO: renamed from: a */
    public final void mo1214a() {
    }
}
