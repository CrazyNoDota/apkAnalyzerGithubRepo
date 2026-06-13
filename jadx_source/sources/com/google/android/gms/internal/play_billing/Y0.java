package com.google.android.gms.internal.play_billing;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y0 f2959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y0 f2960c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CancellationException f2961a;

    static {
        if (t2.f3081i) {
            f2960c = null;
            f2959b = null;
        } else {
            f2960c = new Y0(null);
            f2959b = new Y0(null);
        }
    }

    public Y0(CancellationException cancellationException) {
        this.f2961a = cancellationException;
    }
}
