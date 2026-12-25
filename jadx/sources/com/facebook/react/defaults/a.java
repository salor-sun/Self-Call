package com.facebook.react.defaults;

import Ma.n;
import Ma.v;
import Q5.f;
import Q5.g;
import Q5.h;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29330a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static E5.e f29331b = E5.e.STABLE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f29332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f29333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f29334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f29335f;

    /* JADX INFO: renamed from: com.facebook.react.defaults.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0398a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29336a;

        static {
            int[] iArr = new int[E5.e.values().length];
            try {
                iArr[E5.e.EXPERIMENTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E5.e.CANARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[E5.e.STABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29336a = iArr;
        }
    }

    private a() {
    }

    public static final boolean a() {
        return f29332c;
    }

    public static final void c() {
        d(true, true, true);
    }

    public static final void d(boolean z10, boolean z11, boolean z12) {
        Pair pairB = f29330a.b(z10, z11, z12);
        boolean zBooleanValue = ((Boolean) pairB.getFirst()).booleanValue();
        String str = (String) pairB.getSecond();
        if (!zBooleanValue) {
            throw new IllegalStateException(str.toString());
        }
        int i10 = C0398a.f29336a[f29331b.ordinal()];
        if (i10 == 1) {
            Q5.b.t(new g());
        } else if (i10 == 2) {
            Q5.b.t(new f());
        } else {
            if (i10 != 3) {
                throw new n();
            }
            Q5.b.t(new h(z11, z12, z10));
        }
        f29332c = z11;
        f29333d = z10;
        f29334e = z11;
        f29335f = z12;
        e.a();
    }

    public final Pair b(boolean z10, boolean z11, boolean z12) {
        if (!z11 || z10) {
            return (!z12 || (z10 && z11)) ? v.a(Boolean.TRUE, "") : v.a(Boolean.FALSE, "bridgelessEnabled=true requires (turboModulesEnabled=true AND fabricEnabled=true) - Please update your DefaultNewArchitectureEntryPoint.load() parameters.");
        }
        return v.a(Boolean.FALSE, "fabricEnabled=true requires turboModulesEnabled=true (is now false) - Please update your DefaultNewArchitectureEntryPoint.load() parameters.");
    }

    public final void e(E5.e eVar) {
        p026bb.n.g(eVar, "<set-?>");
        f29331b = eVar;
    }
}
