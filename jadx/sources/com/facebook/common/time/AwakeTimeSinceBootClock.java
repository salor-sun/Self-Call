package com.facebook.common.time;

import p230q4.c;

/* JADX INFO: loaded from: classes.dex */
public class AwakeTimeSinceBootClock implements c {
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // p230q4.c, p230q4.b
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // p230q4.c, p230q4.b
    public long nowNanos() {
        return System.nanoTime();
    }
}
