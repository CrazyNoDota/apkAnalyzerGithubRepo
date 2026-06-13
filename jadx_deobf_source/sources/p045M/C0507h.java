package p045M;

import androidx.datastore.preferences.protobuf.AbstractC0920b;
import androidx.datastore.preferences.protobuf.AbstractC0955t;
import androidx.datastore.preferences.protobuf.AbstractC0957v;
import androidx.datastore.preferences.protobuf.AbstractC0959x;
import androidx.datastore.preferences.protobuf.C0911T;
import androidx.datastore.preferences.protobuf.C0912U;
import androidx.datastore.preferences.protobuf.C0956u;
import androidx.datastore.preferences.protobuf.InterfaceC0909Q;
import androidx.datastore.preferences.protobuf.InterfaceC0958w;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: M.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0507h extends AbstractC0957v {
    private static final C0507h DEFAULT_INSTANCE;
    private static volatile InterfaceC0909Q PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0958w strings_ = C0911T.f2548i;

    static {
        C0507h c0507h = new C0507h();
        DEFAULT_INSTANCE = c0507h;
        AbstractC0957v.m2101l(C0507h.class, c0507h);
    }

    /* JADX INFO: renamed from: n */
    public static void m984n(C0507h c0507h, Set set) {
        InterfaceC0958w interfaceC0958w = c0507h.strings_;
        if (!((AbstractC0920b) interfaceC0958w).f2572f) {
            C0911T c0911t = (C0911T) interfaceC0958w;
            int i3 = c0911t.f2550h;
            c0507h.strings_ = c0911t.m1869i(i3 == 0 ? 10 : i3 * 2);
        }
        RandomAccess randomAccess = c0507h.strings_;
        Charset charset = AbstractC0959x.f2663a;
        set.getClass();
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((C0911T) randomAccess).f2550h);
        }
        C0911T c0911t2 = (C0911T) randomAccess;
        int i4 = c0911t2.f2550h;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (c0911t2.f2550h - i4) + " is null.";
                for (int i5 = c0911t2.f2550h - 1; i5 >= i4; i5--) {
                    c0911t2.remove(i5);
                }
                throw new NullPointerException(str);
            }
            c0911t2.add(obj);
        }
    }

    /* JADX INFO: renamed from: o */
    public static C0507h m985o() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: q */
    public static C0506g m986q() {
        return (C0506g) ((AbstractC0955t) DEFAULT_INSTANCE.mo982e(5));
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
                return new C0912U(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new C0507h();
            case 4:
                return new C0506g(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC0909Q c0956u = PARSER;
                if (c0956u == null) {
                    synchronized (C0507h.class) {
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

    /* JADX INFO: renamed from: p */
    public final InterfaceC0958w m987p() {
        return this.strings_;
    }
}
