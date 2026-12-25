package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public interface d1 {
    long a();

    long b();

    long c();

    default long d() {
        float f10 = 48;
        return K0.i.a(K0.h.j(f10), K0.h.j(f10));
    }

    default float e() {
        return Float.MAX_VALUE;
    }

    float f();
}
