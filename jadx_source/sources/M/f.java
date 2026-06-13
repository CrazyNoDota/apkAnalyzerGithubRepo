package M;

import androidx.datastore.preferences.protobuf.AbstractC0155t;
import androidx.datastore.preferences.protobuf.AbstractC0157v;
import androidx.datastore.preferences.protobuf.C0145i;
import androidx.datastore.preferences.protobuf.C0146j;
import androidx.datastore.preferences.protobuf.C0150n;
import androidx.datastore.preferences.protobuf.C0156u;
import androidx.datastore.preferences.protobuf.C0161z;
import androidx.datastore.preferences.protobuf.H;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.b0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC0157v {
    private static final f DEFAULT_INSTANCE;
    private static volatile Q PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private H preferences_ = H.f2402g;

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        AbstractC0157v.l(f.class, fVar);
    }

    public static H n(f fVar) {
        H h3 = fVar.preferences_;
        if (!h3.f2403f) {
            fVar.preferences_ = h3.b();
        }
        return fVar.preferences_;
    }

    public static d p() {
        return (d) ((AbstractC0155t) DEFAULT_INSTANCE.e(5));
    }

    public static f q(InputStream inputStream) {
        f fVar = DEFAULT_INSTANCE;
        C0145i c0145i = new C0145i(inputStream);
        C0150n c0150nA = C0150n.a();
        AbstractC0157v abstractC0157vK = fVar.k();
        try {
            S s3 = S.f2426c;
            s3.getClass();
            V vA = s3.a(abstractC0157vK.getClass());
            C0146j c0146j = (C0146j) c0145i.f2044b;
            if (c0146j == null) {
                c0146j = new C0146j(c0145i);
            }
            vA.e(abstractC0157vK, c0146j, c0150nA);
            vA.d(abstractC0157vK);
            if (AbstractC0157v.h(abstractC0157vK, true)) {
                return (f) abstractC0157vK;
            }
            throw new C0161z(new b0().getMessage());
        } catch (b0 e) {
            throw new C0161z(e.getMessage());
        } catch (C0161z e3) {
            if (e3.f2540f) {
                throw new C0161z(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof C0161z) {
                throw ((C0161z) e4.getCause());
            }
            throw new C0161z(e4.getMessage(), e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof C0161z) {
                throw ((C0161z) e5.getCause());
            }
            throw e5;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0157v
    public final Object e(int i3) {
        switch (j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new U(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", e.f1139a});
            case 3:
                return new f();
            case 4:
                return new d(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case k.STRING_SET_FIELD_NUMBER /* 6 */:
                Q c0156u = PARSER;
                if (c0156u == null) {
                    synchronized (f.class) {
                        try {
                            c0156u = PARSER;
                            if (c0156u == null) {
                                c0156u = new C0156u();
                                PARSER = c0156u;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return c0156u;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map o() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
