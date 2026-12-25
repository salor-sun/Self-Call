package p205o7;

import p177m7.C2663c;
import p219p7.AbstractC2806m;

/* JADX INFO: loaded from: classes2.dex */
final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2719b f40533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2663c f40534b;

    /* synthetic */ A(C2719b c2719b, C2663c c2663c, AbstractC2742z abstractC2742z) {
        this.f40533a = c2719b;
        this.f40534b = c2663c;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof A)) {
            A a10 = (A) obj;
            if (AbstractC2806m.a(this.f40533a, a10.f40533a) && AbstractC2806m.a(this.f40534b, a10.f40534b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2806m.b(this.f40533a, this.f40534b);
    }

    public final String toString() {
        return AbstractC2806m.c(this).a("key", this.f40533a).a("feature", this.f40534b).toString();
    }
}
