package com.google.android.gms.internal.play_billing;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0243q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collector f3057a;

    static {
        final int i3 = 0;
        final int i4 = 0;
        final int i5 = 1;
        final int i6 = 1;
        f3057a = Collector.of(new Supplier() { // from class: com.google.android.gms.internal.play_billing.m
            @Override // java.util.function.Supplier
            public final Object get() {
                switch (i3) {
                    case 0:
                        return new C0269z();
                    case 1:
                        return new H();
                    default:
                        return new F();
                }
            }
        }, new BiConsumer() { // from class: com.google.android.gms.internal.play_billing.p
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        ((C0269z) obj).a(obj2);
                        return;
                    case 1:
                        H h3 = (H) obj;
                        h3.getClass();
                        obj2.getClass();
                        h3.a(obj2);
                        return;
                    default:
                        F f2 = (F) obj;
                        Q q3 = (Q) obj2;
                        f2.getClass();
                        if (q3.f2923f.equals(q3.f2924g)) {
                            throw new IllegalArgumentException(AbstractC0212f1.f("range must not be empty, but was %s", q3));
                        }
                        f2.f2877a.add(q3);
                        return;
                }
            }
        }, new BinaryOperator() { // from class: com.google.android.gms.internal.play_billing.n
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                switch (i5) {
                    case 0:
                        F f2 = (F) obj;
                        f2.getClass();
                        for (Q q3 : ((F) obj2).f2877a) {
                            if (q3.f2923f.equals(q3.f2924g)) {
                                throw new IllegalArgumentException(AbstractC0212f1.f("range must not be empty, but was %s", q3));
                            }
                            f2.f2877a.add(q3);
                        }
                        return f2;
                    case 1:
                        C0269z c0269z = (C0269z) obj;
                        C0269z c0269z2 = (C0269z) obj2;
                        Object[] objArr = c0269z2.f3107a;
                        int i7 = c0269z2.f3108b;
                        for (int i8 = 0; i8 < i7; i8++) {
                            c0269z.getClass();
                            if (objArr[i8] == null) {
                                throw new NullPointerException(A2.h.j("at index ", i8));
                            }
                        }
                        c0269z.c(i7);
                        System.arraycopy(objArr, 0, c0269z.f3107a, c0269z.f3108b, i7);
                        c0269z.f3108b += i7;
                        return c0269z;
                    default:
                        H h3 = (H) obj;
                        H h4 = (H) obj2;
                        Object[] objArr2 = h4.f3107a;
                        int i9 = h4.f3108b;
                        for (int i10 = 0; i10 < i9; i10++) {
                            h3.getClass();
                            if (objArr2[i10] == null) {
                                throw new NullPointerException(A2.h.j("at index ", i10));
                            }
                        }
                        h3.c(i9);
                        System.arraycopy(objArr2, 0, h3.f3107a, h3.f3108b, i9);
                        h3.f3108b += i9;
                        return h3;
                }
            }
        }, new Function() { // from class: com.google.android.gms.internal.play_billing.o
            /* JADX WARN: Removed duplicated region for block: B:102:0x0136 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
            @Override // java.util.function.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 436
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0237o.apply(java.lang.Object):java.lang.Object");
            }
        }, new Collector.Characteristics[0]);
        final int i7 = 1;
        final int i8 = 1;
        final int i9 = 2;
        final int i10 = 2;
        Collector.of(new Supplier() { // from class: com.google.android.gms.internal.play_billing.m
            @Override // java.util.function.Supplier
            public final Object get() {
                switch (i7) {
                    case 0:
                        return new C0269z();
                    case 1:
                        return new H();
                    default:
                        return new F();
                }
            }
        }, new BiConsumer() { // from class: com.google.android.gms.internal.play_billing.p
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                switch (i8) {
                    case 0:
                        ((C0269z) obj).a(obj2);
                        return;
                    case 1:
                        H h3 = (H) obj;
                        h3.getClass();
                        obj2.getClass();
                        h3.a(obj2);
                        return;
                    default:
                        F f2 = (F) obj;
                        Q q3 = (Q) obj2;
                        f2.getClass();
                        if (q3.f2923f.equals(q3.f2924g)) {
                            throw new IllegalArgumentException(AbstractC0212f1.f("range must not be empty, but was %s", q3));
                        }
                        f2.f2877a.add(q3);
                        return;
                }
            }
        }, new BinaryOperator() { // from class: com.google.android.gms.internal.play_billing.n
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                switch (i9) {
                    case 0:
                        F f2 = (F) obj;
                        f2.getClass();
                        for (Q q3 : ((F) obj2).f2877a) {
                            if (q3.f2923f.equals(q3.f2924g)) {
                                throw new IllegalArgumentException(AbstractC0212f1.f("range must not be empty, but was %s", q3));
                            }
                            f2.f2877a.add(q3);
                        }
                        return f2;
                    case 1:
                        C0269z c0269z = (C0269z) obj;
                        C0269z c0269z2 = (C0269z) obj2;
                        Object[] objArr = c0269z2.f3107a;
                        int i72 = c0269z2.f3108b;
                        for (int i82 = 0; i82 < i72; i82++) {
                            c0269z.getClass();
                            if (objArr[i82] == null) {
                                throw new NullPointerException(A2.h.j("at index ", i82));
                            }
                        }
                        c0269z.c(i72);
                        System.arraycopy(objArr, 0, c0269z.f3107a, c0269z.f3108b, i72);
                        c0269z.f3108b += i72;
                        return c0269z;
                    default:
                        H h3 = (H) obj;
                        H h4 = (H) obj2;
                        Object[] objArr2 = h4.f3107a;
                        int i92 = h4.f3108b;
                        for (int i102 = 0; i102 < i92; i102++) {
                            h3.getClass();
                            if (objArr2[i102] == null) {
                                throw new NullPointerException(A2.h.j("at index ", i102));
                            }
                        }
                        h3.c(i92);
                        System.arraycopy(objArr2, 0, h3.f3107a, h3.f3108b, i92);
                        h3.f3108b += i92;
                        return h3;
                }
            }
        }, new Function() { // from class: com.google.android.gms.internal.play_billing.o
            /* JADX WARN: Removed duplicated region for block: B:102:0x0136 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
            @Override // java.util.function.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 436
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0237o.apply(java.lang.Object):java.lang.Object");
            }
        }, new Collector.Characteristics[0]);
        final int i11 = 2;
        final int i12 = 2;
        final int i13 = 0;
        final int i14 = 0;
        Collector.of(new Supplier() { // from class: com.google.android.gms.internal.play_billing.m
            @Override // java.util.function.Supplier
            public final Object get() {
                switch (i11) {
                    case 0:
                        return new C0269z();
                    case 1:
                        return new H();
                    default:
                        return new F();
                }
            }
        }, new BiConsumer() { // from class: com.google.android.gms.internal.play_billing.p
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                switch (i12) {
                    case 0:
                        ((C0269z) obj).a(obj2);
                        return;
                    case 1:
                        H h3 = (H) obj;
                        h3.getClass();
                        obj2.getClass();
                        h3.a(obj2);
                        return;
                    default:
                        F f2 = (F) obj;
                        Q q3 = (Q) obj2;
                        f2.getClass();
                        if (q3.f2923f.equals(q3.f2924g)) {
                            throw new IllegalArgumentException(AbstractC0212f1.f("range must not be empty, but was %s", q3));
                        }
                        f2.f2877a.add(q3);
                        return;
                }
            }
        }, new BinaryOperator() { // from class: com.google.android.gms.internal.play_billing.n
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                switch (i13) {
                    case 0:
                        F f2 = (F) obj;
                        f2.getClass();
                        for (Q q3 : ((F) obj2).f2877a) {
                            if (q3.f2923f.equals(q3.f2924g)) {
                                throw new IllegalArgumentException(AbstractC0212f1.f("range must not be empty, but was %s", q3));
                            }
                            f2.f2877a.add(q3);
                        }
                        return f2;
                    case 1:
                        C0269z c0269z = (C0269z) obj;
                        C0269z c0269z2 = (C0269z) obj2;
                        Object[] objArr = c0269z2.f3107a;
                        int i72 = c0269z2.f3108b;
                        for (int i82 = 0; i82 < i72; i82++) {
                            c0269z.getClass();
                            if (objArr[i82] == null) {
                                throw new NullPointerException(A2.h.j("at index ", i82));
                            }
                        }
                        c0269z.c(i72);
                        System.arraycopy(objArr, 0, c0269z.f3107a, c0269z.f3108b, i72);
                        c0269z.f3108b += i72;
                        return c0269z;
                    default:
                        H h3 = (H) obj;
                        H h4 = (H) obj2;
                        Object[] objArr2 = h4.f3107a;
                        int i92 = h4.f3108b;
                        for (int i102 = 0; i102 < i92; i102++) {
                            h3.getClass();
                            if (objArr2[i102] == null) {
                                throw new NullPointerException(A2.h.j("at index ", i102));
                            }
                        }
                        h3.c(i92);
                        System.arraycopy(objArr2, 0, h3.f3107a, h3.f3108b, i92);
                        h3.f3108b += i92;
                        return h3;
                }
            }
        }, new Function() { // from class: com.google.android.gms.internal.play_billing.o
            /* JADX WARN: Removed duplicated region for block: B:102:0x0136 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
            @Override // java.util.function.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 436
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0237o.apply(java.lang.Object):java.lang.Object");
            }
        }, new Collector.Characteristics[0]);
    }
}
