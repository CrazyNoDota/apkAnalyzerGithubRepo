package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import p018E1.C0158b;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.M */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1091M {
    f3048g(-999),
    /* JADX INFO: Fake field, exist only in values array */
    EF18(-3),
    /* JADX INFO: Fake field, exist only in values array */
    EF27(-2),
    /* JADX INFO: Fake field, exist only in values array */
    EF36(-1),
    /* JADX INFO: Fake field, exist only in values array */
    EF44(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF52(1),
    /* JADX INFO: Fake field, exist only in values array */
    EF60(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF68(3),
    /* JADX INFO: Fake field, exist only in values array */
    EF77(4),
    /* JADX INFO: Fake field, exist only in values array */
    EF86(5),
    /* JADX INFO: Fake field, exist only in values array */
    EF95(6),
    /* JADX INFO: Fake field, exist only in values array */
    EF104(7),
    /* JADX INFO: Fake field, exist only in values array */
    EF113(8),
    /* JADX INFO: Fake field, exist only in values array */
    EF126(11),
    /* JADX INFO: Fake field, exist only in values array */
    EF139(12);


    /* JADX INFO: renamed from: h */
    public static final C1126Y f3049h;

    /* JADX INFO: renamed from: f */
    public final int f3051f;

    static {
        C0158b c0158b = new C0158b();
        c0158b.f251b = new Object[8];
        c0158b.f250a = 0;
        for (EnumC1091M enumC1091M : values()) {
            Integer numValueOf = Integer.valueOf(enumC1091M.f3051f);
            int i3 = c0158b.f250a + 1;
            Object[] objArr = (Object[]) c0158b.f251b;
            int length = objArr.length;
            int i4 = i3 + i3;
            if (i4 > length) {
                c0158b.f251b = Arrays.copyOf(objArr, AbstractC1224x.m2599b(length, i4));
            }
            Object[] objArr2 = (Object[]) c0158b.f251b;
            int i5 = c0158b.f250a;
            int i6 = i5 + i5;
            objArr2[i6] = numValueOf;
            objArr2[i6 + 1] = enumC1091M;
            c0158b.f250a = i5 + 1;
        }
        C1067E c1067e = (C1067E) c0158b.f252c;
        if (c1067e != null) {
            throw c1067e.m2290a();
        }
        C1126Y c1126yM2408a = C1126Y.m2408a(c0158b.f250a, (Object[]) c0158b.f251b, c0158b);
        C1067E c1067e2 = (C1067E) c0158b.f252c;
        if (c1067e2 != null) {
            throw c1067e2.m2290a();
        }
        f3049h = c1126yM2408a;
    }

    EnumC1091M(int i3) {
        this.f3051f = i3;
    }
}
