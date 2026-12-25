package p070ec;

import Lb.c;
import Nb.a;
import Nb.d;
import p026bb.n;
import p251rb.h0;

/* JADX INFO: renamed from: ec.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2367i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f34729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f34730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f34731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h0 f34732d;

    public C2367i(d dVar, c cVar, a aVar, h0 h0Var) {
        n.g(dVar, "nameResolver");
        n.g(cVar, "classProto");
        n.g(aVar, "metadataVersion");
        n.g(h0Var, "sourceElement");
        this.f34729a = dVar;
        this.f34730b = cVar;
        this.f34731c = aVar;
        this.f34732d = h0Var;
    }

    public final d a() {
        return this.f34729a;
    }

    public final c b() {
        return this.f34730b;
    }

    public final a c() {
        return this.f34731c;
    }

    public final h0 d() {
        return this.f34732d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2367i)) {
            return false;
        }
        C2367i c2367i = (C2367i) obj;
        return n.c(this.f34729a, c2367i.f34729a) && n.c(this.f34730b, c2367i.f34730b) && n.c(this.f34731c, c2367i.f34731c) && n.c(this.f34732d, c2367i.f34732d);
    }

    public int hashCode() {
        return (((((this.f34729a.hashCode() * 31) + this.f34730b.hashCode()) * 31) + this.f34731c.hashCode()) * 31) + this.f34732d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f34729a + ", classProto=" + this.f34730b + ", metadataVersion=" + this.f34731c + ", sourceElement=" + this.f34732d + ')';
    }
}
