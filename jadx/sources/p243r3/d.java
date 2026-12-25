package p243r3;

import Qa.e;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f42308c;

    public d(f fVar) {
        this.f42308c = fVar;
    }

    @Override // p243r3.h
    public Object a(e eVar) {
        return this.f42308c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && n.c(this.f42308c, ((d) obj).f42308c);
    }

    public int hashCode() {
        return this.f42308c.hashCode();
    }

    public String toString() {
        return "RealSizeResolver(size=" + this.f42308c + ')';
    }
}
