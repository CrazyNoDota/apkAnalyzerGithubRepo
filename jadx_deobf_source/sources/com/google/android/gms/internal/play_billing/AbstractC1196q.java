package com.google.android.gms.internal.play_billing;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1196q {

    /* JADX INFO: renamed from: a */
    public static final Collector f3198a;

    static {
        final int i3 = 0;
        final int i4 = 0;
        final int i5 = 1;
        final int i6 = 1;
        f3198a = Collector.of(new Supplier() { // from class: com.google.android.gms.internal.play_billing.m
            @Override // java.util.function.Supplier
            public final Object get() {
                switch (i3) {
                    case 0:
                        return new C1231z();
                    case 1:
                        return new C1076H();
                    default:
                        return new C1070F();
                }
            }
        }, new BiConsumer() { // from class: com.google.android.gms.internal.play_billing.p
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        ((C1231z) obj).m2600a(obj2);
                        return;
                    case 1:
                        C1076H c1076h = (C1076H) obj;
                        c1076h.getClass();
                        obj2.getClass();
                        c1076h.m2600a(obj2);
                        return;
                    default:
                        C1070F c1070f = (C1070F) obj;
                        C1103Q c1103q = (C1103Q) obj2;
                        c1070f.getClass();
                        if (c1103q.f3063f.equals(c1103q.f3064g)) {
                            throw new IllegalArgumentException(AbstractC1154f1.m2478f("range must not be empty, but was %s", c1103q));
                        }
                        c1070f.f3015a.add(c1103q);
                        return;
                }
            }
        }, new BinaryOperator() { // from class: com.google.android.gms.internal.play_billing.n
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                switch (i5) {
                    case 0:
                        C1070F c1070f = (C1070F) obj;
                        c1070f.getClass();
                        for (C1103Q c1103q : ((C1070F) obj2).f3015a) {
                            if (c1103q.f3063f.equals(c1103q.f3064g)) {
                                throw new IllegalArgumentException(AbstractC1154f1.m2478f("range must not be empty, but was %s", c1103q));
                            }
                            c1070f.f3015a.add(c1103q);
                        }
                        return c1070f;
                    case 1:
                        C1231z c1231z = (C1231z) obj;
                        C1231z c1231z2 = (C1231z) obj2;
                        Object[] objArr = c1231z2.f3248a;
                        int i7 = c1231z2.f3249b;
                        for (int i8 = 0; i8 < i7; i8++) {
                            c1231z.getClass();
                            if (objArr[i8] == null) {
                                throw new NullPointerException(AbstractC0010h.m15j("at index ", i8));
                            }
                        }
                        c1231z.m2601c(i7);
                        System.arraycopy(objArr, 0, c1231z.f3248a, c1231z.f3249b, i7);
                        c1231z.f3249b += i7;
                        return c1231z;
                    default:
                        C1076H c1076h = (C1076H) obj;
                        C1076H c1076h2 = (C1076H) obj2;
                        Object[] objArr2 = c1076h2.f3248a;
                        int i9 = c1076h2.f3249b;
                        for (int i10 = 0; i10 < i9; i10++) {
                            c1076h.getClass();
                            if (objArr2[i10] == null) {
                                throw new NullPointerException(AbstractC0010h.m15j("at index ", i10));
                            }
                        }
                        c1076h.m2601c(i9);
                        System.arraycopy(objArr2, 0, c1076h.f3248a, c1076h.f3249b, i9);
                        c1076h.f3249b += i9;
                        return c1076h;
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
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1188o.apply(java.lang.Object):java.lang.Object");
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
                        return new C1231z();
                    case 1:
                        return new C1076H();
                    default:
                        return new C1070F();
                }
            }
        }, new BiConsumer() { // from class: com.google.android.gms.internal.play_billing.p
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                switch (i8) {
                    case 0:
                        ((C1231z) obj).m2600a(obj2);
                        return;
                    case 1:
                        C1076H c1076h = (C1076H) obj;
                        c1076h.getClass();
                        obj2.getClass();
                        c1076h.m2600a(obj2);
                        return;
                    default:
                        C1070F c1070f = (C1070F) obj;
                        C1103Q c1103q = (C1103Q) obj2;
                        c1070f.getClass();
                        if (c1103q.f3063f.equals(c1103q.f3064g)) {
                            throw new IllegalArgumentException(AbstractC1154f1.m2478f("range must not be empty, but was %s", c1103q));
                        }
                        c1070f.f3015a.add(c1103q);
                        return;
                }
            }
        }, new BinaryOperator() { // from class: com.google.android.gms.internal.play_billing.n
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                switch (i9) {
                    case 0:
                        C1070F c1070f = (C1070F) obj;
                        c1070f.getClass();
                        for (C1103Q c1103q : ((C1070F) obj2).f3015a) {
                            if (c1103q.f3063f.equals(c1103q.f3064g)) {
                                throw new IllegalArgumentException(AbstractC1154f1.m2478f("range must not be empty, but was %s", c1103q));
                            }
                            c1070f.f3015a.add(c1103q);
                        }
                        return c1070f;
                    case 1:
                        C1231z c1231z = (C1231z) obj;
                        C1231z c1231z2 = (C1231z) obj2;
                        Object[] objArr = c1231z2.f3248a;
                        int i72 = c1231z2.f3249b;
                        for (int i82 = 0; i82 < i72; i82++) {
                            c1231z.getClass();
                            if (objArr[i82] == null) {
                                throw new NullPointerException(AbstractC0010h.m15j("at index ", i82));
                            }
                        }
                        c1231z.m2601c(i72);
                        System.arraycopy(objArr, 0, c1231z.f3248a, c1231z.f3249b, i72);
                        c1231z.f3249b += i72;
                        return c1231z;
                    default:
                        C1076H c1076h = (C1076H) obj;
                        C1076H c1076h2 = (C1076H) obj2;
                        Object[] objArr2 = c1076h2.f3248a;
                        int i92 = c1076h2.f3249b;
                        for (int i102 = 0; i102 < i92; i102++) {
                            c1076h.getClass();
                            if (objArr2[i102] == null) {
                                throw new NullPointerException(AbstractC0010h.m15j("at index ", i102));
                            }
                        }
                        c1076h.m2601c(i92);
                        System.arraycopy(objArr2, 0, c1076h.f3248a, c1076h.f3249b, i92);
                        c1076h.f3249b += i92;
                        return c1076h;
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
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1188o.apply(java.lang.Object):java.lang.Object");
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
                        return new C1231z();
                    case 1:
                        return new C1076H();
                    default:
                        return new C1070F();
                }
            }
        }, new BiConsumer() { // from class: com.google.android.gms.internal.play_billing.p
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                switch (i12) {
                    case 0:
                        ((C1231z) obj).m2600a(obj2);
                        return;
                    case 1:
                        C1076H c1076h = (C1076H) obj;
                        c1076h.getClass();
                        obj2.getClass();
                        c1076h.m2600a(obj2);
                        return;
                    default:
                        C1070F c1070f = (C1070F) obj;
                        C1103Q c1103q = (C1103Q) obj2;
                        c1070f.getClass();
                        if (c1103q.f3063f.equals(c1103q.f3064g)) {
                            throw new IllegalArgumentException(AbstractC1154f1.m2478f("range must not be empty, but was %s", c1103q));
                        }
                        c1070f.f3015a.add(c1103q);
                        return;
                }
            }
        }, new BinaryOperator() { // from class: com.google.android.gms.internal.play_billing.n
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                switch (i13) {
                    case 0:
                        C1070F c1070f = (C1070F) obj;
                        c1070f.getClass();
                        for (C1103Q c1103q : ((C1070F) obj2).f3015a) {
                            if (c1103q.f3063f.equals(c1103q.f3064g)) {
                                throw new IllegalArgumentException(AbstractC1154f1.m2478f("range must not be empty, but was %s", c1103q));
                            }
                            c1070f.f3015a.add(c1103q);
                        }
                        return c1070f;
                    case 1:
                        C1231z c1231z = (C1231z) obj;
                        C1231z c1231z2 = (C1231z) obj2;
                        Object[] objArr = c1231z2.f3248a;
                        int i72 = c1231z2.f3249b;
                        for (int i82 = 0; i82 < i72; i82++) {
                            c1231z.getClass();
                            if (objArr[i82] == null) {
                                throw new NullPointerException(AbstractC0010h.m15j("at index ", i82));
                            }
                        }
                        c1231z.m2601c(i72);
                        System.arraycopy(objArr, 0, c1231z.f3248a, c1231z.f3249b, i72);
                        c1231z.f3249b += i72;
                        return c1231z;
                    default:
                        C1076H c1076h = (C1076H) obj;
                        C1076H c1076h2 = (C1076H) obj2;
                        Object[] objArr2 = c1076h2.f3248a;
                        int i92 = c1076h2.f3249b;
                        for (int i102 = 0; i102 < i92; i102++) {
                            c1076h.getClass();
                            if (objArr2[i102] == null) {
                                throw new NullPointerException(AbstractC0010h.m15j("at index ", i102));
                            }
                        }
                        c1076h.m2601c(i92);
                        System.arraycopy(objArr2, 0, c1076h.f3248a, c1076h.f3249b, i92);
                        c1076h.f3249b += i92;
                        return c1076h;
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
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1188o.apply(java.lang.Object):java.lang.Object");
            }
        }, new Collector.Characteristics[0]);
    }
}
