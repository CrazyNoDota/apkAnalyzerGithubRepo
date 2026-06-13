package R;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1453d;

    public l(int i3, int i4, long j3, long j4) {
        this.f1450a = i3;
        this.f1451b = i4;
        this.f1452c = j3;
        this.f1453d = j4;
    }

    public static l a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            l lVar = new l(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return lVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f1450a);
            dataOutputStream.writeInt(this.f1451b);
            dataOutputStream.writeLong(this.f1452c);
            dataOutputStream.writeLong(this.f1453d);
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
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f1451b == lVar.f1451b && this.f1452c == lVar.f1452c && this.f1450a == lVar.f1450a && this.f1453d == lVar.f1453d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f1451b), Long.valueOf(this.f1452c), Integer.valueOf(this.f1450a), Long.valueOf(this.f1453d));
    }
}
