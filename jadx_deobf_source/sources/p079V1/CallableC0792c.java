package p079V1;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Trace;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1136b;
import com.google.android.gms.internal.play_billing.InterfaceC1144d;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import p033I1.C0304q;
import p033I1.RunnableC0272D;
import p136m0.AbstractC1790H;
import p136m0.BinderC1813u;
import p136m0.C1796d;
import p142n2.AbstractC1888a;

/* JADX INFO: renamed from: V1.c */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC0792c implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1973a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1974b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1975c;

    public /* synthetic */ CallableC0792c(C1796d c1796d, Object obj, int i3) {
        this.f1973a = i3;
        this.f1974b = c1796d;
        this.f1975c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        InterfaceC1144d interfaceC1144d;
        InterfaceC1144d interfaceC1144d2;
        InterfaceC1144d interfaceC1144d3;
        int i3 = 0;
        switch (this.f1973a) {
            case 0:
                C0794e c0794e = (C0794e) this.f1975c;
                Context context = (Context) this.f1974b;
                AbstractC1888a.m3764b("FlutterLoader initTask");
                try {
                    c0794e.getClass();
                    FlutterJNI flutterJNI = c0794e.f1982e;
                    try {
                        flutterJNI.loadLibrary(context);
                        flutterJNI.updateRefreshRate();
                        c0794e.f1983f.execute(new RunnableC0272D(3, this));
                        File filesDir = context.getFilesDir();
                        if (filesDir == null) {
                            filesDir = new File(context.getDataDir().getPath(), "files");
                        }
                        String path = filesDir.getPath();
                        File codeCacheDir = context.getCodeCacheDir();
                        if (codeCacheDir == null) {
                            codeCacheDir = context.getCacheDir();
                        }
                        if (codeCacheDir == null) {
                            codeCacheDir = new File(context.getDataDir().getPath(), "cache");
                        }
                        String path2 = codeCacheDir.getPath();
                        File dir = context.getDir("flutter", 0);
                        if (dir == null) {
                            dir = new File(context.getDataDir().getPath(), "app_flutter");
                        }
                        dir.getPath();
                        C0793d c0793d = new C0793d(path, path2);
                        Trace.endSection();
                        return c0793d;
                    } catch (UnsatisfiedLinkError e) {
                        if (!e.toString().contains("couldn't find \"libflutter.so\"") && !e.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                            throw e;
                        }
                        String property = System.getProperty("os.arch");
                        File file = new File((String) c0794e.f1981d.f680e);
                        String[] list = file.list();
                        ArrayList arrayList = new ArrayList();
                        String[] strArr = Build.SUPPORTED_ABIS;
                        int length = strArr.length;
                        int i4 = 0;
                        while (i4 < length) {
                            String str = strArr[i4];
                            StringBuilder sb = new StringBuilder();
                            sb.append("!");
                            String str2 = File.separator;
                            sb.append(str2);
                            sb.append("lib");
                            sb.append(str2);
                            sb.append(str);
                            String string = sb.toString();
                            String[] strArr2 = context.getApplicationInfo().splitSourceDirs;
                            ArrayList arrayList2 = new ArrayList();
                            if (strArr2 != null) {
                                int length2 = strArr2.length;
                                for (int i5 = i3; i5 < length2; i5++) {
                                    arrayList2.add(strArr2[i5] + string);
                                }
                                arrayList.addAll(arrayList2);
                            }
                            String str3 = context.getApplicationInfo().sourceDir;
                            if (str3 != null && !str3.isEmpty()) {
                                arrayList.add(str3 + string);
                            }
                            i4++;
                            i3 = 0;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: ");
                        sb2.append(property);
                        sb2.append(", and the native libraries directory (with path ");
                        sb2.append(file.getAbsolutePath());
                        sb2.append(") ");
                        sb2.append(file.exists() ? "contains the following files: " + Arrays.toString(list) : "does not exist");
                        sb2.append(arrayList.isEmpty() ? "" : ", and the split and source libraries directory (with path(s) " + arrayList + ")");
                        sb2.append(".");
                        throw new UnsupportedOperationException(sb2.toString(), e);
                    }
                } finally {
                }
            case 1:
                C1796d c1796d = (C1796d) this.f1974b;
                C0304q c0304q = (C0304q) this.f1975c;
                c1796d.getClass();
                try {
                    synchronized (c1796d.f4978a) {
                        interfaceC1144d = c1796d.f4985h;
                        break;
                    }
                    if (interfaceC1144d == null) {
                        c1796d.m3697A(c0304q, AbstractC1790H.f4942k, 119, null);
                    } else {
                        String packageName = c1796d.f4983f.getPackageName();
                        String str4 = c1796d.f4980c;
                        long jLongValue = c1796d.f4977E.longValue();
                        int i6 = AbstractC1197q0.f3199a;
                        Bundle bundle = new Bundle();
                        AbstractC1197q0.m2550b(bundle, str4, jLongValue);
                        ((C1136b) interfaceC1144d).m2430p(packageName, bundle, new BinderC1813u(c0304q, c1796d.f4984g, c1796d.f4989l, (char) 0));
                    }
                } catch (DeadObjectException e3) {
                    c1796d.m3697A(c0304q, AbstractC1790H.f4942k, 69, e3);
                } catch (Exception e4) {
                    c1796d.m3697A(c0304q, AbstractC1790H.f4940i, 69, e4);
                }
                return null;
            case 2:
                C1796d c1796d2 = (C1796d) this.f1974b;
                C0304q c0304q2 = (C0304q) this.f1975c;
                c1796d2.getClass();
                try {
                    synchronized (c1796d2.f4978a) {
                        interfaceC1144d2 = c1796d2.f4985h;
                        break;
                    }
                    if (interfaceC1144d2 == null) {
                        c1796d2.m3702F(c0304q2, AbstractC1790H.f4942k, 119, null);
                    } else {
                        String packageName2 = c1796d2.f4983f.getPackageName();
                        String str5 = c1796d2.f4980c;
                        long jLongValue2 = c1796d2.f4977E.longValue();
                        Bundle bundle2 = new Bundle();
                        AbstractC1197q0.m2550b(bundle2, str5, jLongValue2);
                        ((C1136b) interfaceC1144d2).m2429o(packageName2, bundle2, new BinderC1813u(c0304q2, c1796d2.f4984g, c1796d2.f4989l, (byte) 0));
                    }
                } catch (DeadObjectException e5) {
                    c1796d2.m3702F(c0304q2, AbstractC1790H.f4942k, 62, e5);
                } catch (Exception e6) {
                    c1796d2.m3702F(c0304q2, AbstractC1790H.f4940i, 62, e6);
                }
                return null;
            default:
                C1796d c1796d3 = (C1796d) this.f1974b;
                C0304q c0304q3 = (C0304q) this.f1975c;
                c1796d3.getClass();
                try {
                    synchronized (c1796d3.f4978a) {
                        interfaceC1144d3 = c1796d3.f4985h;
                        break;
                    }
                    if (interfaceC1144d3 == null) {
                        c1796d3.m3699C(c0304q3, AbstractC1790H.f4942k, 119, null);
                    } else {
                        String packageName3 = c1796d3.f4983f.getPackageName();
                        String str6 = c1796d3.f4980c;
                        long jLongValue3 = c1796d3.f4977E.longValue();
                        int i7 = AbstractC1197q0.f3199a;
                        Bundle bundle3 = new Bundle();
                        AbstractC1197q0.m2550b(bundle3, str6, jLongValue3);
                        ((C1136b) interfaceC1144d3).m2427m(packageName3, bundle3, new BinderC1813u(c0304q3, c1796d3.f4984g, c1796d3.f4989l));
                    }
                } catch (DeadObjectException e7) {
                    c1796d3.m3699C(c0304q3, AbstractC1790H.f4942k, 70, e7);
                } catch (Exception e8) {
                    c1796d3.m3699C(c0304q3, AbstractC1790H.f4940i, 70, e8);
                }
                return null;
        }
    }

    public CallableC0792c(C0794e c0794e, Context context) {
        this.f1973a = 0;
        this.f1975c = c0794e;
        this.f1974b = context;
    }
}
