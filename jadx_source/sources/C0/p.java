package C0;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import i1.InterfaceC0363a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import m0.C;
import m0.H;

/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC0363a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static p f141j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f145i;

    public p(C c3, int i3, Consumer consumer, Runnable runnable) {
        this.f142f = i3;
        this.f143g = consumer;
        this.f144h = runnable;
        this.f145i = c3;
    }

    public static synchronized p c(Context context) {
        try {
            if (f141j == null) {
                f141j = new p(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new L0.a("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f141j;
    }

    @Override // i1.InterfaceC0363a
    public byte[] a(byte[] bArr, int i3) throws InvalidAlgorithmParameterException {
        if (i3 > this.f142f) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        k1.m mVar = (k1.m) this.f143g;
        ((Mac) mVar.get()).update(bArr);
        return Arrays.copyOf(((Mac) mVar.get()).doFinal(), i3);
    }

    public void b(Throwable th) {
        boolean z3 = th instanceof TimeoutException;
        C c3 = (C) this.f145i;
        if (z3) {
            c3.Q(114, 28, H.f4713E);
            AbstractC0244q0.h("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            c3.Q(107, 28, H.f4713E);
            AbstractC0244q0.h("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.f144h).run();
    }

    public synchronized W0.q d(n nVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(nVar.toString()));
            }
            if (!((m) this.f145i).d(nVar)) {
                m mVar = new m(this);
                this.f145i = mVar;
                mVar.d(nVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return nVar.f138b.f1900a;
    }

    public p(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f145i = new m(this);
        this.f142f = 1;
        this.f144h = scheduledExecutorService;
        this.f143g = context.getApplicationContext();
    }

    public p(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        k1.m mVar = new k1.m(this);
        this.f143g = mVar;
        if (A2.h.e(2)) {
            this.f144h = str;
            this.f145i = secretKeySpec;
            if (secretKeySpec.getEncoded().length >= 16) {
                switch (str) {
                    case "HMACSHA1":
                        this.f142f = 20;
                        break;
                    case "HMACSHA224":
                        this.f142f = 28;
                        break;
                    case "HMACSHA256":
                        this.f142f = 32;
                        break;
                    case "HMACSHA384":
                        this.f142f = 48;
                        break;
                    case "HMACSHA512":
                        this.f142f = 64;
                        break;
                    default:
                        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
                }
                mVar.get();
                return;
            }
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
