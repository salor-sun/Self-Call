package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f31544a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f31546c;

    N0(Class cls) {
        this.f31545b = cls.getName();
    }

    final Logger a() {
        Logger logger = this.f31546c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f31544a) {
            try {
                Logger logger2 = this.f31546c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f31545b);
                this.f31546c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
