package p104d0;

import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: d0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1318h extends AbstractC1317g {

    /* JADX INFO: renamed from: a */
    public final Object f3462a;

    /* JADX INFO: renamed from: b */
    public final int f3463b;

    /* JADX INFO: renamed from: c */
    public final C1311a f3464c;

    public C1318h(Object obj, int i3, C1311a c1311a) {
        AbstractC0011i.m26e(obj, "value");
        AbstractC0010h.m21p("verificationMode", i3);
        this.f3462a = obj;
        this.f3463b = i3;
        this.f3464c = c1311a;
    }

    @Override // p104d0.AbstractC1317g
    /* JADX INFO: renamed from: a */
    public final Object mo2977a() {
        return this.f3462a;
    }

    @Override // p104d0.AbstractC1317g
    /* JADX INFO: renamed from: d */
    public final AbstractC1317g mo2978d(String str, InterfaceC2199l interfaceC2199l) {
        Object obj = this.f3462a;
        return ((Boolean) interfaceC2199l.mo32j(obj)).booleanValue() ? this : new C1316f(obj, str, this.f3464c, this.f3463b);
    }
}
