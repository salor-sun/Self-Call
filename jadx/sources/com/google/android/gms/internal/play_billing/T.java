package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f31575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f31576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f31577c;

    T(Object obj, Object obj2, Object obj3) {
        this.f31575a = obj;
        this.f31576b = obj2;
        this.f31577c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f31577c;
        Object obj2 = this.f31576b;
        Object obj3 = this.f31575a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + "=" + String.valueOf(obj2) + " and " + String.valueOf(obj3) + "=" + String.valueOf(obj));
    }
}
