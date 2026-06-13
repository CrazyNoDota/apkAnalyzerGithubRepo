package p045M;

import androidx.datastore.preferences.protobuf.AbstractC0955t;
import androidx.datastore.preferences.protobuf.AbstractC0957v;
import androidx.datastore.preferences.protobuf.C0912U;
import androidx.datastore.preferences.protobuf.C0930g;
import androidx.datastore.preferences.protobuf.C0956u;
import androidx.datastore.preferences.protobuf.InterfaceC0909Q;

/* JADX INFO: renamed from: M.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0510k extends AbstractC0957v {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C0510k DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC0909Q PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C0510k c0510k = new C0510k();
        DEFAULT_INSTANCE = c0510k;
        AbstractC0957v.m2101l(C0510k.class, c0510k);
    }

    /* JADX INFO: renamed from: F */
    public static C0508i m991F() {
        return (C0508i) ((AbstractC0955t) DEFAULT_INSTANCE.mo982e(5));
    }

    /* JADX INFO: renamed from: n */
    public static void m992n(C0510k c0510k, long j3) {
        c0510k.valueCase_ = 4;
        c0510k.value_ = Long.valueOf(j3);
    }

    /* JADX INFO: renamed from: o */
    public static void m993o(C0510k c0510k, String str) {
        c0510k.getClass();
        str.getClass();
        c0510k.valueCase_ = 5;
        c0510k.value_ = str;
    }

    /* JADX INFO: renamed from: p */
    public static void m994p(C0510k c0510k, C0507h c0507h) {
        c0510k.getClass();
        c0510k.value_ = c0507h;
        c0510k.valueCase_ = 6;
    }

    /* JADX INFO: renamed from: q */
    public static void m995q(C0510k c0510k, double d3) {
        c0510k.valueCase_ = 7;
        c0510k.value_ = Double.valueOf(d3);
    }

    /* JADX INFO: renamed from: r */
    public static void m996r(C0510k c0510k, C0930g c0930g) {
        c0510k.getClass();
        c0510k.valueCase_ = 8;
        c0510k.value_ = c0930g;
    }

    /* JADX INFO: renamed from: s */
    public static void m997s(C0510k c0510k, boolean z3) {
        c0510k.valueCase_ = 1;
        c0510k.value_ = Boolean.valueOf(z3);
    }

    /* JADX INFO: renamed from: t */
    public static void m998t(C0510k c0510k, float f2) {
        c0510k.valueCase_ = 2;
        c0510k.value_ = Float.valueOf(f2);
    }

    /* JADX INFO: renamed from: u */
    public static void m999u(C0510k c0510k, int i3) {
        c0510k.valueCase_ = 3;
        c0510k.value_ = Integer.valueOf(i3);
    }

    /* JADX INFO: renamed from: x */
    public static C0510k m1000x() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final int m1001A() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: B */
    public final long m1002B() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: C */
    public final String m1003C() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: D */
    public final C0507h m1004D() {
        return this.valueCase_ == 6 ? (C0507h) this.value_ : C0507h.m985o();
    }

    /* JADX INFO: renamed from: E */
    public final int m1005E() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                return 6;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return 7;
            case BYTES_FIELD_NUMBER /* 8 */:
                return 8;
            default:
                return 0;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0957v
    /* JADX INFO: renamed from: e */
    public final Object mo982e(int i3) {
        switch (AbstractC0509j.m989b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0912U(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C0507h.class});
            case 3:
                return new C0510k();
            case 4:
                return new C0508i(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC0909Q c0956u = PARSER;
                if (c0956u == null) {
                    synchronized (C0510k.class) {
                        try {
                            c0956u = PARSER;
                            if (c0956u == null) {
                                c0956u = new C0956u();
                                PARSER = c0956u;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return c0956u;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m1006v() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final C0930g m1007w() {
        return this.valueCase_ == 8 ? (C0930g) this.value_ : C0930g.f2589h;
    }

    /* JADX INFO: renamed from: y */
    public final double m1008y() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: z */
    public final float m1009z() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }
}
