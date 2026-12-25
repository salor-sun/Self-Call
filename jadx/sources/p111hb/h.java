package p111hb;

import p026bb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final void a(boolean z10, Number number) {
        n.g(number, "step");
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }

    public static b b(float f10, float f11) {
        return new a(f10, f11);
    }
}
