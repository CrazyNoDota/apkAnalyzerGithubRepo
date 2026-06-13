package D0;

import a.AbstractC0119a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c extends H0.a {
    public static final Parcelable.Creator<c> CREATOR = new j(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f191c;

    public c() {
        this.f189a = "CLIENT_TELEMETRY";
        this.f191c = 1L;
        this.f190b = -1;
    }

    public final long a() {
        long j3 = this.f191c;
        return j3 == -1 ? this.f190b : j3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str = this.f189a;
            if (((str != null && str.equals(cVar.f189a)) || (str == null && cVar.f189a == null)) && a() == cVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f189a, Long.valueOf(a())});
    }

    public final String toString() {
        z1.g gVar = new z1.g(this);
        gVar.l(this.f189a, "name");
        gVar.l(Long.valueOf(a()), "version");
        return gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.D0(parcel, 1, this.f189a);
        AbstractC0119a.J0(parcel, 2, 4);
        parcel.writeInt(this.f190b);
        long jA = a();
        AbstractC0119a.J0(parcel, 3, 8);
        parcel.writeLong(jA);
        AbstractC0119a.I0(parcel, iG0);
    }

    public c(long j3, String str, int i3) {
        this.f189a = str;
        this.f190b = i3;
        this.f191c = j3;
    }
}
