package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N f3151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N f3152b;

    static {
        N n3 = null;
        try {
            n3 = (N) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f3151a = n3;
        f3152b = new N();
    }
}
