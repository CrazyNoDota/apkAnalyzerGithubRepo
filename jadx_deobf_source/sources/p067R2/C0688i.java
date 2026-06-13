package p067R2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: R2.i */
/* JADX INFO: loaded from: classes.dex */
public class C0688i extends AbstractC0685f {
    @Override // p067R2.AbstractC0685f
    /* JADX INFO: renamed from: b */
    public C0684e mo1292b(C0691l c0691l) {
        AbstractC0011i.m26e(c0691l, "path");
        File fileM1306e = c0691l.m1306e();
        boolean zIsFile = fileM1306e.isFile();
        boolean zIsDirectory = fileM1306e.isDirectory();
        long jLastModified = fileM1306e.lastModified();
        long length = fileM1306e.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || fileM1306e.exists()) {
            return new C0684e(zIsFile, zIsDirectory, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void mo1297c(C0691l c0691l, C0691l c0691l2) throws IOException {
        AbstractC0011i.m26e(c0691l2, "target");
        if (c0691l.m1306e().renameTo(c0691l2.m1306e())) {
            return;
        }
        throw new IOException("failed to move " + c0691l + " to " + c0691l2);
    }

    /* JADX INFO: renamed from: d */
    public final void m1298d(C0691l c0691l) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileM1306e = c0691l.m1306e();
        if (fileM1306e.delete() || !fileM1306e.exists()) {
            return;
        }
        throw new IOException("failed to delete " + c0691l);
    }

    /* JADX INFO: renamed from: e */
    public final C0687h m1299e(C0691l c0691l) {
        return new C0687h(false, new RandomAccessFile(c0691l.m1306e(), "r"));
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC0699t m1300f(C0691l c0691l) {
        AbstractC0011i.m26e(c0691l, "file");
        File fileM1306e = c0691l.m1306e();
        int i3 = AbstractC0690k.f1660a;
        return new C0686g(new FileInputStream(fileM1306e));
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
