package com.facebook.react.uimanager;

/* JADX INFO: loaded from: classes2.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W f30141a = new W();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f30142b = 1;

    private W() {
    }

    public static final synchronized int a() {
        int i10;
        i10 = f30142b;
        f30142b = i10 + 10;
        return i10;
    }
}
