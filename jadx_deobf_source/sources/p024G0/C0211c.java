package p024G0;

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
import p013D0.C0132c;
import p013D0.C0139j;
import p028H0.AbstractC0247a;

/* JADX INFO: renamed from: G0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0211c extends AbstractC0247a {
    public static final Parcelable.Creator<C0211c> CREATOR = new C0139j(10);

    /* JADX INFO: renamed from: o */
    public static final Scope[] f380o = new Scope[0];

    /* JADX INFO: renamed from: p */
    public static final C0132c[] f381p = new C0132c[0];

    /* JADX INFO: renamed from: a */
    public final int f382a;

    /* JADX INFO: renamed from: b */
    public final int f383b;

    /* JADX INFO: renamed from: c */
    public final int f384c;

    /* JADX INFO: renamed from: d */
    public String f385d;

    /* JADX INFO: renamed from: e */
    public IBinder f386e;

    /* JADX INFO: renamed from: f */
    public Scope[] f387f;

    /* JADX INFO: renamed from: g */
    public Bundle f388g;

    /* JADX INFO: renamed from: h */
    public Account f389h;

    /* JADX INFO: renamed from: i */
    public C0132c[] f390i;

    /* JADX INFO: renamed from: j */
    public C0132c[] f391j;

    /* JADX INFO: renamed from: k */
    public final boolean f392k;

    /* JADX INFO: renamed from: l */
    public final int f393l;

    /* JADX INFO: renamed from: m */
    public final boolean f394m;

    /* JADX INFO: renamed from: n */
    public final String f395n;

    public C0211c(int i3, int i4, int i5, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C0132c[] c0132cArr, C0132c[] c0132cArr2, boolean z3, int i6, boolean z4, String str2) {
        scopeArr = scopeArr == null ? f380o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        C0132c[] c0132cArr3 = f381p;
        c0132cArr = c0132cArr == null ? c0132cArr3 : c0132cArr;
        c0132cArr2 = c0132cArr2 == null ? c0132cArr3 : c0132cArr2;
        this.f382a = i3;
        this.f383b = i4;
        this.f384c = i5;
        if ("com.google.android.gms".equals(str)) {
            this.f385d = "com.google.android.gms";
        } else {
            this.f385d = str;
        }
        if (i3 < 2) {
            Account accountM610a = null;
            if (iBinder != null) {
                int i7 = AbstractBinderC0209a.f373b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface c0208a = iInterfaceQueryLocalInterface instanceof InterfaceC0212d ? (InterfaceC0212d) iInterfaceQueryLocalInterface : new C0208A(iBinder);
                if (c0208a != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            accountM610a = ((C0208A) c0208a).m610a();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
            }
            this.f389h = accountM610a;
        } else {
            this.f386e = iBinder;
            this.f389h = account;
        }
        this.f387f = scopeArr;
        this.f388g = bundle;
        this.f390i = c0132cArr;
        this.f391j = c0132cArr2;
        this.f392k = z3;
        this.f393l = i6;
        this.f394m = z4;
        this.f395n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        C0139j.m495a(this, parcel, i3);
    }
}
