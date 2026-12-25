package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f28157a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f28158b = 3000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f28159c = 30000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f28160d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f28161e = true;

    static int a() {
        return f28160d;
    }

    static long b() {
        return f28159c;
    }

    static long c() {
        return f28158b;
    }

    static void d(long j10) {
        f28159c = j10;
    }

    static void e(int i10) {
        f28160d = i10;
    }

    static void f(long j10) {
        f28158b = j10;
    }

    static void g(boolean z10) {
        f28157a = z10;
    }

    static void h(boolean z10) {
        f28161e = z10;
    }

    static boolean i() {
        return f28161e;
    }

    static boolean j() {
        return f28157a;
    }
}
