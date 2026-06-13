package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public enum M {
    f2909g(-999),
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


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Y f2910h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2912f;

    static {
        E1.b bVar = new E1.b();
        bVar.f234b = new Object[8];
        bVar.f233a = 0;
        for (M m3 : values()) {
            Integer numValueOf = Integer.valueOf(m3.f2912f);
            int i3 = bVar.f233a + 1;
            Object[] objArr = (Object[]) bVar.f234b;
            int length = objArr.length;
            int i4 = i3 + i3;
            if (i4 > length) {
                bVar.f234b = Arrays.copyOf(objArr, AbstractC0263x.b(length, i4));
            }
            Object[] objArr2 = (Object[]) bVar.f234b;
            int i5 = bVar.f233a;
            int i6 = i5 + i5;
            objArr2[i6] = numValueOf;
            objArr2[i6 + 1] = m3;
            bVar.f233a = i5 + 1;
        }
        E e = (E) bVar.f235c;
        if (e != null) {
            throw e.a();
        }
        Y yA = Y.a(bVar.f233a, (Object[]) bVar.f234b, bVar);
        E e3 = (E) bVar.f235c;
        if (e3 != null) {
            throw e3.a();
        }
        f2910h = yA;
    }

    M(int i3) {
        this.f2912f = i3;
    }
}
