package p337y;

import K0.b;
import K0.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: y.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C3195p implements InterfaceC3194o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ C3190k f45476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f45477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f45478c;

    public /* synthetic */ C3195p(d dVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, j10);
    }

    @Override // p337y.InterfaceC3194o
    public long a() {
        return this.f45478c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3195p)) {
            return false;
        }
        C3195p c3195p = (C3195p) obj;
        return n.c(this.f45477b, c3195p.f45477b) && b.f(this.f45478c, c3195p.f45478c);
    }

    public int hashCode() {
        return (this.f45477b.hashCode() * 31) + b.o(this.f45478c);
    }

    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f45477b + ", constraints=" + ((Object) b.p(this.f45478c)) + ')';
    }

    private C3195p(d dVar, long j10) {
        this.f45476a = C3190k.f45465a;
        this.f45477b = dVar;
        this.f45478c = j10;
    }
}
