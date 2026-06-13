package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends AbstractC0221i1 {
    private static final Q0 zzb;
    private InterfaceC0233m1 zzd = D1.f2865j;

    static {
        Q0 q02 = new Q0();
        zzb = q02;
        AbstractC0221i1.k(Q0.class, q02);
    }

    public static P0 n() {
        return (P0) zzb.f();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static void o(Q0 q02, Iterable iterable) {
        InterfaceC0233m1 interfaceC0233m1 = q02.zzd;
        if (!((V0) interfaceC0233m1).f2941f) {
            int size = interfaceC0233m1.size();
            q02.zzd = interfaceC0233m1.b(size + size);
        }
        InterfaceC0233m1 interfaceC0233m12 = q02.zzd;
        Charset charset = AbstractC0236n1.f3043a;
        iterable.getClass();
        if (iterable instanceof B1) {
            interfaceC0233m12.addAll((Collection<? extends E>) ((Collection) iterable));
            return;
        }
        if (iterable instanceof Collection) {
            int size2 = ((Collection) iterable).size();
            if (interfaceC0233m12 instanceof ArrayList) {
                ((ArrayList) interfaceC0233m12).ensureCapacity(interfaceC0233m12.size() + size2);
            }
            if (interfaceC0233m12 instanceof D1) {
                D1 d12 = (D1) interfaceC0233m12;
                int i3 = ((D1) interfaceC0233m12).f2867h + size2;
                int length = d12.f2866g.length;
                if (i3 > length) {
                    if (length != 0) {
                        while (length < i3) {
                            length = Math.max(((length * 3) / 2) + 1, 10);
                        }
                        d12.f2866g = Arrays.copyOf(d12.f2866g, length);
                    } else {
                        d12.f2866g = new Object[Math.max(i3, 10)];
                    }
                }
            }
        }
        int size3 = interfaceC0233m12.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    AbstractC0218h1.a(size3, interfaceC0233m12);
                    throw null;
                }
                interfaceC0233m12.add(obj);
            }
            return;
        }
        List list = (List) iterable;
        int size4 = list.size();
        for (int i4 = 0; i4 < size4; i4++) {
            Object obj2 = list.get(i4);
            if (obj2 == null) {
                AbstractC0218h1.a(size3, interfaceC0233m12);
                throw null;
            }
            interfaceC0233m12.add(obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", O0.class});
        }
        if (i4 == 3) {
            return new Q0();
        }
        if (i4 == 4) {
            return new P0(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
