package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.E1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1069E1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1115U0 f3011a;

    /* JADX INFO: renamed from: b */
    public final String f3012b;

    /* JADX INFO: renamed from: c */
    public final Object[] f3013c;

    /* JADX INFO: renamed from: d */
    public final int f3014d;

    public C1069E1(AbstractC1115U0 abstractC1115U0, String str, Object[] objArr) {
        this.f3011a = abstractC1115U0;
        this.f3012b = str;
        this.f3013c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f3014d = cCharAt;
            return;
        }
        int i3 = cCharAt & 8191;
        int i4 = 13;
        int i5 = 1;
        while (true) {
            int i6 = i5 + 1;
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 55296) {
                this.f3014d = i3 | (cCharAt2 << i4);
                return;
            } else {
                i3 |= (cCharAt2 & 8191) << i4;
                i4 += 13;
                i5 = i6;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1115U0 m2291a() {
        return this.f3011a;
    }

    /* JADX INFO: renamed from: b */
    public final int m2292b() {
        int i3 = this.f3014d;
        if ((i3 & 1) != 0) {
            return 1;
        }
        return (i3 & 4) == 4 ? 3 : 2;
    }

    /* JADX INFO: renamed from: c */
    public final String m2293c() {
        return this.f3012b;
    }

    /* JADX INFO: renamed from: d */
    public final Object[] m2294d() {
        return this.f3013c;
    }
}
