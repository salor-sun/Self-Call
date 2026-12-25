package Ea;

import android.content.pm.PackageManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f4636a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f4637b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ArrayList f4638c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f4639d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static PackageManager f4640e;

    private q() {
    }

    public final ArrayList a() {
        return f4638c;
    }

    public final String b() {
        return f4639d;
    }

    public final String c() {
        return f4637b;
    }

    public final PackageManager d() {
        return f4640e;
    }

    public final void e(String str) {
        p026bb.n.g(str, "<set-?>");
        f4639d = str;
    }

    public final void f(String str) {
        p026bb.n.g(str, "<set-?>");
        f4637b = str;
    }

    public final void g(PackageManager packageManager) {
        f4640e = packageManager;
    }
}
