package Qb;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13826c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f13827d = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f13828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient c f13829b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(f fVar) {
            n.g(fVar, "shortName");
            return new c(d.f13830e.a(fVar));
        }

        private a() {
        }
    }

    public c(String str) {
        n.g(str, "fqName");
        this.f13828a = new d(str, this);
    }

    public final String a() {
        return this.f13828a.a();
    }

    public final c b(f fVar) {
        n.g(fVar, "name");
        return new c(this.f13828a.b(fVar), this);
    }

    public final boolean c() {
        return this.f13828a.e();
    }

    public final c d() {
        c cVar = this.f13829b;
        if (cVar != null) {
            return cVar;
        }
        if (c()) {
            throw new IllegalStateException("root");
        }
        c cVar2 = new c(this.f13828a.g());
        this.f13829b = cVar2;
        return cVar2;
    }

    public final List e() {
        return this.f13828a.h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && n.c(this.f13828a, ((c) obj).f13828a);
    }

    public final f f() {
        return this.f13828a.j();
    }

    public final f g() {
        return this.f13828a.k();
    }

    public final boolean h(f fVar) {
        n.g(fVar, "segment");
        return this.f13828a.l(fVar);
    }

    public int hashCode() {
        return this.f13828a.hashCode();
    }

    public final d i() {
        return this.f13828a;
    }

    public String toString() {
        return this.f13828a.toString();
    }

    public c(d dVar) {
        n.g(dVar, "fqName");
        this.f13828a = dVar;
    }

    private c(d dVar, c cVar) {
        this.f13828a = dVar;
        this.f13829b = cVar;
    }
}
