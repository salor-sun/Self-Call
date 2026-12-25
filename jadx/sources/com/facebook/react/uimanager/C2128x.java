package com.facebook.react.uimanager;

/* JADX INFO: renamed from: com.facebook.react.uimanager.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2128x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2128x f30341a = new C2128x();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.x$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30342a;

        static {
            int[] iArr = new int[com.facebook.yoga.h.values().length];
            try {
                iArr[com.facebook.yoga.h.LTR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.facebook.yoga.h.RTL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f30342a = iArr;
        }
    }

    static {
        G5.b.a("LayoutDirectionUtil", G5.a.ERROR);
    }

    private C2128x() {
    }

    public static final int a(com.facebook.yoga.h hVar) {
        p026bb.n.g(hVar, "direction");
        int i10 = a.f30342a[hVar.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? 2 : 1;
        }
        return 0;
    }
}
