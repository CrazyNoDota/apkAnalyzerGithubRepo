package p128k;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.concurrent.Executor;
import p009C0.C0098d;
import p013D0.C0136g;
import p024G0.C0214f;
import p084X0.AbstractC0832p;
import p084X0.C0822f;
import p084X0.C0823g;
import p091a.AbstractC0872a;
import p096b0.C1022o;
import p105d1.C1320a;
import p105d1.C1321b;
import p105d1.C1322c;
import p126j1.C1567M;
import p126j1.C1568N;
import p126j1.C1587d0;
import p126j1.C1591f0;
import p126j1.C1593g0;
import p126j1.C1601k0;
import p126j1.EnumC1579Z;
import p131k2.C1744h;
import p146o2.InterfaceC1913a;
import p159s0.C2062f;
import p162t0.InterfaceC2072b;
import p176x0.C2136d;
import p176x0.C2142j;
import p179y0.InterfaceC2158c;
import p179y0.InterfaceC2159d;
import p182z0.InterfaceC2179c;

/* JADX INFO: renamed from: k.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1694s0 implements InterfaceC2072b {

    /* JADX INFO: renamed from: f */
    public Object f4678f = null;

    /* JADX INFO: renamed from: g */
    public Object f4679g = null;

    /* JADX INFO: renamed from: h */
    public Object f4680h = null;

    /* JADX INFO: renamed from: i */
    public Object f4681i = null;

    /* JADX INFO: renamed from: j */
    public Object f4682j = null;

    /* JADX INFO: renamed from: k */
    public Object f4683k = null;

    /* JADX INFO: renamed from: l */
    public Object f4684l;

    /* JADX INFO: renamed from: c */
    public static byte[] m3592c(Context context, String str, String str2) throws CharConversionException {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        try {
            String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
            if (string == null) {
                return null;
            }
            return AbstractC0872a.m1665o(string);
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(AbstractC1664d0.m3552b("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }

    /* JADX INFO: renamed from: d */
    public static C0822f m3593d(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            C1593g0 c1593g0M3427F = C1593g0.m3427F(byteArrayInputStream, C1287o.m2884a());
            byteArrayInputStream.close();
            return new C0822f(3, (C1587d0) ((C1593g0) C0098d.m410r(c1593g0M3427F).f125h).m2937x());
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized C1320a m3594a() {
        C1320a c1320a;
        try {
            if (((String) this.f4679g) == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            synchronized (C1320a.f3471b) {
                try {
                    byte[] bArrM3592c = m3592c((Context) this.f4678f, (String) this.f4679g, (String) this.f4680h);
                    if (bArrM3592c == null) {
                        if (((String) this.f4681i) != null) {
                            this.f4682j = m3597f();
                        }
                        this.f4684l = m3595b();
                    } else if (((String) this.f4681i) != null) {
                        this.f4684l = m3596e(bArrM3592c);
                    } else {
                        this.f4684l = m3593d(bArrM3592c);
                    }
                    c1320a = new C1320a(this);
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return c1320a;
    }

    /* JADX INFO: renamed from: b */
    public C0822f m3595b() throws GeneralSecurityException, IOException {
        if (((C0823g) this.f4683k) == null) {
            throw new GeneralSecurityException("cannot read or generate keyset");
        }
        C0822f c0822f = new C0822f(3, C1593g0.m3426E());
        C0823g c0823g = (C0823g) this.f4683k;
        synchronized (c0822f) {
            c0822f.m1522a(c0823g.f2031a);
        }
        int iM3454C = AbstractC0832p.m1541a((C1593g0) c0822f.m1524c().f125h).m3458A().m3454C();
        synchronized (c0822f) {
            for (int i3 = 0; i3 < ((C1593g0) ((C1587d0) c0822f.f2030b).f3398g).m3432B(); i3++) {
                try {
                    C1591f0 c1591f0M3431A = ((C1593g0) ((C1587d0) c0822f.f2030b).f3398g).m3431A(i3);
                    if (c1591f0M3431A.m3422D() == iM3454C) {
                        if (!c1591f0M3431A.m3424F().equals(EnumC1579Z.f4440h)) {
                            throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + iM3454C);
                        }
                        C1587d0 c1587d0 = (C1587d0) c0822f.f2030b;
                        c1587d0.m2919e();
                        C1593g0.m3429y((C1593g0) c1587d0.f3398g, iM3454C);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new GeneralSecurityException("key not found: " + iM3454C);
        }
        Context context = (Context) this.f4678f;
        String str = (String) this.f4679g;
        String str2 = (String) this.f4680h;
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        SharedPreferences.Editor editorEdit = str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext).edit() : applicationContext.getSharedPreferences(str2, 0).edit();
        if (((C1321b) this.f4682j) != null) {
            C0098d c0098dM1524c = c0822f.m1524c();
            C1321b c1321b = (C1321b) this.f4682j;
            byte[] bArr = new byte[0];
            C1593g0 c1593g0 = (C1593g0) c0098dM1524c.f125h;
            byte[] bArrMo1514a = c1321b.mo1514a(c1593g0.m2738e(), bArr);
            try {
                if (!C1593g0.m3428G(c1321b.mo1515b(bArrMo1514a, bArr), C1287o.m2884a()).equals(c1593g0)) {
                    throw new GeneralSecurityException("cannot encrypt keyset");
                }
                C1567M c1567mM3353B = C1568N.m3353B();
                C1273h c1273hM2809i = AbstractC1275i.m2809i(bArrMo1514a, 0, bArrMo1514a.length);
                c1567mM3353B.m2919e();
                C1568N.m3355y((C1568N) c1567mM3353B.f3398g, c1273hM2809i);
                C1601k0 c1601k0M1541a = AbstractC0832p.m1541a(c1593g0);
                c1567mM3353B.m2919e();
                C1568N.m3356z((C1568N) c1567mM3353B.f3398g, c1601k0M1541a);
                if (!editorEdit.putString(str, AbstractC0872a.m1641Z(((C1568N) c1567mM3353B.m2916b()).m2738e())).commit()) {
                    throw new IOException("Failed to write to SharedPreferences");
                }
            } catch (C1236C unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } else if (!editorEdit.putString(str, AbstractC0872a.m1641Z(((C1593g0) c0822f.m1524c().f125h).m2738e())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
        return c0822f;
    }

    /* JADX INFO: renamed from: e */
    public C0822f m3596e(byte[] bArr) {
        try {
            this.f4682j = new C1322c().m2985c((String) this.f4681i);
            try {
                return new C0822f(3, (C1587d0) ((C1593g0) C0098d.m409L(new C0822f(1, new ByteArrayInputStream(bArr)), (C1321b) this.f4682j).f125h).m2937x());
            } catch (IOException | GeneralSecurityException e) {
                try {
                    return m3593d(bArr);
                } catch (IOException unused) {
                    throw e;
                }
            }
        } catch (GeneralSecurityException | ProviderException e3) {
            try {
                C0822f c0822fM3593d = m3593d(bArr);
                Log.w("a", "cannot use Android Keystore, it'll be disabled", e3);
                return c0822fM3593d;
            } catch (IOException unused2) {
                throw e3;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public C1321b m3597f() throws KeyStoreException {
        C1322c c1322c = new C1322c();
        try {
            boolean zM2983a = C1322c.m2983a((String) this.f4681i);
            try {
                return c1322c.m2985c((String) this.f4681i);
            } catch (GeneralSecurityException | ProviderException e) {
                if (!zM2983a) {
                    throw new KeyStoreException(AbstractC1664d0.m3552b("the master key ", (String) this.f4681i, " exists but is unusable"), e);
                }
                Log.w("a", "cannot use Android Keystore, it'll be disabled", e);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e3) {
            Log.w("a", "cannot use Android Keystore, it'll be disabled", e3);
            return null;
        }
    }

    @Override // p146o2.InterfaceC1913a
    public Object get() {
        return new C2142j((Context) ((C1022o) this.f4678f).f2897g, (C2062f) ((InterfaceC1913a) this.f4679g).get(), (InterfaceC2159d) ((InterfaceC1913a) this.f4680h).get(), (C2136d) ((C1744h) this.f4681i).get(), (Executor) ((InterfaceC1913a) this.f4682j).get(), (InterfaceC2179c) ((InterfaceC1913a) this.f4683k).get(), new C0214f(1), new C0136g(1), (InterfaceC2158c) ((InterfaceC1913a) this.f4684l).get());
    }
}
