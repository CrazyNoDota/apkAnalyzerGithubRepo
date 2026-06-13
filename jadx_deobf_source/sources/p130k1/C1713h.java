package p130k1;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: k1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1713h implements InterfaceC1714i {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4744f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC1716k f4745g;

    public /* synthetic */ C1713h(InterfaceC1716k interfaceC1716k, int i3) {
        this.f4744f = i3;
        this.f4745g = interfaceC1716k;
    }

    @Override // p130k1.InterfaceC1714i
    /* JADX INFO: renamed from: c */
    public final Object mo2202c(String str) throws GeneralSecurityException {
        switch (this.f4744f) {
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
                    InterfaceC1716k interfaceC1716k = this.f4745g;
                    if (!zHasNext) {
                        return interfaceC1716k.mo491b(str, null);
                    }
                    try {
                        return interfaceC1716k.mo491b(str, (Provider) it.next());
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
                        return this.f4745g.mo491b(str, (Provider) it2.next());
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
