package p079V1;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.C1523r;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p033I1.C0309v;
import p142n2.AbstractC1888a;
import p180y1.C2169d;

/* JADX INFO: renamed from: V1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0794e {

    /* JADX INFO: renamed from: a */
    public boolean f1978a = false;

    /* JADX INFO: renamed from: b */
    public C2169d f1979b;

    /* JADX INFO: renamed from: c */
    public long f1980c;

    /* JADX INFO: renamed from: d */
    public C0309v f1981d;

    /* JADX INFO: renamed from: e */
    public final FlutterJNI f1982e;

    /* JADX INFO: renamed from: f */
    public final ExecutorService f1983f;

    /* JADX INFO: renamed from: g */
    public Future f1984g;

    public C0794e(FlutterJNI flutterJNI, ExecutorService executorService) {
        this.f1982e = flutterJNI;
        this.f1983f = executorService;
    }

    /* JADX INFO: renamed from: b */
    public static String m1478b(Context context, String str) throws IOException {
        if (!str.startsWith("--aot-shared-library-name=")) {
            throw new IllegalArgumentException("AOT shared library name flag was not specified correctly; please use --aot-shared-library-name=<path>.");
        }
        File file = new File(str.substring(26));
        try {
            String canonicalPath = file.getCanonicalPath();
            boolean zStartsWith = canonicalPath.startsWith(context.getApplicationContext().getFilesDir().getCanonicalPath() + File.separator);
            boolean zEndsWith = canonicalPath.endsWith(".so");
            if (zStartsWith && zEndsWith) {
                return "--aot-shared-library-name=".concat(canonicalPath);
            }
            Log.e("FlutterLoader", "External path " + canonicalPath + " rejected; not overriding aot-shared-library-name.");
            return null;
        } catch (IOException unused) {
            Log.e("FlutterLoader", "External path " + file.getPath() + " is not a valid path. Please ensure this shared AOT library exists.");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1479a(Context context, String[] strArr) {
        if (this.f1978a) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if (this.f1979b == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        try {
            AbstractC1888a.m3764b("FlutterLoader#ensureInitializationComplete");
            try {
                C0793d c0793d = (C0793d) this.f1984g.get();
                ArrayList arrayList = new ArrayList();
                arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                arrayList.add("--icu-native-lib-path=" + ((String) this.f1981d.f680e) + File.separator + "libflutter.so");
                if (strArr != null) {
                    for (String str : strArr) {
                        if (str.startsWith("--aot-shared-library-name=")) {
                            String strM1478b = m1478b(context, str);
                            if (strM1478b != null) {
                                str = strM1478b;
                                arrayList.add(str);
                            } else {
                                Log.w("FlutterLoader", "Skipping unsafe AOT shared library name flag: " + str + ". Please ensure that the library is vetted and placed in your application's internal storage.");
                            }
                        } else {
                            arrayList.add(str);
                        }
                    }
                }
                arrayList.add("--aot-shared-library-name=" + ((String) this.f1981d.f677b));
                arrayList.add("--aot-shared-library-name=" + ((String) this.f1981d.f680e) + File.separator + ((String) this.f1981d.f677b));
                StringBuilder sb = new StringBuilder();
                sb.append("--cache-dir-path=");
                sb.append(c0793d.f1977b);
                arrayList.add(sb.toString());
                Object obj = this.f1981d.f679d;
                arrayList.add("--domain-network-policy=" + ((String) this.f1981d.f679d));
                this.f1979b.getClass();
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                int i3 = bundle != null ? bundle.getInt("io.flutter.embedding.android.OldGenHeapSize") : 0;
                if (i3 == 0) {
                    ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
                    i3 = (int) ((r8.totalMem / 1000000.0d) / 2.0d);
                }
                arrayList.add("--old-gen-heap-size=" + i3);
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 48));
                arrayList.add("--prefetched-default-font-manager");
                if (bundle != null) {
                    if (bundle.containsKey("io.flutter.embedding.android.EnableImpeller")) {
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableImpeller")) {
                            arrayList.add("--enable-impeller=true");
                        } else {
                            arrayList.add("--enable-impeller=false");
                        }
                    }
                    if (bundle.getBoolean("io.flutter.embedding.android.EnableVulkanValidation", false)) {
                        arrayList.add("--enable-vulkan-validation");
                    }
                    if (bundle.getBoolean("io.flutter.embedding.android.EnableOpenGLGPUTracing", false)) {
                        arrayList.add("--enable-opengl-gpu-tracing");
                    }
                    if (bundle.getBoolean("io.flutter.embedding.android.EnableVulkanGPUTracing", false)) {
                        arrayList.add("--enable-vulkan-gpu-tracing");
                    }
                    if (bundle.getBoolean("io.flutter.embedding.android.DisableMergedPlatformUIThread", false)) {
                        throw new IllegalArgumentException("io.flutter.embedding.android.DisableMergedPlatformUIThread is no longer allowed.");
                    }
                    if (bundle.getBoolean("io.flutter.embedding.android.EnableFlutterGPU", false)) {
                        arrayList.add("--enable-flutter-gpu");
                    }
                    if (bundle.getBoolean("io.flutter.embedding.android.EnableSurfaceControl", false)) {
                        arrayList.add("--enable-surface-control");
                    }
                    String string = bundle.getString("io.flutter.embedding.android.ImpellerBackend");
                    if (string != null) {
                        arrayList.add("--impeller-backend=" + string);
                    }
                    if (bundle.getBoolean("io.flutter.embedding.android.ImpellerLazyShaderInitialization")) {
                        arrayList.add("--impeller-lazy-shader-mode");
                    }
                    if (bundle.getBoolean("io.flutter.embedding.android.ImpellerAntialiasLines")) {
                        arrayList.add("--impeller-antialias-lines");
                    }
                }
                arrayList.add("--leak-vm=" + (bundle == null ? true : bundle.getBoolean("io.flutter.embedding.android.LeakVM", true) ? "true" : "false"));
                this.f1982e.init(context, (String[]) arrayList.toArray(new String[0]), null, c0793d.f1976a, c0793d.f1977b, SystemClock.uptimeMillis() - this.f1980c, Build.VERSION.SDK_INT);
                this.f1978a = true;
                Trace.endSection();
            } finally {
            }
        } catch (Exception e) {
            Log.e("FlutterLoader", "Flutter initialization failed.", e);
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1480c(Context context) {
        C2169d c2169d = new C2169d(9);
        if (this.f1979b != null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
        AbstractC1888a.m3764b("FlutterLoader#startInitialization");
        try {
            Context applicationContext = context.getApplicationContext();
            this.f1979b = c2169d;
            this.f1980c = SystemClock.uptimeMillis();
            this.f1981d = AbstractC0790a.m1476a(applicationContext);
            C1523r c1523rM3238a = C1523r.m3238a((DisplayManager) applicationContext.getSystemService("display"), this.f1982e);
            c1523rM3238a.f4263b.setAsyncWaitForVsyncDelegate(c1523rM3238a.f4265d);
            this.f1984g = this.f1983f.submit(new CallableC0792c(this, applicationContext));
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
