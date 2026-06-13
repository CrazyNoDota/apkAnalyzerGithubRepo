package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0263x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f3107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3109c;

    public AbstractC0263x() {
        AbstractC0212f1.j("initialCapacity", 4);
        this.f3107a = new Object[4];
        this.f3108b = 0;
    }

    public static int b(int i3, int i4) {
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

    public final void a(Object obj) {
        obj.getClass();
        c(1);
        Object[] objArr = this.f3107a;
        int i3 = this.f3108b;
        this.f3108b = i3 + 1;
        objArr[i3] = obj;
    }

    public final void c(int i3) {
        int length = this.f3107a.length;
        int iB = b(length, this.f3108b + i3);
        if (iB > length || this.f3109c) {
            this.f3107a = Arrays.copyOf(this.f3107a, iB);
            this.f3109c = false;
        }
    }
}
