package p014D1;

import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: D1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0145a {

    /* JADX INFO: renamed from: a */
    public String f225a;

    /* JADX INFO: renamed from: b */
    public int f226b;

    /* JADX INFO: renamed from: c */
    public String f227c;

    /* JADX INFO: renamed from: d */
    public String f228d;

    /* JADX INFO: renamed from: e */
    public Long f229e;

    /* JADX INFO: renamed from: f */
    public Long f230f;

    /* JADX INFO: renamed from: g */
    public String f231g;

    /* JADX INFO: renamed from: a */
    public final C0146b m499a() {
        String strM3551a = this.f226b == 0 ? " registrationStatus" : "";
        if (this.f229e == null) {
            strM3551a = strM3551a.concat(" expiresInSecs");
        }
        if (this.f230f == null) {
            strM3551a = AbstractC1664d0.m3551a(strM3551a, " tokenCreationEpochInSecs");
        }
        if (strM3551a.isEmpty()) {
            return new C0146b(this.f225a, this.f226b, this.f227c, this.f228d, this.f229e.longValue(), this.f230f.longValue(), this.f231g);
        }
        throw new IllegalStateException("Missing required properties:".concat(strM3551a));
    }
}
