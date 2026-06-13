package C1;

import G0.o;
import W0.q;
import android.net.TrafficStats;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p1.l;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f157m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1.g f158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.d f159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z1.g f160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f161d;
    public final l e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q1.j f165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f168l;

    static {
        new AtomicInteger(1);
    }

    public d(m1.g gVar, B1.a aVar, ExecutorService executorService, q1.j jVar) {
        gVar.a();
        E1.d dVar = new E1.d(gVar.f4863a, aVar);
        z1.g gVar2 = new z1.g(gVar);
        if (G0.f.f378h == null) {
            G0.f.f378h = new G0.f(2);
        }
        G0.f fVar = G0.f.f378h;
        if (k.f176d == null) {
            k.f176d = new k(fVar);
        }
        k kVar = k.f176d;
        l lVar = new l(new b(0, gVar));
        i iVar = new i();
        this.f163g = new Object();
        this.f167k = new HashSet();
        this.f168l = new ArrayList();
        this.f158a = gVar;
        this.f159b = dVar;
        this.f160c = gVar2;
        this.f161d = kVar;
        this.e = lVar;
        this.f162f = iVar;
        this.f164h = executorService;
        this.f165i = jVar;
    }

    /* JADX WARN: Finally extract failed */
    public final void a() {
        D1.b bVarB;
        synchronized (f157m) {
            try {
                m1.g gVar = this.f158a;
                gVar.a();
                z1.g gVarK = z1.g.k(gVar.f4863a);
                try {
                    bVarB = this.f160c.B();
                    int i3 = bVarB.f218b;
                    boolean z3 = true;
                    if (i3 != 2 && i3 != 1) {
                        z3 = false;
                    }
                    if (z3) {
                        String strF = f(bVarB);
                        z1.g gVar2 = this.f160c;
                        D1.a aVarA = bVarB.a();
                        aVarA.f211a = strF;
                        aVarA.f212b = 3;
                        bVarB = aVarA.a();
                        gVar2.y(bVarB);
                    }
                    if (gVarK != null) {
                        gVarK.C();
                    }
                } catch (Throwable th) {
                    if (gVarK != null) {
                        gVarK.C();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        i(bVarB);
        this.f165i.execute(new c(this, 2));
    }

    public final D1.b b(D1.b bVar) throws f {
        int responseCode;
        E1.c cVarF;
        m1.g gVar = this.f158a;
        gVar.a();
        String str = gVar.f4865c.f4872a;
        String str2 = bVar.f217a;
        m1.g gVar2 = this.f158a;
        gVar2.a();
        String str3 = gVar2.f4865c.f4877g;
        String str4 = bVar.f220d;
        E1.d dVar = this.f159b;
        E1.e eVar = dVar.f242c;
        if (!eVar.a()) {
            throw new f("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = E1.d.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        for (int i3 = 0; i3 <= 1; i3++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionC = dVar.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    E1.d.h(httpURLConnectionC);
                    responseCode = httpURLConnectionC.getResponseCode();
                    eVar.b(responseCode);
                } catch (Throwable th) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                cVarF = E1.d.f(httpURLConnectionC);
            } else {
                E1.d.b(httpURLConnectionC, null, str, str3);
                if (responseCode == 401 || responseCode == 404) {
                    E1.b bVarA = E1.c.a();
                    bVarA.f233a = 3;
                    cVarF = bVarA.a();
                } else {
                    if (responseCode == 429) {
                        throw new f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        E1.b bVarA2 = E1.c.a();
                        bVarA2.f233a = 2;
                        cVarF = bVarA2.a();
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            httpURLConnectionC.disconnect();
            TrafficStats.clearThreadStatsTag();
            int iB = M.j.b(cVarF.f238c);
            if (iB == 0) {
                k kVar = this.f161d;
                kVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                kVar.f177a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                D1.a aVarA = bVar.a();
                aVarA.f213c = cVarF.f236a;
                aVarA.e = Long.valueOf(cVarF.f237b);
                aVarA.f215f = Long.valueOf(seconds);
                return aVarA.a();
            }
            if (iB == 1) {
                D1.a aVarA2 = bVar.a();
                aVarA2.f216g = "BAD CONFIG";
                aVarA2.f212b = 5;
                return aVarA2.a();
            }
            if (iB != 2) {
                throw new f("Firebase Installations Service is unavailable. Please try again later.");
            }
            synchronized (this) {
                this.f166j = null;
            }
            D1.a aVarA3 = bVar.a();
            aVarA3.f212b = 2;
            return aVarA3.a();
        }
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final q c() {
        String str;
        e();
        synchronized (this) {
            str = this.f166j;
        }
        if (str != null) {
            return M0.a.r(str);
        }
        W0.i iVar = new W0.i();
        h hVar = new h(iVar);
        synchronized (this.f163g) {
            this.f168l.add(hVar);
        }
        q qVar = iVar.f1900a;
        this.f164h.execute(new c(this, 0));
        return qVar;
    }

    public final q d() {
        e();
        W0.i iVar = new W0.i();
        g gVar = new g(this.f161d, iVar);
        synchronized (this.f163g) {
            this.f168l.add(gVar);
        }
        this.f164h.execute(new c(this, 1));
        return iVar.f1900a;
    }

    public final void e() {
        m1.g gVar = this.f158a;
        gVar.a();
        o.d(gVar.f4865c.f4873b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        o.d(gVar.f4865c.f4877g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        o.d(gVar.f4865c.f4872a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        String str = gVar.f4865c.f4873b;
        Pattern pattern = k.f175c;
        o.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        gVar.a();
        o.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", k.f175c.matcher(gVar.f4865c.f4872a).matches());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String f(D1.b r6) {
        /*
            r5 = this;
            m1.g r0 = r5.f158a
            r0.a()
            java.lang.String r0 = r0.f4864b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            m1.g r0 = r5.f158a
            r0.a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.f4864b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5b
        L1e:
            r0 = 1
            int r6 = r6.f218b
            if (r6 != r0) goto L5b
            p1.l r6 = r5.e
            java.lang.Object r6 = r6.get()
            D1.c r6 = (D1.c) r6
            android.content.SharedPreferences r0 = r6.f224a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.f224a     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L3f
            android.content.SharedPreferences r2 = r6.f224a     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = "|S|id"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L41
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            r6 = move-exception
            goto L59
        L41:
            java.lang.String r2 = r6.a()     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
        L46:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L55
            C1.i r6 = r5.f162f
            r6.getClass()
            java.lang.String r2 = C1.i.a()
        L55:
            return r2
        L56:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            throw r6     // Catch: java.lang.Throwable -> L3f
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r6
        L5b:
            C1.i r6 = r5.f162f
            r6.getClass()
            java.lang.String r6 = C1.i.a()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.d.f(D1.b):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [E1.d] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [E1.a] */
    public final D1.b g(D1.b bVar) throws f {
        int responseCode;
        String str = bVar.f217a;
        String string = null;
        if (str != null && str.length() == 11) {
            D1.c cVar = (D1.c) this.e.get();
            synchronized (cVar.f224a) {
                try {
                    String[] strArr = D1.c.f223c;
                    int i3 = 0;
                    while (true) {
                        if (i3 < 4) {
                            String str2 = strArr[i3];
                            String string2 = cVar.f224a.getString("|T|" + cVar.f225b + "|" + str2, null);
                            if (string2 == null || string2.isEmpty()) {
                                i3++;
                            } else if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString("token");
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        E1.d dVar = this.f159b;
        m1.g gVar = this.f158a;
        gVar.a();
        String str3 = gVar.f4865c.f4872a;
        String str4 = bVar.f217a;
        m1.g gVar2 = this.f158a;
        gVar2.a();
        String str5 = gVar2.f4865c.f4877g;
        m1.g gVar3 = this.f158a;
        gVar3.a();
        String str6 = gVar3.f4865c.f4873b;
        E1.e eVar = dVar.f242c;
        if (!eVar.a()) {
            throw new f("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = E1.d.a("projects/" + str5 + "/installations");
        int i4 = 0;
        E1.a aVar = dVar;
        while (i4 <= 1) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = aVar.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    E1.d.g(httpURLConnectionC, str4, str6);
                    responseCode = httpURLConnectionC.getResponseCode();
                    eVar.b(responseCode);
                } catch (IOException | AssertionError unused2) {
                }
                if (responseCode >= 200 && responseCode < 300) {
                    E1.a aVarE = E1.d.e(httpURLConnectionC);
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    aVar = aVarE;
                } else {
                    try {
                        E1.d.b(httpURLConnectionC, str6, str3, str5);
                    } catch (IOException | AssertionError unused3) {
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    if (responseCode == 429) {
                        throw new f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        E1.a aVar2 = new E1.a(null, null, null, null, 2);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        aVar = aVar2;
                    } else {
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        i4++;
                        aVar = aVar;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i4++;
                    aVar = aVar;
                }
                int iB = M.j.b(aVar.e);
                if (iB != 0) {
                    if (iB != 1) {
                        throw new f("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    D1.a aVarA = bVar.a();
                    aVarA.f216g = "BAD CONFIG";
                    aVarA.f212b = 5;
                    return aVarA.a();
                }
                String str7 = aVar.f230b;
                String str8 = aVar.f231c;
                k kVar = this.f161d;
                kVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                kVar.f177a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                E1.c cVar2 = aVar.f232d;
                String str9 = cVar2.f236a;
                long j3 = cVar2.f237b;
                D1.a aVarA2 = bVar.a();
                aVarA2.f211a = str7;
                aVarA2.f212b = 4;
                aVarA2.f213c = str9;
                aVarA2.f214d = str8;
                aVarA2.e = Long.valueOf(j3);
                aVarA2.f215f = Long.valueOf(seconds);
                return aVarA2.a();
            } finally {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
        }
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void h(Exception exc) {
        synchronized (this.f163g) {
            try {
                Iterator it = this.f168l.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(D1.b bVar) {
        synchronized (this.f163g) {
            try {
                Iterator it = this.f168l.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).a(bVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
