package p013D0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p028H0.AbstractC0247a;
import p091a.AbstractC0872a;
import p183z1.C2186g;

/* JADX INFO: renamed from: D0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0132c extends AbstractC0247a {
    public static final Parcelable.Creator<C0132c> CREATOR = new C0139j(1);

    /* JADX INFO: renamed from: a */
    public final String f202a;

    /* JADX INFO: renamed from: b */
    public final int f203b;

    /* JADX INFO: renamed from: c */
    public final long f204c;

    public C0132c() {
        this.f202a = "CLIENT_TELEMETRY";
        this.f204c = 1L;
        this.f203b = -1;
    }

    /* JADX INFO: renamed from: a */
    public final long m480a() {
        long j3 = this.f204c;
        return j3 == -1 ? this.f203b : j3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0132c) {
            C0132c c0132c = (C0132c) obj;
            String str = this.f202a;
            if (((str != null && str.equals(c0132c.f202a)) || (str == null && c0132c.f202a == null)) && m480a() == c0132c.m480a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f202a, Long.valueOf(m480a())});
    }

    public final String toString() {
        C2186g c2186g = new C2186g(this);
        c2186g.m4040l(this.f202a, "name");
        c2186g.m4040l(Long.valueOf(m480a()), "version");
        return c2186g.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1614D0(parcel, 1, this.f202a);
        AbstractC0872a.m1626J0(parcel, 2, 4);
        parcel.writeInt(this.f203b);
        long jM480a = m480a();
        AbstractC0872a.m1626J0(parcel, 3, 8);
        parcel.writeLong(jM480a);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }

    public C0132c(long j3, String str, int i3) {
        this.f202a = str;
        this.f203b = i3;
        this.f204c = j3;
    }
}
