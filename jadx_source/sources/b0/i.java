package b0;

import a0.AbstractC0120a;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i3, String str, String str2) {
        super(2, str, str2);
        this.e = i3;
    }

    @Override // b0.c
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !T2.a.z("MULTI_PROCESS")) {
                    return false;
                }
                int i3 = AbstractC0120a.f2048a;
                if (j.f2756a.b()) {
                    return l.f2759a.getStatics().isMultiProcessEnabled();
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            default:
                if (T2.a.z("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
