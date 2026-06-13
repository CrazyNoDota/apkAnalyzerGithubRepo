package p053O;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: renamed from: O.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0592n extends Writer {

    /* JADX INFO: renamed from: g */
    public final StringBuilder f1381g = new StringBuilder(128);

    /* JADX INFO: renamed from: f */
    public final String f1380f = "FragmentManager";

    /* JADX INFO: renamed from: a */
    public final void m1134a() {
        StringBuilder sb = this.f1381g;
        if (sb.length() > 0) {
            Log.d(this.f1380f, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m1134a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m1134a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            char c3 = cArr[i3 + i5];
            if (c3 == '\n') {
                m1134a();
            } else {
                this.f1381g.append(c3);
            }
        }
    }
}
