package I1;

import a.AbstractC0119a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import o.C0609b;

/* JADX INFO: loaded from: classes.dex */
public final class B extends H0.a {
    public static final Parcelable.Creator<B> CREATOR = new D0.j(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0609b f509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f510c;

    public B(Bundle bundle) {
        this.f508a = bundle;
    }

    public final Map a() {
        if (this.f509b == null) {
            C0609b c0609b = new C0609b();
            Bundle bundle = this.f508a;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        c0609b.put(str, str2);
                    }
                }
            }
            this.f509b = c0609b;
        }
        return this.f509b;
    }

    public final String b() {
        Bundle bundle = this.f508a;
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    public final A c() {
        if (this.f510c == null) {
            Bundle bundle = this.f508a;
            if (C.k.z(bundle)) {
                this.f510c = new A(new C.k(bundle));
            }
        }
        return this.f510c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.A0(parcel, 2, this.f508a);
        AbstractC0119a.I0(parcel, iG0);
    }
}
