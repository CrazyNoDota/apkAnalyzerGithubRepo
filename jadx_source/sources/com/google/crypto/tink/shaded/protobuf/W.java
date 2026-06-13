package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f3172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V f3173b;

    static {
        V v3 = null;
        try {
            v3 = (V) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f3172a = v3;
        f3173b = new V();
    }
}
