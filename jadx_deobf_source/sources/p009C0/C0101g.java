package p009C0;

import android.util.Log;

/* JADX INFO: renamed from: C0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0101g extends ClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z3) {
        if (str != "com.google.android.gms.iid.MessengerCompat" && (str == null || !str.equals("com.google.android.gms.iid.MessengerCompat"))) {
            return super.loadClass(str, z3);
        }
        if (!Log.isLoggable("CloudMessengerCompat", 3)) {
            return C0102h.class;
        }
        Log.d("CloudMessengerCompat", "Using renamed FirebaseIidMessengerCompat class");
        return C0102h.class;
    }
}
