package p096b0;

import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: renamed from: b0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1012e implements InterfaceC1020m {

    /* JADX INFO: renamed from: f */
    public static final String[] f2887f = new String[0];

    @Override // p096b0.InterfaceC1020m
    /* JADX INFO: renamed from: f */
    public final String[] mo2199f() {
        return f2887f;
    }

    @Override // p096b0.InterfaceC1020m
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p096b0.InterfaceC1020m
    public final WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
