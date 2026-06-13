package p015D2;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p003A2.AbstractC0011i;
import p011C2.AbstractC0124a;

/* JADX INFO: renamed from: D2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0148a extends AbstractC0124a {
    @Override // p011C2.AbstractC0124a
    /* JADX INFO: renamed from: a */
    public final Random mo478a() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        AbstractC0011i.m25d(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
