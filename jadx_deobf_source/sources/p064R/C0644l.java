package p064R;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: renamed from: R.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0644l {

    /* JADX INFO: renamed from: a */
    public final int f1512a;

    /* JADX INFO: renamed from: b */
    public final int f1513b;

    /* JADX INFO: renamed from: c */
    public final long f1514c;

    /* JADX INFO: renamed from: d */
    public final long f1515d;

    public C0644l(int i3, int i4, long j3, long j4) {
        this.f1512a = i3;
        this.f1513b = i4;
        this.f1514c = j3;
        this.f1515d = j4;
    }

    /* JADX INFO: renamed from: a */
    public static C0644l m1209a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C0644l c0644l = new C0644l(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return c0644l;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1210b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f1512a);
            dataOutputStream.writeInt(this.f1513b);
            dataOutputStream.writeLong(this.f1514c);
            dataOutputStream.writeLong(this.f1515d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0644l)) {
            return false;
        }
        C0644l c0644l = (C0644l) obj;
        return this.f1513b == c0644l.f1513b && this.f1514c == c0644l.f1514c && this.f1512a == c0644l.f1512a && this.f1515d == c0644l.f1515d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f1513b), Long.valueOf(this.f1514c), Integer.valueOf(this.f1512a), Long.valueOf(this.f1515d));
    }
}
