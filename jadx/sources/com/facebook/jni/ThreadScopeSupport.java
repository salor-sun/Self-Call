package com.facebook.jni;

import B6.a;

/* JADX INFO: loaded from: classes.dex */
public class ThreadScopeSupport {
    static {
        a.d("fbjni");
    }

    private static void runStdFunction(long j10) {
        runStdFunctionImpl(j10);
    }

    private static native void runStdFunctionImpl(long j10);
}
