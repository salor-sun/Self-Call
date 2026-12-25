package G;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class P implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f5709a;

    public P(Function1 function1) {
        this.f5709a = function1;
    }

    @Override // G.h2
    public Object a(R0 r10) {
        return this.f5709a.c(r10);
    }

    public final Function1 b() {
        return this.f5709a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P) && p026bb.n.c(this.f5709a, ((P) obj).f5709a);
    }

    public int hashCode() {
        return this.f5709a.hashCode();
    }

    public String toString() {
        return "ComputedValueHolder(compute=" + this.f5709a + ')';
    }
}
