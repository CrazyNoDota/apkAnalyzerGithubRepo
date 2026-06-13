package p081W0;

import java.util.concurrent.Executor;
import p009C0.RunnableC0104j;

/* JADX INFO: renamed from: W0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0808l implements InterfaceC0810n, InterfaceC0801e, InterfaceC0800d, InterfaceC0798b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1994f;

    /* JADX INFO: renamed from: g */
    public final Executor f1995g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC0797a f1996h;

    /* JADX INFO: renamed from: i */
    public final C0813q f1997i;

    public /* synthetic */ C0808l(Executor executor, InterfaceC0797a interfaceC0797a, C0813q c0813q, int i3) {
        this.f1994f = i3;
        this.f1995g = executor;
        this.f1996h = interfaceC0797a;
        this.f1997i = c0813q;
    }

    @Override // p081W0.InterfaceC0810n
    /* JADX INFO: renamed from: a */
    public final void mo1498a(AbstractC0804h abstractC0804h) {
        switch (this.f1994f) {
            case 0:
                this.f1995g.execute(new RunnableC0104j(this, abstractC0804h, 4, false));
                break;
            default:
                this.f1995g.execute(new RunnableC0104j(this, abstractC0804h, 5, false));
                break;
        }
    }

    @Override // p081W0.InterfaceC0798b
    /* JADX INFO: renamed from: b */
    public void mo1486b() {
        this.f1997i.m1507n();
    }

    @Override // p081W0.InterfaceC0800d
    /* JADX INFO: renamed from: d */
    public void mo1487d(Exception exc) {
        this.f1997i.m1505l(exc);
    }

    @Override // p081W0.InterfaceC0801e
    /* JADX INFO: renamed from: p */
    public void mo758p(Object obj) {
        this.f1997i.m1506m(obj);
    }
}
