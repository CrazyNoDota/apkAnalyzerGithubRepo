package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0288q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0287p f3240a = new C0287p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0287p f3241b;

    static {
        C0287p c0287p = null;
        try {
            c0287p = (C0287p) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f3241b = c0287p;
    }
}
