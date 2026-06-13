package G0;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class c extends H0.a {
    public static final Parcelable.Creator<c> CREATOR = new D0.j(10);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Scope[] f354o = new Scope[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final D0.c[] f355p = new D0.c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f359d;
    public IBinder e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scope[] f360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bundle f361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Account f362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public D0.c[] f363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public D0.c[] f364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f366l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f367m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f368n;

    public c(int i3, int i4, int i5, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, D0.c[] cVarArr, D0.c[] cVarArr2, boolean z3, int i6, boolean z4, String str2) {
        scopeArr = scopeArr == null ? f354o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        D0.c[] cVarArr3 = f355p;
        cVarArr = cVarArr == null ? cVarArr3 : cVarArr;
        cVarArr2 = cVarArr2 == null ? cVarArr3 : cVarArr2;
        this.f356a = i3;
        this.f357b = i4;
        this.f358c = i5;
        if ("com.google.android.gms".equals(str)) {
            this.f359d = "com.google.android.gms";
        } else {
            this.f359d = str;
        }
        if (i3 < 2) {
            Account accountA = null;
            if (iBinder != null) {
                int i7 = AbstractBinderC0025a.f348b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface a3 = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new A(iBinder);
                if (a3 != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            accountA = ((A) a3).a();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
            }
            this.f362h = accountA;
        } else {
            this.e = iBinder;
            this.f362h = account;
        }
        this.f360f = scopeArr;
        this.f361g = bundle;
        this.f363i = cVarArr;
        this.f364j = cVarArr2;
        this.f365k = z3;
        this.f366l = i6;
        this.f367m = z4;
        this.f368n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        D0.j.a(this, parcel, i3);
    }
}
