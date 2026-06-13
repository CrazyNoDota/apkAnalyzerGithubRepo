package k1;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class m extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0.p f4535a;

    public m(C0.p pVar) {
        this.f4535a = pVar;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        C0.p pVar = this.f4535a;
        try {
            j jVar = j.f4533c;
            Mac mac = (Mac) jVar.f4534a.c((String) pVar.f144h);
            mac.init((SecretKeySpec) pVar.f145i);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
