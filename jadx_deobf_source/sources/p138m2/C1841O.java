package p138m2;

import p150p2.AbstractC1946e;
import p150p2.C1945d;

/* JADX INFO: renamed from: m2.O */
/* JADX INFO: loaded from: classes.dex */
public final class C1841O {

    /* JADX INFO: renamed from: a */
    public final Object f5135a;

    /* JADX INFO: renamed from: b */
    public final Object f5136b;

    /* JADX INFO: renamed from: c */
    public final Throwable f5137c;

    /* JADX INFO: renamed from: d */
    public final boolean f5138d;

    public C1841O(Object obj) {
        this.f5135a = obj;
        boolean z3 = obj instanceof C1945d;
        this.f5136b = z3 ? null : obj;
        this.f5137c = AbstractC1946e.m3807a(obj);
        this.f5138d = z3;
    }
}
