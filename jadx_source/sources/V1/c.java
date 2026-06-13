package V1;

import I1.C0042q;
import I1.D;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Trace;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.C0198b;
import com.google.android.gms.internal.play_billing.InterfaceC0204d;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import m0.C0543d;
import m0.H;
import m0.u;
import n2.AbstractC0605a;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1887c;

    public /* synthetic */ c(C0543d c0543d, Object obj, int i3) {
        this.f1885a = i3;
        this.f1886b = c0543d;
        this.f1887c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        InterfaceC0204d interfaceC0204d;
        InterfaceC0204d interfaceC0204d2;
        InterfaceC0204d interfaceC0204d3;
        int i3 = 0;
        switch (this.f1885a) {
            case 0:
                e eVar = (e) this.f1887c;
                Context context = (Context) this.f1886b;
                AbstractC0605a.b("FlutterLoader initTask");
                try {
                    eVar.getClass();
                    FlutterJNI flutterJNI = eVar.e;
                    try {
                        flutterJNI.loadLibrary(context);
                        flutterJNI.updateRefreshRate();
                        eVar.f1894f.execute(new D(3, this));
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
                        d dVar = new d(path, path2);
                        Trace.endSection();
                        return dVar;
                    } catch (UnsatisfiedLinkError e) {
                        if (!e.toString().contains("couldn't find \"libflutter.so\"") && !e.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                            throw e;
                        }
                        String property = System.getProperty("os.arch");
                        File file = new File((String) eVar.f1893d.e);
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
                C0543d c0543d = (C0543d) this.f1886b;
                C0042q c0042q = (C0042q) this.f1887c;
                c0543d.getClass();
                try {
                    synchronized (c0543d.f4757a) {
                        interfaceC0204d = c0543d.f4763h;
                        break;
                    }
                    if (interfaceC0204d == null) {
                        c0543d.A(c0042q, H.f4723k, 119, null);
                    } else {
                        String packageName = c0543d.f4761f.getPackageName();
                        String str4 = c0543d.f4759c;
                        long jLongValue = c0543d.f4756E.longValue();
                        int i6 = AbstractC0244q0.f3058a;
                        Bundle bundle = new Bundle();
                        AbstractC0244q0.b(bundle, str4, jLongValue);
                        ((C0198b) interfaceC0204d).p(packageName, bundle, new u(c0042q, c0543d.f4762g, c0543d.f4767l, (char) 0));
                    }
                } catch (DeadObjectException e3) {
                    c0543d.A(c0042q, H.f4723k, 69, e3);
                } catch (Exception e4) {
                    c0543d.A(c0042q, H.f4721i, 69, e4);
                }
                return null;
            case 2:
                C0543d c0543d2 = (C0543d) this.f1886b;
                C0042q c0042q2 = (C0042q) this.f1887c;
                c0543d2.getClass();
                try {
                    synchronized (c0543d2.f4757a) {
                        interfaceC0204d2 = c0543d2.f4763h;
                        break;
                    }
                    if (interfaceC0204d2 == null) {
                        c0543d2.F(c0042q2, H.f4723k, 119, null);
                    } else {
                        String packageName2 = c0543d2.f4761f.getPackageName();
                        String str5 = c0543d2.f4759c;
                        long jLongValue2 = c0543d2.f4756E.longValue();
                        Bundle bundle2 = new Bundle();
                        AbstractC0244q0.b(bundle2, str5, jLongValue2);
                        ((C0198b) interfaceC0204d2).o(packageName2, bundle2, new u(c0042q2, c0543d2.f4762g, c0543d2.f4767l, (byte) 0));
                    }
                } catch (DeadObjectException e5) {
                    c0543d2.F(c0042q2, H.f4723k, 62, e5);
                } catch (Exception e6) {
                    c0543d2.F(c0042q2, H.f4721i, 62, e6);
                }
                return null;
            default:
                C0543d c0543d3 = (C0543d) this.f1886b;
                C0042q c0042q3 = (C0042q) this.f1887c;
                c0543d3.getClass();
                try {
                    synchronized (c0543d3.f4757a) {
                        interfaceC0204d3 = c0543d3.f4763h;
                        break;
                    }
                    if (interfaceC0204d3 == null) {
                        c0543d3.C(c0042q3, H.f4723k, 119, null);
                    } else {
                        String packageName3 = c0543d3.f4761f.getPackageName();
                        String str6 = c0543d3.f4759c;
                        long jLongValue3 = c0543d3.f4756E.longValue();
                        int i7 = AbstractC0244q0.f3058a;
                        Bundle bundle3 = new Bundle();
                        AbstractC0244q0.b(bundle3, str6, jLongValue3);
                        ((C0198b) interfaceC0204d3).m(packageName3, bundle3, new u(c0042q3, c0543d3.f4762g, c0543d3.f4767l));
                    }
                } catch (DeadObjectException e7) {
                    c0543d3.C(c0042q3, H.f4723k, 70, e7);
                } catch (Exception e8) {
                    c0543d3.C(c0042q3, H.f4721i, 70, e8);
                }
                return null;
        }
    }

    public c(e eVar, Context context) {
        this.f1885a = 0;
        this.f1887c = eVar;
        this.f1886b = context;
    }
}
