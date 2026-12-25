package expo.modules.fetch;

import Hc.B;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private B f34953a;

    public c(B b10) {
        this.f34953a = b10;
    }

    public final void a(B b10) {
        this.f34953a = b10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && n.c(this.f34953a, ((c) obj).f34953a);
    }

    public int hashCode() {
        B b10 = this.f34953a;
        if (b10 == null) {
            return 0;
        }
        return b10.hashCode();
    }

    public String toString() {
        return "RequestHolder(request=" + this.f34953a + ")";
    }
}
