package k2;

import J.C0087s;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: k2.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0485A extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0087s f4541k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0485A(C0087s c0087s, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f4541k = c0087s;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f4539i = obj;
        this.f4540j |= Integer.MIN_VALUE;
        return this.f4541k.b(null, this);
    }
}
