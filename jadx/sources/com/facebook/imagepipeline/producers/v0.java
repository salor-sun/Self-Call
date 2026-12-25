package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v0 f29042a = new v0();

    private v0() {
    }

    public static final int a(int i10) {
        return (int) (i10 * 1.3333334f);
    }

    public static final boolean b(int i10, int i11, p119i5.g gVar) {
        if (gVar == null) {
            return ((float) a(i10)) >= 2048.0f && a(i11) >= 2048;
        }
        return a(i10) >= gVar.f37667a && a(i11) >= gVar.f37668b;
    }

    public static final boolean c(p203o5.k kVar, p119i5.g gVar) {
        if (kVar == null) {
            return false;
        }
        int iU0 = kVar.u0();
        return (iU0 == 90 || iU0 == 270) ? b(kVar.getHeight(), kVar.getWidth(), gVar) : b(kVar.getWidth(), kVar.getHeight(), gVar);
    }
}
