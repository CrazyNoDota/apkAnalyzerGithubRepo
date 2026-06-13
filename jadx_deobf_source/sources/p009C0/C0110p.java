package p009C0;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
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
import p003A2.AbstractC0010h;
import p043L0.ThreadFactoryC0478a;
import p081W0.C0813q;
import p122i1.InterfaceC1418a;
import p130k1.C1718m;
import p136m0.AbstractC1790H;
import p136m0.C1785C;

/* JADX INFO: renamed from: C0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0110p implements InterfaceC1418a {

    /* JADX INFO: renamed from: j */
    public static C0110p f152j;

    /* JADX INFO: renamed from: f */
    public int f153f;

    /* JADX INFO: renamed from: g */
    public final Object f154g;

    /* JADX INFO: renamed from: h */
    public final Object f155h;

    /* JADX INFO: renamed from: i */
    public Object f156i;

    public C0110p(C1785C c1785c, int i3, Consumer consumer, Runnable runnable) {
        this.f153f = i3;
        this.f154g = consumer;
        this.f155h = runnable;
        this.f156i = c1785c;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C0110p m458c(Context context) {
        try {
            if (f152j == null) {
                f152j = new C0110p(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactoryC0478a("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f152j;
    }

    @Override // p122i1.InterfaceC1418a
    /* JADX INFO: renamed from: a */
    public byte[] mo426a(byte[] bArr, int i3) throws InvalidAlgorithmParameterException {
        if (i3 > this.f153f) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        C1718m c1718m = (C1718m) this.f154g;
        ((Mac) c1718m.get()).update(bArr);
        return Arrays.copyOf(((Mac) c1718m.get()).doFinal(), i3);
    }

    /* JADX INFO: renamed from: b */
    public void m459b(Throwable th) {
        boolean z3 = th instanceof TimeoutException;
        C1785C c1785c = (C1785C) this.f156i;
        if (z3) {
            c1785c.m3678Q(114, 28, AbstractC1790H.f4931E);
            AbstractC1197q0.m2556h("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            c1785c.m3678Q(107, 28, AbstractC1790H.f4931E);
            AbstractC1197q0.m2556h("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.f155h).run();
    }

    /* JADX INFO: renamed from: d */
    public synchronized C0813q m460d(C0108n c0108n) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(c0108n.toString()));
            }
            if (!((ServiceConnectionC0107m) this.f156i).m454d(c0108n)) {
                ServiceConnectionC0107m serviceConnectionC0107m = new ServiceConnectionC0107m(this);
                this.f156i = serviceConnectionC0107m;
                serviceConnectionC0107m.m454d(c0108n);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0108n.f148b.f1990a;
    }

    public C0110p(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f156i = new ServiceConnectionC0107m(this);
        this.f153f = 1;
        this.f155h = scheduledExecutorService;
        this.f154g = context.getApplicationContext();
    }

    public C0110p(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        C1718m c1718m = new C1718m(this);
        this.f154g = c1718m;
        if (AbstractC0010h.m10e(2)) {
            this.f155h = str;
            this.f156i = secretKeySpec;
            if (secretKeySpec.getEncoded().length >= 16) {
                switch (str) {
                    case "HMACSHA1":
                        this.f153f = 20;
                        break;
                    case "HMACSHA224":
                        this.f153f = 28;
                        break;
                    case "HMACSHA256":
                        this.f153f = 32;
                        break;
                    case "HMACSHA384":
                        this.f153f = 48;
                        break;
                    case "HMACSHA512":
                        this.f153f = 64;
                        break;
                    default:
                        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
                }
                c1718m.get();
                return;
            }
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
