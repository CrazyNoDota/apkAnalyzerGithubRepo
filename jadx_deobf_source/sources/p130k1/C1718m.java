package p130k1;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p009C0.C0110p;

/* JADX INFO: renamed from: k1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1718m extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0110p f4749a;

    public C1718m(C0110p c0110p) {
        this.f4749a = c0110p;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        C0110p c0110p = this.f4749a;
        try {
            C1715j c1715j = C1715j.f4747c;
            Mac mac = (Mac) c1715j.f4748a.mo2202c((String) c0110p.f155h);
            mac.init((SecretKeySpec) c0110p.f156i);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
