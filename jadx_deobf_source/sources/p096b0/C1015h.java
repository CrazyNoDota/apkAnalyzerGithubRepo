package p096b0;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p092a0.AbstractC0873a;

/* JADX INFO: renamed from: b0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1015h extends AbstractC1010c {

    /* JADX INFO: renamed from: d */
    public final Pattern f2889d;

    public C1015h() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f2889d = Pattern.compile("\\A\\d+");
    }

    @Override // p096b0.AbstractC1010c
    /* JADX INFO: renamed from: a */
    public final boolean mo2197a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // p096b0.AbstractC1010c
    /* JADX INFO: renamed from: b */
    public final boolean mo2198b() {
        int i3;
        PackageInfo packageInfoM1696a;
        boolean zMo2198b = super.mo2198b();
        if (!zMo2198b || (i3 = Build.VERSION.SDK_INT) >= 29) {
            return zMo2198b;
        }
        int i4 = AbstractC0873a.f2147a;
        if (i3 >= 26) {
            packageInfoM1696a = WebView.getCurrentWebViewPackage();
        } else {
            try {
                packageInfoM1696a = AbstractC0873a.m1696a();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfoM1696a = null;
            }
        }
        if (packageInfoM1696a == null) {
            return false;
        }
        Matcher matcher = this.f2889d.matcher(packageInfoM1696a.versionName);
        return matcher.find() && Integer.parseInt(packageInfoM1696a.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
