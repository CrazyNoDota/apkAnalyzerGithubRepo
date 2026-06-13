package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.S1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1110S1 extends AbstractC1166i1 {
    private static final C1110S1 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private C1122W1 zzh;

    static {
        C1110S1 c1110s1 = new C1110S1();
        zzb = c1110s1;
        AbstractC1166i1.m2518k(C1110S1.class, c1110s1);
    }

    /* JADX INFO: renamed from: n */
    public static C1110S1 m2386n(byte[] bArr, AbstractC1142c1 abstractC1142c1) throws C1194p1 {
        AbstractC1166i1 abstractC1166i1 = zzb;
        int length = bArr.length;
        if (length != 0) {
            abstractC1166i1 = (AbstractC1166i1) abstractC1166i1.mo2354d(4);
            try {
                InterfaceC1072F1 interfaceC1072F1M2282a = C1063C1.f2997c.m2282a(abstractC1166i1.getClass());
                C1124X0 c1124x0 = new C1124X0();
                abstractC1142c1.getClass();
                interfaceC1072F1M2282a.mo2298c(abstractC1166i1, bArr, 0, length, c1124x0);
                interfaceC1072F1M2282a.mo2297b(abstractC1166i1);
            } catch (C1081I1 e) {
                throw new C1194p1(e.getMessage());
            } catch (C1194p1 e3) {
                throw e3;
            } catch (IOException e4) {
                if (e4.getCause() instanceof C1194p1) {
                    throw ((C1194p1) e4.getCause());
                }
                throw new C1194p1(e4.getMessage(), e4);
            } catch (IndexOutOfBoundsException unused) {
                throw new C1194p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (abstractC1166i1 == null || AbstractC1166i1.m2519m(abstractC1166i1, true)) {
            return (C1110S1) abstractC1166i1;
        }
        throw new C1194p1(new C1081I1().getMessage());
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m2387o(C1110S1 c1110s1, C1122W1 c1122w1) {
        c1110s1.zzh = c1122w1;
        c1110s1.zzd |= 2;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m2388p(C1110S1 c1110s1, C1159g2 c1159g2) {
        c1110s1.zzf = c1159g2;
        c1110s1.zze = 4;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m2389q(C1110S1 c1110s1, int i3) {
        c1110s1.zzg = i3 - 1;
        c1110s1.zzd |= 1;
    }

    /* JADX INFO: renamed from: r */
    public static C1107R1 m2390r() {
        return (C1107R1) zzb.m2522f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0003\u0001\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C1112T0.f3070c, "zzh", C1159g2.class});
        }
        if (i4 == 3) {
            return new C1110S1();
        }
        if (i4 == 4) {
            return new C1107R1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
