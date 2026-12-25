package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f31309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f31310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f31311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f31312d;

    public static boolean a(Context context) {
        return g(context.getPackageManager());
    }

    public static boolean b(Context context) {
        return d(context.getPackageManager());
    }

    public static boolean c(Context context) {
        if (b(context) && !f.b()) {
            return true;
        }
        if (e(context)) {
            return !f.c() || f.f();
        }
        return false;
    }

    public static boolean d(PackageManager packageManager) {
        if (f31309a == null) {
            f31309a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f31309a.booleanValue();
    }

    public static boolean e(Context context) {
        if (f31310b == null) {
            f31310b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f31310b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f31311c == null) {
            f31311c = Boolean.valueOf(f.c() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f31311c.booleanValue();
    }

    public static boolean g(PackageManager packageManager) {
        if (f31312d == null) {
            boolean z10 = false;
            if (f.c() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z10 = true;
            }
            f31312d = Boolean.valueOf(z10);
        }
        return f31312d.booleanValue();
    }
}
