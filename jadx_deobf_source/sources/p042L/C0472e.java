package p042L;

import java.util.LinkedHashSet;
import p003A2.AbstractC0011i;
import p013D0.C0136g;
import p049N.C0541d;
import p067R2.C0688i;
import p150p2.C1947f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: L.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0472e {

    /* JADX INFO: renamed from: e */
    public static final LinkedHashSet f1075e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public static final C0136g f1076f = new C0136g(3);

    /* JADX INFO: renamed from: a */
    public final C0688i f1077a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2203p f1078b;

    /* JADX INFO: renamed from: c */
    public final C0541d f1079c;

    /* JADX INFO: renamed from: d */
    public final C1947f f1080d;

    public C0472e(C0688i c0688i, C0541d c0541d) {
        C0470c c0470c = C0470c.f1072g;
        AbstractC0011i.m26e(c0688i, "fileSystem");
        this.f1077a = c0688i;
        this.f1078b = c0470c;
        this.f1079c = c0541d;
        this.f1080d = new C1947f(new C0471d(this, 0));
    }
}
