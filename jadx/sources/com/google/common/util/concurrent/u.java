package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
abstract class u {
    static void a(Throwable th) {
        p009a8.l.j(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
