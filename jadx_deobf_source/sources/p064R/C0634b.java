package p064R;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: R.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0634b {

    /* JADX INFO: renamed from: a */
    public final Executor f1482a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0637e f1483b;

    /* JADX INFO: renamed from: c */
    public final byte[] f1484c;

    /* JADX INFO: renamed from: d */
    public final File f1485d;

    /* JADX INFO: renamed from: e */
    public final String f1486e;

    /* JADX INFO: renamed from: f */
    public boolean f1487f = false;

    /* JADX INFO: renamed from: g */
    public C0635c[] f1488g;

    /* JADX INFO: renamed from: h */
    public byte[] f1489h;

    public C0634b(AssetManager assetManager, Executor executor, InterfaceC0637e interfaceC0637e, String str, File file) {
        this.f1482a = executor;
        this.f1483b = interfaceC0637e;
        this.f1486e = str;
        this.f1485d = file;
        int i3 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i3 <= 34) {
            switch (i3) {
                case 24:
                case 25:
                    bArr = AbstractC0638f.f1506h;
                    break;
                case 26:
                    bArr = AbstractC0638f.f1505g;
                    break;
                case 27:
                    bArr = AbstractC0638f.f1504f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = AbstractC0638f.f1503e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = AbstractC0638f.f1502d;
                    break;
            }
        }
        this.f1484c = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final FileInputStream m1183a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f1483b.mo494f();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1184b(final int i3, final Serializable serializable) {
        this.f1482a.execute(new Runnable() { // from class: R.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f1479f.f1483b.mo492c(i3, serializable);
            }
        });
    }
}
