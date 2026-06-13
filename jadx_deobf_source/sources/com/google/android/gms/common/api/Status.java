package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p003A2.AbstractC0010h;
import p013D0.C0130a;
import p013D0.C0139j;
import p024G0.AbstractC0223o;
import p028H0.AbstractC0247a;
import p045M.C0510k;
import p091a.AbstractC0872a;
import p183z1.C2186g;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC0247a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new C0139j(3);

    /* JADX INFO: renamed from: a */
    public final int f2961a;

    /* JADX INFO: renamed from: b */
    public final String f2962b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f2963c;

    /* JADX INFO: renamed from: d */
    public final C0130a f2964d;

    public Status(int i3, String str, PendingIntent pendingIntent, C0130a c0130a) {
        this.f2961a = i3;
        this.f2962b = str;
        this.f2963c = pendingIntent;
        this.f2964d = c0130a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f2961a == status.f2961a && AbstractC0223o.m638h(this.f2962b, status.f2962b) && AbstractC0223o.m638h(this.f2963c, status.f2963c) && AbstractC0223o.m638h(this.f2964d, status.f2964d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2961a), this.f2962b, this.f2963c, this.f2964d});
    }

    public final String toString() {
        C2186g c2186g = new C2186g(this);
        String strM15j = this.f2962b;
        if (strM15j == null) {
            int i3 = this.f2961a;
            switch (i3) {
                case -1:
                    strM15j = "SUCCESS_CACHE";
                    break;
                case 0:
                    strM15j = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strM15j = AbstractC0010h.m15j("unknown status code: ", i3);
                    break;
                case 2:
                    strM15j = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strM15j = "SERVICE_DISABLED";
                    break;
                case 4:
                    strM15j = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strM15j = "INVALID_ACCOUNT";
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    strM15j = "RESOLUTION_REQUIRED";
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    strM15j = "NETWORK_ERROR";
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    strM15j = "INTERNAL_ERROR";
                    break;
                case 10:
                    strM15j = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strM15j = "ERROR";
                    break;
                case 14:
                    strM15j = "INTERRUPTED";
                    break;
                case 15:
                    strM15j = "TIMEOUT";
                    break;
                case 16:
                    strM15j = "CANCELED";
                    break;
                case 17:
                    strM15j = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strM15j = "DEAD_CLIENT";
                    break;
                case 19:
                    strM15j = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strM15j = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strM15j = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strM15j = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        c2186g.m4040l(strM15j, "statusCode");
        c2186g.m4040l(this.f2963c, "resolution");
        return c2186g.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1626J0(parcel, 1, 4);
        parcel.writeInt(this.f2961a);
        AbstractC0872a.m1614D0(parcel, 2, this.f2962b);
        AbstractC0872a.m1612C0(parcel, 3, this.f2963c, i3);
        AbstractC0872a.m1612C0(parcel, 4, this.f2964d, i3);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }
}
