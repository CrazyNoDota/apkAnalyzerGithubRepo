package p173w1;

import p163t1.C2074b;
import p163t1.C2075c;
import p163t1.InterfaceC2079g;

/* JADX INFO: renamed from: w1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2126h implements InterfaceC2079g {

    /* JADX INFO: renamed from: a */
    public boolean f5754a = false;

    /* JADX INFO: renamed from: b */
    public boolean f5755b = false;

    /* JADX INFO: renamed from: c */
    public C2075c f5756c;

    /* JADX INFO: renamed from: d */
    public final C2124f f5757d;

    public C2126h(C2124f c2124f) {
        this.f5757d = c2124f;
    }

    @Override // p163t1.InterfaceC2079g
    /* JADX INFO: renamed from: a */
    public final InterfaceC2079g mo3919a(String str) {
        if (this.f5754a) {
            throw new C2074b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f5754a = true;
        this.f5757d.m3974b(this.f5756c, str, this.f5755b);
        return this;
    }

    @Override // p163t1.InterfaceC2079g
    /* JADX INFO: renamed from: b */
    public final InterfaceC2079g mo3920b(boolean z3) {
        if (this.f5754a) {
            throw new C2074b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f5754a = true;
        this.f5757d.m3973a(this.f5756c, z3 ? 1 : 0, this.f5755b);
        return this;
    }
}
