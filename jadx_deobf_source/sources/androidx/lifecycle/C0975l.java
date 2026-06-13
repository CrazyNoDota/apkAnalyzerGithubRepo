package androidx.lifecycle;

import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: androidx.lifecycle.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0975l {

    /* JADX INFO: renamed from: a */
    public EnumC0969f f2676a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0973j f2677b;

    /* JADX INFO: renamed from: a */
    public final void m2119a(InterfaceC0974k interfaceC0974k, EnumC0968e enumC0968e) {
        EnumC0969f enumC0969fM2116a = enumC0968e.m2116a();
        EnumC0969f enumC0969f = this.f2676a;
        AbstractC0011i.m26e(enumC0969f, "state1");
        if (enumC0969fM2116a.compareTo(enumC0969f) < 0) {
            enumC0969f = enumC0969fM2116a;
        }
        this.f2676a = enumC0969f;
        this.f2677b.mo1460a(interfaceC0974k, enumC0968e);
        this.f2676a = enumC0969fM2116a;
    }
}
