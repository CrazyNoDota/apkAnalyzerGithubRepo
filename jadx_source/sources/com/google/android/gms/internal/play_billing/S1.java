package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class S1 extends AbstractC0221i1 {
    private static final S1 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private W1 zzh;

    static {
        S1 s1 = new S1();
        zzb = s1;
        AbstractC0221i1.k(S1.class, s1);
    }

    public static S1 n(byte[] bArr, AbstractC0203c1 abstractC0203c1) throws C0242p1 {
        AbstractC0221i1 abstractC0221i1 = zzb;
        int length = bArr.length;
        if (length != 0) {
            abstractC0221i1 = (AbstractC0221i1) abstractC0221i1.d(4);
            try {
                F1 f1A = C1.f2859c.a(abstractC0221i1.getClass());
                X0 x02 = new X0();
                abstractC0203c1.getClass();
                f1A.c(abstractC0221i1, bArr, 0, length, x02);
                f1A.b(abstractC0221i1);
            } catch (I1 e) {
                throw new C0242p1(e.getMessage());
            } catch (C0242p1 e3) {
                throw e3;
            } catch (IOException e4) {
                if (e4.getCause() instanceof C0242p1) {
                    throw ((C0242p1) e4.getCause());
                }
                throw new C0242p1(e4.getMessage(), e4);
            } catch (IndexOutOfBoundsException unused) {
                throw new C0242p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (abstractC0221i1 == null || AbstractC0221i1.m(abstractC0221i1, true)) {
            return (S1) abstractC0221i1;
        }
        throw new C0242p1(new I1().getMessage());
    }

    public static /* synthetic */ void o(S1 s1, W1 w12) {
        s1.zzh = w12;
        s1.zzd |= 2;
    }

    public static /* synthetic */ void p(S1 s1, g2 g2Var) {
        s1.zzf = g2Var;
        s1.zze = 4;
    }

    public static /* synthetic */ void q(S1 s1, int i3) {
        s1.zzg = i3 - 1;
        s1.zzd |= 1;
    }

    public static R1 r() {
        return (R1) zzb.f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0003\u0001\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", T0.f2930c, "zzh", g2.class});
        }
        if (i4 == 3) {
            return new S1();
        }
        if (i4 == 4) {
            return new R1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
