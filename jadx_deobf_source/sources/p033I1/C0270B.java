package p033I1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import p008C.C0087k;
import p013D0.C0139j;
import p028H0.AbstractC0247a;
import p091a.AbstractC0872a;
import p143o.C1892b;

/* JADX INFO: renamed from: I1.B */
/* JADX INFO: loaded from: classes.dex */
public final class C0270B extends AbstractC0247a {
    public static final Parcelable.Creator<C0270B> CREATOR = new C0139j(11);

    /* JADX INFO: renamed from: a */
    public final Bundle f542a;

    /* JADX INFO: renamed from: b */
    public C1892b f543b;

    /* JADX INFO: renamed from: c */
    public C0269A f544c;

    public C0270B(Bundle bundle) {
        this.f542a = bundle;
    }

    /* JADX INFO: renamed from: a */
    public final Map m682a() {
        if (this.f543b == null) {
            C1892b c1892b = new C1892b();
            Bundle bundle = this.f542a;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        c1892b.put(str, str2);
                    }
                }
            }
            this.f543b = c1892b;
        }
        return this.f543b;
    }

    /* JADX INFO: renamed from: b */
    public final String m683b() {
        Bundle bundle = this.f542a;
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    /* JADX INFO: renamed from: c */
    public final C0269A m684c() {
        if (this.f544c == null) {
            Bundle bundle = this.f542a;
            if (C0087k.m376z(bundle)) {
                this.f544c = new C0269A(new C0087k(bundle));
            }
        }
        return this.f544c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1609A0(parcel, 2, this.f542a);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }
}
