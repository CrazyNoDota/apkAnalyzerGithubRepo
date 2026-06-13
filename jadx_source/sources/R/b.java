package R;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f1423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f1424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f1425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f1426d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1427f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f1428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f1429h;

    public b(AssetManager assetManager, Executor executor, e eVar, String str, File file) {
        this.f1423a = executor;
        this.f1424b = eVar;
        this.e = str;
        this.f1426d = file;
        int i3 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i3 <= 34) {
            switch (i3) {
                case 24:
                case 25:
                    bArr = f.f1444h;
                    break;
                case 26:
                    bArr = f.f1443g;
                    break;
                case 27:
                    bArr = f.f1442f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = f.e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = f.f1441d;
                    break;
            }
        }
        this.f1425c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f1424b.f();
            }
            return null;
        }
    }

    public final void b(final int i3, final Serializable serializable) {
        this.f1423a.execute(new Runnable() { // from class: R.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f1420f.f1424b.c(i3, serializable);
            }
        });
    }
}
