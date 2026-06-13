package d0;

import C0.o;
import M.j;
import android.util.Log;
import java.util.ArrayList;
import q2.C0642a;
import q2.l;

/* JADX INFO: renamed from: d0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0303f extends AbstractC0304g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f3312d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [q2.l] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public C0303f(Object obj, String str, C0298a c0298a, int i3) {
        A2.i.e(obj, "value");
        A2.h.p("verificationMode", i3);
        this.f3309a = obj;
        this.f3310b = str;
        this.f3311c = i3;
        String strB = AbstractC0304g.b(obj, str);
        A2.i.e(strB, "message");
        o oVar = new o(strB);
        StackTraceElement[] stackTrace = oVar.getStackTrace();
        A2.i.d(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(A2.h.i(length, "Requested element count ", " is less than zero.").toString());
        }
        ?? arrayList = l.f5286f;
        if (length != 0) {
            int length2 = stackTrace.length;
            if (length >= length2) {
                int length3 = stackTrace.length;
                if (length3 != 0) {
                    arrayList = length3 != 1 ? new ArrayList(new C0642a(stackTrace, false)) : M0.a.v(stackTrace[0]);
                }
            } else if (length == 1) {
                arrayList = M0.a.v(stackTrace[length2 - 1]);
            } else {
                arrayList = new ArrayList(length);
                for (int i4 = length2 - length; i4 < length2; i4++) {
                    arrayList.add(stackTrace[i4]);
                }
            }
        }
        oVar.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
        this.f3312d = oVar;
    }

    @Override // d0.AbstractC0304g
    public final Object a() throws o {
        int iB = j.b(this.f3311c);
        if (iB == 0) {
            throw this.f3312d;
        }
        if (iB != 1) {
            if (iB == 2) {
                return null;
            }
            throw new H0.b();
        }
        String strB = AbstractC0304g.b(this.f3309a, this.f3310b);
        A2.i.e(strB, "message");
        Log.d("f", strB);
        return null;
    }

    @Override // d0.AbstractC0304g
    public final AbstractC0304g d(String str, z2.l lVar) {
        return this;
    }
}
