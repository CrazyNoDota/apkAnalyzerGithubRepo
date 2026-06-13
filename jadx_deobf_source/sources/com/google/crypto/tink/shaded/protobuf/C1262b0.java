package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1262b0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1259a f3324a;

    /* JADX INFO: renamed from: b */
    public final String f3325b;

    /* JADX INFO: renamed from: c */
    public final Object[] f3326c;

    /* JADX INFO: renamed from: d */
    public final int f3327d;

    public C1262b0(AbstractC1259a abstractC1259a, String str, Object[] objArr) {
        this.f3324a = abstractC1259a;
        this.f3325b = str;
        this.f3326c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f3327d = cCharAt;
            return;
        }
        int i3 = cCharAt & 8191;
        int i4 = 1;
        int i5 = 13;
        while (true) {
            int i6 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.f3327d = i3 | (cCharAt2 << i5);
                return;
            } else {
                i3 |= (cCharAt2 & 8191) << i5;
                i5 += 13;
                i4 = i6;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1259a m2743a() {
        return this.f3324a;
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m2744b() {
        return this.f3326c;
    }

    /* JADX INFO: renamed from: c */
    public final String m2745c() {
        return this.f3325b;
    }

    /* JADX INFO: renamed from: d */
    public final int m2746d() {
        return (this.f3327d & 1) == 1 ? 1 : 2;
    }
}
