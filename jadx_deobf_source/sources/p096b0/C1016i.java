package p096b0;

import p074T2.AbstractC0776a;
import p092a0.AbstractC0873a;

/* JADX INFO: renamed from: b0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1016i extends C1009b {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f2890e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1016i(int i3, String str, String str2) {
        super(2, str, str2);
        this.f2890e = i3;
    }

    @Override // p096b0.AbstractC1010c
    /* JADX INFO: renamed from: b */
    public final boolean mo2198b() {
        switch (this.f2890e) {
            case 0:
                if (!super.mo2198b() || !AbstractC0776a.m1459z("MULTI_PROCESS")) {
                    return false;
                }
                int i3 = AbstractC0873a.f2147a;
                if (AbstractC1017j.f2891a.mo2198b()) {
                    return AbstractC1019l.f2894a.getStatics().isMultiProcessEnabled();
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            default:
                if (AbstractC0776a.m1459z("MULTI_PROFILE")) {
                    return super.mo2198b();
                }
                return false;
        }
    }
}
