package D1;

import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f214d;
    public Long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f216g;

    public final b a() {
        String strA = this.f212b == 0 ? " registrationStatus" : "";
        if (this.e == null) {
            strA = strA.concat(" expiresInSecs");
        }
        if (this.f215f == null) {
            strA = d0.a(strA, " tokenCreationEpochInSecs");
        }
        if (strA.isEmpty()) {
            return new b(this.f211a, this.f212b, this.f213c, this.f214d, this.e.longValue(), this.f215f.longValue(), this.f216g);
        }
        throw new IllegalStateException("Missing required properties:".concat(strA));
    }
}
