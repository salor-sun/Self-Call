package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f33187a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f33189c;

    n(Class cls) {
        this.f33188b = cls.getName();
    }

    Logger a() {
        Logger logger = this.f33189c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f33187a) {
            try {
                Logger logger2 = this.f33189c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f33188b);
                this.f33189c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
