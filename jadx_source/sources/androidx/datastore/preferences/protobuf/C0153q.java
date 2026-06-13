package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0153q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f2510c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f2511a = X.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2512b;

    static {
        new C0153q(0);
    }

    public C0153q() {
    }

    public static void b(C0148l c0148l, q0 q0Var, int i3, Object obj) {
        if (q0Var == q0.f2514i) {
            c0148l.z1(i3, 3);
            ((AbstractC0137a) obj).b(c0148l);
            c0148l.z1(i3, 4);
            return;
        }
        c0148l.z1(i3, q0Var.f2518g);
        switch (q0Var.ordinal()) {
            case 0:
                c0148l.u1(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0148l.s1(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0148l.D1(((Long) obj).longValue());
                break;
            case 3:
                c0148l.D1(((Long) obj).longValue());
                break;
            case 4:
                c0148l.w1(((Integer) obj).intValue());
                break;
            case 5:
                c0148l.u1(((Long) obj).longValue());
                break;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                c0148l.s1(((Integer) obj).intValue());
                break;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                c0148l.m1(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof C0143g)) {
                    c0148l.y1((String) obj);
                } else {
                    c0148l.q1((C0143g) obj);
                }
                break;
            case 9:
                ((AbstractC0137a) obj).b(c0148l);
                break;
            case 10:
                AbstractC0137a abstractC0137a = (AbstractC0137a) obj;
                c0148l.getClass();
                c0148l.B1(((AbstractC0157v) abstractC0137a).a(null));
                abstractC0137a.b(c0148l);
                break;
            case 11:
                if (!(obj instanceof C0143g)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0148l.B1(length);
                    c0148l.n1(bArr, 0, length);
                } else {
                    c0148l.q1((C0143g) obj);
                }
                break;
            case 12:
                c0148l.B1(((Integer) obj).intValue());
                break;
            case 13:
                c0148l.w1(((Integer) obj).intValue());
                break;
            case 14:
                c0148l.s1(((Integer) obj).intValue());
                break;
            case 15:
                c0148l.u1(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c0148l.B1((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c0148l.D1((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.f2512b) {
            return;
        }
        X x2 = this.f2511a;
        int size = x2.f2440f.size();
        for (int i3 = 0; i3 < size; i3++) {
            Map.Entry entryC = x2.c(i3);
            if (entryC.getValue() instanceof AbstractC0157v) {
                AbstractC0157v abstractC0157v = (AbstractC0157v) entryC.getValue();
                abstractC0157v.getClass();
                S s3 = S.f2426c;
                s3.getClass();
                s3.a(abstractC0157v.getClass()).d(abstractC0157v);
                abstractC0157v.j();
            }
        }
        if (!x2.f2442h) {
            if (x2.f2440f.size() > 0) {
                x2.c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = x2.d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!x2.f2442h) {
            x2.f2441g = x2.f2441g.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(x2.f2441g);
            x2.f2444j = x2.f2444j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(x2.f2444j);
            x2.f2442h = true;
        }
        this.f2512b = true;
    }

    public final Object clone() {
        C0153q c0153q = new C0153q();
        X x2 = this.f2511a;
        if (x2.f2440f.size() > 0) {
            Map.Entry entryC = x2.c(0);
            if (entryC.getKey() != null) {
                throw new ClassCastException();
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = x2.d().iterator();
        if (!it.hasNext()) {
            return c0153q;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0153q) {
            return this.f2511a.equals(((C0153q) obj).f2511a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2511a.hashCode();
    }

    public C0153q(int i3) {
        a();
        a();
    }
}
