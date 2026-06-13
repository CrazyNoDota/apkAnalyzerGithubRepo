package p045M;

import androidx.datastore.preferences.protobuf.AbstractC0955t;
import androidx.datastore.preferences.protobuf.AbstractC0957v;
import androidx.datastore.preferences.protobuf.C0900H;
import androidx.datastore.preferences.protobuf.C0910S;
import androidx.datastore.preferences.protobuf.C0912U;
import androidx.datastore.preferences.protobuf.C0921b0;
import androidx.datastore.preferences.protobuf.C0934i;
import androidx.datastore.preferences.protobuf.C0936j;
import androidx.datastore.preferences.protobuf.C0944n;
import androidx.datastore.preferences.protobuf.C0956u;
import androidx.datastore.preferences.protobuf.C0961z;
import androidx.datastore.preferences.protobuf.InterfaceC0909Q;
import androidx.datastore.preferences.protobuf.InterfaceC0913V;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: M.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0505f extends AbstractC0957v {
    private static final C0505f DEFAULT_INSTANCE;
    private static volatile InterfaceC0909Q PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C0900H preferences_ = C0900H.f2520g;

    static {
        C0505f c0505f = new C0505f();
        DEFAULT_INSTANCE = c0505f;
        AbstractC0957v.m2101l(C0505f.class, c0505f);
    }

    /* JADX INFO: renamed from: n */
    public static C0900H m979n(C0505f c0505f) {
        C0900H c0900h = c0505f.preferences_;
        if (!c0900h.f2521f) {
            c0505f.preferences_ = c0900h.m1820b();
        }
        return c0505f.preferences_;
    }

    /* JADX INFO: renamed from: p */
    public static C0503d m980p() {
        return (C0503d) ((AbstractC0955t) DEFAULT_INSTANCE.mo982e(5));
    }

    /* JADX INFO: renamed from: q */
    public static C0505f m981q(InputStream inputStream) {
        C0505f c0505f = DEFAULT_INSTANCE;
        C0934i c0934i = new C0934i(inputStream);
        C0944n c0944nM2091a = C0944n.m2091a();
        AbstractC0957v abstractC0957vM2106k = c0505f.m2106k();
        try {
            C0910S c0910s = C0910S.f2545c;
            c0910s.getClass();
            InterfaceC0913V interfaceC0913VM1867a = c0910s.m1867a(abstractC0957vM2106k.getClass());
            C0936j c0936j = (C0936j) c0934i.f2143b;
            if (c0936j == null) {
                c0936j = new C0936j(c0934i);
            }
            interfaceC0913VM1867a.mo1849e(abstractC0957vM2106k, c0936j, c0944nM2091a);
            interfaceC0913VM1867a.mo1848d(abstractC0957vM2106k);
            if (AbstractC0957v.m2100h(abstractC0957vM2106k, true)) {
                return (C0505f) abstractC0957vM2106k;
            }
            throw new C0961z(new C0921b0().getMessage());
        } catch (C0921b0 e) {
            throw new C0961z(e.getMessage());
        } catch (C0961z e3) {
            if (e3.f2665f) {
                throw new C0961z(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof C0961z) {
                throw ((C0961z) e4.getCause());
            }
            throw new C0961z(e4.getMessage(), e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof C0961z) {
                throw ((C0961z) e5.getCause());
            }
            throw e5;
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
                return new C0912U(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC0504e.f1187a});
            case 3:
                return new C0505f();
            case 4:
                return new C0503d(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC0909Q c0956u = PARSER;
                if (c0956u == null) {
                    synchronized (C0505f.class) {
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

    /* JADX INFO: renamed from: o */
    public final Map m983o() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
