package p104d0;

import android.util.Log;
import java.util.ArrayList;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p009C0.C0109o;
import p028H0.C0248b;
import p045M.AbstractC0509j;
import p046M0.AbstractC0511a;
import p154q2.C1985a;
import p154q2.C1996l;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: d0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1316f extends AbstractC1317g {

    /* JADX INFO: renamed from: a */
    public final Object f3458a;

    /* JADX INFO: renamed from: b */
    public final String f3459b;

    /* JADX INFO: renamed from: c */
    public final int f3460c;

    /* JADX INFO: renamed from: d */
    public final C0109o f3461d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [q2.l] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public C1316f(Object obj, String str, C1311a c1311a, int i3) {
        AbstractC0011i.m26e(obj, "value");
        AbstractC0010h.m21p("verificationMode", i3);
        this.f3458a = obj;
        this.f3459b = str;
        this.f3460c = i3;
        String strM2979b = AbstractC1317g.m2979b(obj, str);
        AbstractC0011i.m26e(strM2979b, "message");
        C0109o c0109o = new C0109o(strM2979b);
        StackTraceElement[] stackTrace = c0109o.getStackTrace();
        AbstractC0011i.m25d(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC0010h.m14i(length, "Requested element count ", " is less than zero.").toString());
        }
        ?? arrayList = C1996l.f5533f;
        if (length != 0) {
            int length2 = stackTrace.length;
            if (length >= length2) {
                int length3 = stackTrace.length;
                if (length3 != 0) {
                    arrayList = length3 != 1 ? new ArrayList(new C1985a(stackTrace, false)) : AbstractC0511a.m1037v(stackTrace[0]);
                }
            } else if (length == 1) {
                arrayList = AbstractC0511a.m1037v(stackTrace[length2 - 1]);
            } else {
                arrayList = new ArrayList(length);
                for (int i4 = length2 - length; i4 < length2; i4++) {
                    arrayList.add(stackTrace[i4]);
                }
            }
        }
        c0109o.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
        this.f3461d = c0109o;
    }

    @Override // p104d0.AbstractC1317g
    /* JADX INFO: renamed from: a */
    public final Object mo2977a() throws C0109o {
        int iM989b = AbstractC0509j.m989b(this.f3460c);
        if (iM989b == 0) {
            throw this.f3461d;
        }
        if (iM989b != 1) {
            if (iM989b == 2) {
                return null;
            }
            throw new C0248b();
        }
        String strM2979b = AbstractC1317g.m2979b(this.f3458a, this.f3459b);
        AbstractC0011i.m26e(strM2979b, "message");
        Log.d("f", strM2979b);
        return null;
    }

    @Override // p104d0.AbstractC1317g
    /* JADX INFO: renamed from: d */
    public final AbstractC1317g mo2978d(String str, InterfaceC2199l interfaceC2199l) {
        return this;
    }
}
