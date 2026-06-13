package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1224x {

    /* JADX INFO: renamed from: a */
    public Object[] f3248a;

    /* JADX INFO: renamed from: b */
    public int f3249b;

    /* JADX INFO: renamed from: c */
    public boolean f3250c;

    public AbstractC1224x() {
        AbstractC1154f1.m2481j("initialCapacity", 4);
        this.f3248a = new Object[4];
        this.f3249b = 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m2599b(int i3, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i4 <= i3) {
            return i3;
        }
        int i5 = i3 + (i3 >> 1) + 1;
        if (i5 < i4) {
            int iHighestOneBit = Integer.highestOneBit(i4 - 1);
            i5 = iHighestOneBit + iHighestOneBit;
        }
        if (i5 < 0) {
            return Integer.MAX_VALUE;
        }
        return i5;
    }

    /* JADX INFO: renamed from: a */
    public final void m2600a(Object obj) {
        obj.getClass();
        m2601c(1);
        Object[] objArr = this.f3248a;
        int i3 = this.f3249b;
        this.f3249b = i3 + 1;
        objArr[i3] = obj;
    }

    /* JADX INFO: renamed from: c */
    public final void m2601c(int i3) {
        int length = this.f3248a.length;
        int iM2599b = m2599b(length, this.f3249b + i3);
        if (iM2599b > length || this.f3250c) {
            this.f3248a = Arrays.copyOf(this.f3248a, iM2599b);
            this.f3250c = false;
        }
    }
}
