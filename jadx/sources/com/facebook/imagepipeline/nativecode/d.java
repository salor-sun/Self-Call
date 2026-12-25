package com.facebook.imagepipeline.nativecode;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f28731a;

    public static synchronized void a() {
        if (!f28731a) {
            B6.a.d("native-imagetranscoder");
            f28731a = true;
        }
    }
}
