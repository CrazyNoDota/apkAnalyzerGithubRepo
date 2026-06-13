package p030H2;

import java.util.Iterator;
import p026G2.InterfaceC0237b;

/* JADX INFO: renamed from: H2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0252c implements InterfaceC0237b {

    /* JADX INFO: renamed from: a */
    public final String f501a;

    /* JADX INFO: renamed from: b */
    public final int f502b;

    /* JADX INFO: renamed from: c */
    public final int f503c;

    /* JADX INFO: renamed from: d */
    public final C0259j f504d;

    public C0252c(String str, int i3, int i4, C0259j c0259j) {
        this.f501a = str;
        this.f502b = i3;
        this.f503c = i4;
        this.f504d = c0259j;
    }

    @Override // p026G2.InterfaceC0237b
    public final Iterator iterator() {
        return new C0251b(this);
    }
}
