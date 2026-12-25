package com.facebook.imagepipeline.nativecode;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f28732a;

    public static synchronized void a() {
        if (!f28732a) {
            B6.a.d("static-webp");
            f28732a = true;
        }
    }
}
