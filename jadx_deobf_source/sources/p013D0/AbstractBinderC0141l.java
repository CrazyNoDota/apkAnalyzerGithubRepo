package p013D0;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p024G0.InterfaceC0221m;
import p050N0.BinderC0547a;
import p054O0.AbstractBinderC0595a;
import p061Q0.AbstractC0621a;

/* JADX INFO: renamed from: D0.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC0141l extends AbstractBinderC0595a implements InterfaceC0221m {

    /* JADX INFO: renamed from: b */
    public final int f219b;

    public AbstractBinderC0141l(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 1);
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.f219b = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m497f(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p054O0.AbstractBinderC0595a
    /* JADX INFO: renamed from: d */
    public final boolean mo498d(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 == 1) {
            BinderC0547a binderC0547a = new BinderC0547a(mo496g());
            parcel2.writeNoException();
            int i4 = AbstractC0621a.f1455a;
            parcel2.writeStrongBinder(binderC0547a);
        } else {
            if (i3 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f219b);
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof InterfaceC0221m)) {
            try {
                InterfaceC0221m interfaceC0221m = (InterfaceC0221m) obj;
                if (((AbstractBinderC0141l) interfaceC0221m).f219b != this.f219b) {
                    return false;
                }
                return Arrays.equals(mo496g(), new BinderC0547a(((AbstractBinderC0141l) interfaceC0221m).mo496g()).f1272b);
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract byte[] mo496g();

    public final int hashCode() {
        return this.f219b;
    }
}
