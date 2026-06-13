package b0;

import a0.AbstractC0120a;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pattern f2755d;

    public h() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f2755d = Pattern.compile("\\A\\d+");
    }

    @Override // b0.c
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // b0.c
    public final boolean b() {
        int i3;
        PackageInfo packageInfoA;
        boolean zB = super.b();
        if (!zB || (i3 = Build.VERSION.SDK_INT) >= 29) {
            return zB;
        }
        int i4 = AbstractC0120a.f2048a;
        if (i3 >= 26) {
            packageInfoA = WebView.getCurrentWebViewPackage();
        } else {
            try {
                packageInfoA = AbstractC0120a.a();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfoA = null;
            }
        }
        if (packageInfoA == null) {
            return false;
        }
        Matcher matcher = this.f2755d.matcher(packageInfoA.versionName);
        return matcher.find() && Integer.parseInt(packageInfoA.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
