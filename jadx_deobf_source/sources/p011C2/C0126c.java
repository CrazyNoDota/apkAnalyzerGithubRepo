package p011C2;

import java.util.Random;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: C2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0126c extends AbstractC0124a {

    /* JADX INFO: renamed from: h */
    public final C0125b f191h = new C0125b(0);

    @Override // p011C2.AbstractC0124a
    /* JADX INFO: renamed from: a */
    public final Random mo478a() {
        Object obj = this.f191h.get();
        AbstractC0011i.m25d(obj, "get(...)");
        return (Random) obj;
    }
}
