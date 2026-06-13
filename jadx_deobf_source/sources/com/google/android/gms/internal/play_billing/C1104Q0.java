package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1104Q0 extends AbstractC1166i1 {
    private static final C1104Q0 zzb;
    private InterfaceC1182m1 zzd = C1066D1.f3003j;

    static {
        C1104Q0 c1104q0 = new C1104Q0();
        zzb = c1104q0;
        AbstractC1166i1.m2518k(C1104Q0.class, c1104q0);
    }

    /* JADX INFO: renamed from: n */
    public static C1101P0 m2376n() {
        return (C1101P0) zzb.m2522f();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: o */
    public static void m2377o(C1104Q0 c1104q0, Iterable iterable) {
        InterfaceC1182m1 interfaceC1182m1 = c1104q0.zzd;
        if (!((AbstractC1118V0) interfaceC1182m1).f3082f) {
            int size = interfaceC1182m1.size();
            c1104q0.zzd = interfaceC1182m1.mo2288b(size + size);
        }
        InterfaceC1182m1 interfaceC1182m12 = c1104q0.zzd;
        Charset charset = AbstractC1186n1.f3184a;
        iterable.getClass();
        if (iterable instanceof InterfaceC1060B1) {
            interfaceC1182m12.addAll((Collection<? extends E>) ((Collection) iterable));
            return;
        }
        if (iterable instanceof Collection) {
            int size2 = ((Collection) iterable).size();
            if (interfaceC1182m12 instanceof ArrayList) {
                ((ArrayList) interfaceC1182m12).ensureCapacity(interfaceC1182m12.size() + size2);
            }
            if (interfaceC1182m12 instanceof C1066D1) {
                C1066D1 c1066d1 = (C1066D1) interfaceC1182m12;
                int i3 = ((C1066D1) interfaceC1182m12).f3005h + size2;
                int length = c1066d1.f3004g.length;
                if (i3 > length) {
                    if (length != 0) {
                        while (length < i3) {
                            length = Math.max(((length * 3) / 2) + 1, 10);
                        }
                        c1066d1.f3004g = Arrays.copyOf(c1066d1.f3004g, length);
                    } else {
                        c1066d1.f3004g = new Object[Math.max(i3, 10)];
                    }
                }
            }
        }
        int size3 = interfaceC1182m12.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    AbstractC1162h1.m2512a(size3, interfaceC1182m12);
                    throw null;
                }
                interfaceC1182m12.add(obj);
            }
            return;
        }
        List list = (List) iterable;
        int size4 = list.size();
        for (int i4 = 0; i4 < size4; i4++) {
            Object obj2 = list.get(i4);
            if (obj2 == null) {
                AbstractC1162h1.m2512a(size3, interfaceC1182m12);
                throw null;
            }
            interfaceC1182m12.add(obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C1098O0.class});
        }
        if (i4 == 3) {
            return new C1104Q0();
        }
        if (i4 == 4) {
            return new C1101P0(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
