package p013D0;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p003A2.AbstractC0010h;
import p024G0.AbstractC0223o;
import p028H0.AbstractC0247a;
import p045M.C0510k;
import p091a.AbstractC0872a;
import p183z1.C2186g;

/* JADX INFO: renamed from: D0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0130a extends AbstractC0247a {

    /* JADX INFO: renamed from: a */
    public final int f195a;

    /* JADX INFO: renamed from: b */
    public final int f196b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f197c;

    /* JADX INFO: renamed from: d */
    public final String f198d;

    /* JADX INFO: renamed from: e */
    public static final C0130a f194e = new C0130a(0);
    public static final Parcelable.Creator<C0130a> CREATOR = new C0139j(0);

    public C0130a(int i3, int i4, PendingIntent pendingIntent, String str) {
        this.f195a = i3;
        this.f196b = i4;
        this.f197c = pendingIntent;
        this.f198d = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m479a(int i3) {
        if (i3 == 99) {
            return "UNFINISHED";
        }
        if (i3 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i3) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return "RESOLUTION_REQUIRED";
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NETWORK_ERROR";
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i3) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return AbstractC0010h.m14i(i3, "UNKNOWN_ERROR_CODE(", ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0130a)) {
            return false;
        }
        C0130a c0130a = (C0130a) obj;
        return this.f196b == c0130a.f196b && AbstractC0223o.m638h(this.f197c, c0130a.f197c) && AbstractC0223o.m638h(this.f198d, c0130a.f198d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f196b), this.f197c, this.f198d});
    }

    public final String toString() {
        C2186g c2186g = new C2186g(this);
        c2186g.m4040l(m479a(this.f196b), "statusCode");
        c2186g.m4040l(this.f197c, "resolution");
        c2186g.m4040l(this.f198d, "message");
        return c2186g.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1626J0(parcel, 1, 4);
        parcel.writeInt(this.f195a);
        AbstractC0872a.m1626J0(parcel, 2, 4);
        parcel.writeInt(this.f196b);
        AbstractC0872a.m1612C0(parcel, 3, this.f197c, i3);
        AbstractC0872a.m1614D0(parcel, 4, this.f198d);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }

    public C0130a(int i3) {
        this(1, i3, null, null);
    }

    public C0130a(int i3, PendingIntent pendingIntent) {
        this(1, i3, pendingIntent, null);
    }
}
