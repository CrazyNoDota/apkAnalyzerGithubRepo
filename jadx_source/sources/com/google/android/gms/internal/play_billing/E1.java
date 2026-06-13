package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class E1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U0 f2873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f2875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2876d;

    public E1(U0 u02, String str, Object[] objArr) {
        this.f2873a = u02;
        this.f2874b = str;
        this.f2875c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f2876d = cCharAt;
            return;
        }
        int i3 = cCharAt & 8191;
        int i4 = 13;
        int i5 = 1;
        while (true) {
            int i6 = i5 + 1;
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 55296) {
                this.f2876d = i3 | (cCharAt2 << i4);
                return;
            } else {
                i3 |= (cCharAt2 & 8191) << i4;
                i4 += 13;
                i5 = i6;
            }
        }
    }

    public final U0 a() {
        return this.f2873a;
    }

    public final int b() {
        int i3 = this.f2876d;
        if ((i3 & 1) != 0) {
            return 1;
        }
        return (i3 & 4) == 4 ? 3 : 2;
    }

    public final String c() {
        return this.f2874b;
    }

    public final Object[] d() {
        return this.f2875c;
    }
}
