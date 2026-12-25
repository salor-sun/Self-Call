package Ab;

import Ib.C0940l;
import Ib.EnumC0939k;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0940l f643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f645c;

    public w(C0940l c0940l, Collection collection, boolean z10) {
        p026bb.n.g(c0940l, "nullabilityQualifier");
        p026bb.n.g(collection, "qualifierApplicabilityTypes");
        this.f643a = c0940l;
        this.f644b = collection;
        this.f645c = z10;
    }

    public static /* synthetic */ w b(w wVar, C0940l c0940l, Collection collection, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c0940l = wVar.f643a;
        }
        if ((i10 & 2) != 0) {
            collection = wVar.f644b;
        }
        if ((i10 & 4) != 0) {
            z10 = wVar.f645c;
        }
        return wVar.a(c0940l, collection, z10);
    }

    public final w a(C0940l c0940l, Collection collection, boolean z10) {
        p026bb.n.g(c0940l, "nullabilityQualifier");
        p026bb.n.g(collection, "qualifierApplicabilityTypes");
        return new w(c0940l, collection, z10);
    }

    public final boolean c() {
        return this.f645c;
    }

    public final C0940l d() {
        return this.f643a;
    }

    public final Collection e() {
        return this.f644b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return p026bb.n.c(this.f643a, wVar.f643a) && p026bb.n.c(this.f644b, wVar.f644b) && this.f645c == wVar.f645c;
    }

    public int hashCode() {
        return (((this.f643a.hashCode() * 31) + this.f644b.hashCode()) * 31) + Boolean.hashCode(this.f645c);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f643a + ", qualifierApplicabilityTypes=" + this.f644b + ", definitelyNotNull=" + this.f645c + ')';
    }

    public /* synthetic */ w(C0940l c0940l, Collection collection, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0940l, collection, (i10 & 4) != 0 ? c0940l.c() == EnumC0939k.NOT_NULL : z10);
    }
}
