package g0;

import A2.r;
import android.content.Context;
import d0.C0306i;
import h0.InterfaceC0342a;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import p2.C0636f;

/* JADX INFO: renamed from: g0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0326g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0326g f3454a = new C0326g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0636f f3455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0320a f3456c;

    static {
        r.a(InterfaceC0327h.class).b();
        f3455b = new C0636f(C0325f.f3453g);
        f3456c = C0320a.f3435a;
    }

    public static C0321b a(Context context) {
        A2.i.e(context, "context");
        InterfaceC0342a interfaceC0342a = (InterfaceC0342a) f3455b.a();
        if (interfaceC0342a == null) {
            j0.k kVar = j0.k.f4219c;
            if (j0.k.f4219c == null) {
                ReentrantLock reentrantLock = j0.k.f4220d;
                reentrantLock.lock();
                try {
                    if (j0.k.f4219c == null) {
                        j0.i iVar = null;
                        try {
                            C0306i c0306iC = j0.h.c();
                            if (c0306iC != null) {
                                C0306i c0306i = C0306i.f3316k;
                                A2.i.e(c0306i, "other");
                                Object objA = c0306iC.f3321j.a();
                                A2.i.d(objA, "<get-bigInteger>(...)");
                                Object objA2 = c0306i.f3321j.a();
                                A2.i.d(objA2, "<get-bigInteger>(...)");
                                if (((BigInteger) objA).compareTo((BigInteger) objA2) >= 0) {
                                    j0.i iVar2 = new j0.i(context);
                                    if (iVar2.i()) {
                                        iVar = iVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        j0.k.f4219c = new j0.k(iVar);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            interfaceC0342a = j0.k.f4219c;
            A2.i.b(interfaceC0342a);
        }
        int i3 = C0332m.f3466b;
        C0321b c0321b = new C0321b(interfaceC0342a);
        f3456c.getClass();
        return c0321b;
    }
}
