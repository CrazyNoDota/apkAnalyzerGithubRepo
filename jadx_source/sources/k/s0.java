package k;

import a.AbstractC0119a;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import d1.C0307a;
import d1.C0308b;
import d1.C0309c;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.concurrent.Executor;
import k2.C0507h;
import t0.InterfaceC0686b;
import x0.C0719d;
import x0.C0725j;
import y0.InterfaceC0731c;
import y0.InterfaceC0732d;
import z0.InterfaceC0745c;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements InterfaceC0686b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4467f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4468g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4469h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f4470i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f4471j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f4472k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f4473l;

    public static byte[] c(Context context, String str, String str2) throws CharConversionException {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        try {
            String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
            if (string == null) {
                return null;
            }
            return AbstractC0119a.o(string);
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(d0.b("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }

    public static X0.f d(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            j1.g0 g0VarF = j1.g0.F(byteArrayInputStream, C0286o.a());
            byteArrayInputStream.close();
            return new X0.f(3, (j1.d0) ((j1.g0) C0.d.r(g0VarF).f116h).x());
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public synchronized C0307a a() {
        C0307a c0307a;
        try {
            if (((String) this.f4468g) == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            synchronized (C0307a.f3322b) {
                try {
                    byte[] bArrC = c((Context) this.f4467f, (String) this.f4468g, (String) this.f4469h);
                    if (bArrC == null) {
                        if (((String) this.f4470i) != null) {
                            this.f4471j = f();
                        }
                        this.f4473l = b();
                    } else if (((String) this.f4470i) != null) {
                        this.f4473l = e(bArrC);
                    } else {
                        this.f4473l = d(bArrC);
                    }
                    c0307a = new C0307a(this);
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0307a;
    }

    public X0.f b() throws GeneralSecurityException, IOException {
        if (((X0.g) this.f4472k) == null) {
            throw new GeneralSecurityException("cannot read or generate keyset");
        }
        X0.f fVar = new X0.f(3, j1.g0.E());
        X0.g gVar = (X0.g) this.f4472k;
        synchronized (fVar) {
            fVar.a(gVar.f1939a);
        }
        int iC = X0.p.a((j1.g0) fVar.c().f116h).A().C();
        synchronized (fVar) {
            for (int i3 = 0; i3 < ((j1.g0) ((j1.d0) fVar.f1938b).f3251g).B(); i3++) {
                try {
                    j1.f0 f0VarA = ((j1.g0) ((j1.d0) fVar.f1938b).f3251g).A(i3);
                    if (f0VarA.D() == iC) {
                        if (!f0VarA.F().equals(j1.Z.f4242h)) {
                            throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + iC);
                        }
                        j1.d0 d0Var = (j1.d0) fVar.f1938b;
                        d0Var.e();
                        j1.g0.y((j1.g0) d0Var.f3251g, iC);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new GeneralSecurityException("key not found: " + iC);
        }
        Context context = (Context) this.f4467f;
        String str = (String) this.f4468g;
        String str2 = (String) this.f4469h;
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        SharedPreferences.Editor editorEdit = str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext).edit() : applicationContext.getSharedPreferences(str2, 0).edit();
        if (((C0308b) this.f4471j) != null) {
            C0.d dVarC = fVar.c();
            C0308b c0308b = (C0308b) this.f4471j;
            byte[] bArr = new byte[0];
            j1.g0 g0Var = (j1.g0) dVarC.f116h;
            byte[] bArrA = c0308b.a(g0Var.e(), bArr);
            try {
                if (!j1.g0.G(c0308b.b(bArrA, bArr), C0286o.a()).equals(g0Var)) {
                    throw new GeneralSecurityException("cannot encrypt keyset");
                }
                j1.M mB = j1.N.B();
                C0279h c0279hI = AbstractC0280i.i(bArrA, 0, bArrA.length);
                mB.e();
                j1.N.y((j1.N) mB.f3251g, c0279hI);
                j1.k0 k0VarA = X0.p.a(g0Var);
                mB.e();
                j1.N.z((j1.N) mB.f3251g, k0VarA);
                if (!editorEdit.putString(str, AbstractC0119a.Z(((j1.N) mB.b()).e())).commit()) {
                    throw new IOException("Failed to write to SharedPreferences");
                }
            } catch (com.google.crypto.tink.shaded.protobuf.C unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } else if (!editorEdit.putString(str, AbstractC0119a.Z(((j1.g0) fVar.c().f116h).e())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
        return fVar;
    }

    public X0.f e(byte[] bArr) {
        try {
            this.f4471j = new C0309c().c((String) this.f4470i);
            try {
                return new X0.f(3, (j1.d0) ((j1.g0) C0.d.L(new X0.f(1, new ByteArrayInputStream(bArr)), (C0308b) this.f4471j).f116h).x());
            } catch (IOException | GeneralSecurityException e) {
                try {
                    return d(bArr);
                } catch (IOException unused) {
                    throw e;
                }
            }
        } catch (GeneralSecurityException | ProviderException e3) {
            try {
                X0.f fVarD = d(bArr);
                Log.w("a", "cannot use Android Keystore, it'll be disabled", e3);
                return fVarD;
            } catch (IOException unused2) {
                throw e3;
            }
        }
    }

    public C0308b f() throws KeyStoreException {
        C0309c c0309c = new C0309c();
        try {
            boolean zA = C0309c.a((String) this.f4470i);
            try {
                return c0309c.c((String) this.f4470i);
            } catch (GeneralSecurityException | ProviderException e) {
                if (!zA) {
                    throw new KeyStoreException(d0.b("the master key ", (String) this.f4470i, " exists but is unusable"), e);
                }
                Log.w("a", "cannot use Android Keystore, it'll be disabled", e);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e3) {
            Log.w("a", "cannot use Android Keystore, it'll be disabled", e3);
            return null;
        }
    }

    @Override // o2.a
    public Object get() {
        return new C0725j((Context) ((b0.o) this.f4467f).f2762g, (s0.f) ((o2.a) this.f4468g).get(), (InterfaceC0732d) ((o2.a) this.f4469h).get(), (C0719d) ((C0507h) this.f4470i).get(), (Executor) ((o2.a) this.f4471j).get(), (InterfaceC0745c) ((o2.a) this.f4472k).get(), new G0.f(1), new D0.g(1), (InterfaceC0731c) ((o2.a) this.f4473l).get());
    }
}
