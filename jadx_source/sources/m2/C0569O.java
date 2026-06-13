package m2;

import p2.AbstractC0635e;
import p2.C0634d;

/* JADX INFO: renamed from: m2.O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0569O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f4906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4907d;

    public C0569O(Object obj) {
        this.f4904a = obj;
        boolean z3 = obj instanceof C0634d;
        this.f4905b = z3 ? null : obj;
        this.f4906c = AbstractC0635e.a(obj);
        this.f4907d = z3;
    }
}
