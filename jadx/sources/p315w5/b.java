package p315w5;

import java.util.Arrays;
import p026bb.I;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44940a;

    public b(int i10) {
        this.f44940a = i10;
    }

    public final int a() {
        return this.f44940a;
    }

    public String toString() {
        I i10 = I.f27321a;
        String str = String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f44940a)}, 1));
        n.f(str, "format(...)");
        return str;
    }
}
