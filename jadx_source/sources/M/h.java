package M;

import androidx.datastore.preferences.protobuf.AbstractC0138b;
import androidx.datastore.preferences.protobuf.AbstractC0155t;
import androidx.datastore.preferences.protobuf.AbstractC0157v;
import androidx.datastore.preferences.protobuf.AbstractC0159x;
import androidx.datastore.preferences.protobuf.C0156u;
import androidx.datastore.preferences.protobuf.InterfaceC0158w;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.U;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0157v {
    private static final h DEFAULT_INSTANCE;
    private static volatile Q PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0158w strings_ = T.f2429i;

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        AbstractC0157v.l(h.class, hVar);
    }

    public static void n(h hVar, Set set) {
        InterfaceC0158w interfaceC0158w = hVar.strings_;
        if (!((AbstractC0138b) interfaceC0158w).f2453f) {
            T t3 = (T) interfaceC0158w;
            int i3 = t3.f2431h;
            hVar.strings_ = t3.i(i3 == 0 ? 10 : i3 * 2);
        }
        RandomAccess randomAccess = hVar.strings_;
        Charset charset = AbstractC0159x.f2538a;
        set.getClass();
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((T) randomAccess).f2431h);
        }
        T t4 = (T) randomAccess;
        int i4 = t4.f2431h;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (t4.f2431h - i4) + " is null.";
                for (int i5 = t4.f2431h - 1; i5 >= i4; i5--) {
                    t4.remove(i5);
                }
                throw new NullPointerException(str);
            }
            t4.add(obj);
        }
    }

    public static h o() {
        return DEFAULT_INSTANCE;
    }

    public static g q() {
        return (g) ((AbstractC0155t) DEFAULT_INSTANCE.e(5));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0157v
    public final Object e(int i3) {
        switch (j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new U(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new h();
            case 4:
                return new g(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case k.STRING_SET_FIELD_NUMBER /* 6 */:
                Q c0156u = PARSER;
                if (c0156u == null) {
                    synchronized (h.class) {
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

    public final InterfaceC0158w p() {
        return this.strings_;
    }
}
