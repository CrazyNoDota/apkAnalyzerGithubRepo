package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p045M.C0510k;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0950q {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f2635c = 0;

    /* JADX INFO: renamed from: a */
    public final C0915X f2636a = C0915X.m1920f();

    /* JADX INFO: renamed from: b */
    public boolean f2637b;

    static {
        new C0950q(0);
    }

    public C0950q() {
    }

    /* JADX INFO: renamed from: b */
    public static void m2092b(C0940l c0940l, EnumC0951q0 enumC0951q0, int i3, Object obj) {
        if (enumC0951q0 == EnumC0951q0.f2639i) {
            c0940l.m2089z1(i3, 3);
            ((AbstractC0918a) obj).mo1930b(c0940l);
            c0940l.m2089z1(i3, 4);
            return;
        }
        c0940l.m2089z1(i3, enumC0951q0.f2643g);
        switch (enumC0951q0.ordinal()) {
            case 0:
                c0940l.m2084u1(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0940l.m2082s1(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0940l.m2068D1(((Long) obj).longValue());
                break;
            case 3:
                c0940l.m2068D1(((Long) obj).longValue());
                break;
            case 4:
                c0940l.m2086w1(((Integer) obj).intValue());
                break;
            case 5:
                c0940l.m2084u1(((Long) obj).longValue());
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                c0940l.m2082s1(((Integer) obj).intValue());
                break;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                c0940l.m2076m1(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof C0930g)) {
                    c0940l.m2088y1((String) obj);
                } else {
                    c0940l.m2080q1((C0930g) obj);
                }
                break;
            case 9:
                ((AbstractC0918a) obj).mo1930b(c0940l);
                break;
            case 10:
                AbstractC0918a abstractC0918a = (AbstractC0918a) obj;
                c0940l.getClass();
                c0940l.m2066B1(((AbstractC0957v) abstractC0918a).mo1929a(null));
                abstractC0918a.mo1930b(c0940l);
                break;
            case 11:
                if (!(obj instanceof C0930g)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0940l.m2066B1(length);
                    c0940l.m2077n1(bArr, 0, length);
                } else {
                    c0940l.m2080q1((C0930g) obj);
                }
                break;
            case 12:
                c0940l.m2066B1(((Integer) obj).intValue());
                break;
            case 13:
                c0940l.m2086w1(((Integer) obj).intValue());
                break;
            case 14:
                c0940l.m2082s1(((Integer) obj).intValue());
                break;
            case 15:
                c0940l.m2084u1(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c0940l.m2066B1((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c0940l.m2068D1((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2093a() {
        if (this.f2637b) {
            return;
        }
        C0915X c0915x = this.f2636a;
        int size = c0915x.f2559f.size();
        for (int i3 = 0; i3 < size; i3++) {
            Map.Entry entryM1923c = c0915x.m1923c(i3);
            if (entryM1923c.getValue() instanceof AbstractC0957v) {
                AbstractC0957v abstractC0957v = (AbstractC0957v) entryM1923c.getValue();
                abstractC0957v.getClass();
                C0910S c0910s = C0910S.f2545c;
                c0910s.getClass();
                c0910s.m1867a(abstractC0957v.getClass()).mo1848d(abstractC0957v);
                abstractC0957v.m2105j();
            }
        }
        if (!c0915x.f2561h) {
            if (c0915x.f2559f.size() > 0) {
                c0915x.m1923c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = c0915x.m1924d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c0915x.f2561h) {
            c0915x.f2560g = c0915x.f2560g.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c0915x.f2560g);
            c0915x.f2563j = c0915x.f2563j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c0915x.f2563j);
            c0915x.f2561h = true;
        }
        this.f2637b = true;
    }

    public final Object clone() {
        C0950q c0950q = new C0950q();
        C0915X c0915x = this.f2636a;
        if (c0915x.f2559f.size() > 0) {
            Map.Entry entryM1923c = c0915x.m1923c(0);
            if (entryM1923c.getKey() != null) {
                throw new ClassCastException();
            }
            entryM1923c.getValue();
            throw null;
        }
        Iterator it = c0915x.m1924d().iterator();
        if (!it.hasNext()) {
            return c0950q;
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
        if (obj instanceof C0950q) {
            return this.f2636a.equals(((C0950q) obj).f2636a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2636a.hashCode();
    }

    public C0950q(int i3) {
        m2093a();
        m2093a();
    }
}
