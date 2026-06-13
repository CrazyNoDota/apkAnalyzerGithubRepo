package p096b0;

import android.os.Build;

/* JADX INFO: renamed from: b0.b */
/* JADX INFO: loaded from: classes.dex */
public class C1009b extends AbstractC1010c {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f2883d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1009b(int i3, String str, String str2) {
        super(str, str2);
        this.f2883d = i3;
    }

    @Override // p096b0.AbstractC1010c
    /* JADX INFO: renamed from: a */
    public final boolean mo2197a() {
        switch (this.f2883d) {
            case 0:
                return true;
            case 1:
                return true;
            case 2:
                return false;
            case 3:
                return Build.VERSION.SDK_INT >= 26;
            case 4:
                return Build.VERSION.SDK_INT >= 27;
            case 5:
                return Build.VERSION.SDK_INT >= 28;
            default:
                return Build.VERSION.SDK_INT >= 29;
        }
    }
}
