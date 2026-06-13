package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0272a f3181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f3183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3184d;

    public b0(AbstractC0272a abstractC0272a, String str, Object[] objArr) {
        this.f3181a = abstractC0272a;
        this.f3182b = str;
        this.f3183c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f3184d = cCharAt;
            return;
        }
        int i3 = cCharAt & 8191;
        int i4 = 1;
        int i5 = 13;
        while (true) {
            int i6 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.f3184d = i3 | (cCharAt2 << i5);
                return;
            } else {
                i3 |= (cCharAt2 & 8191) << i5;
                i5 += 13;
                i4 = i6;
            }
        }
    }

    public final AbstractC0272a a() {
        return this.f3181a;
    }

    public final Object[] b() {
        return this.f3183c;
    }

    public final String c() {
        return this.f3182b;
    }

    public final int d() {
        return (this.f3184d & 1) == 1 ? 1 : 2;
    }
}
