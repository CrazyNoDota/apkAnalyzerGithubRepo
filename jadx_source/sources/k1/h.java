package k1;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h implements i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f4531g;

    public /* synthetic */ h(k kVar, int i3) {
        this.f4530f = i3;
        this.f4531g = kVar;
    }

    @Override // k1.i
    public final Object c(String str) throws GeneralSecurityException {
        switch (this.f4530f) {
            case 0:
                String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < 2; i3++) {
                    Provider provider = Security.getProvider(strArr[i3]);
                    if (provider != null) {
                        arrayList.add(provider);
                    }
                }
                Iterator it = arrayList.iterator();
                Exception exc = null;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    k kVar = this.f4531g;
                    if (!zHasNext) {
                        return kVar.b(str, null);
                    }
                    try {
                        return kVar.b(str, (Provider) it.next());
                    } catch (Exception e) {
                        if (exc == null) {
                            exc = e;
                        }
                    }
                }
                break;
            default:
                String[] strArr2 = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
                ArrayList arrayList2 = new ArrayList();
                for (int i4 = 0; i4 < 3; i4++) {
                    Provider provider2 = Security.getProvider(strArr2[i4]);
                    if (provider2 != null) {
                        arrayList2.add(provider2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                Exception exc2 = null;
                while (it2.hasNext()) {
                    try {
                        return this.f4531g.b(str, (Provider) it2.next());
                    } catch (Exception e3) {
                        if (exc2 == null) {
                            exc2 = e3;
                        }
                    }
                }
                throw new GeneralSecurityException("No good Provider found.", exc2);
        }
    }
}
