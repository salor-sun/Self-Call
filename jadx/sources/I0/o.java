package I0;

import p001a0.P;
import p001a0.Z;
import p001a0.v0;

/* JADX INFO: loaded from: classes.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7333a = a.f7334a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f7334a = new a();

        private a() {
        }

        public final o a(P p10, float f10) {
            if (p10 == null) {
                return b.f7335b;
            }
            if (p10 instanceof v0) {
                return new I0.b((v0) p10, f10);
            }
            throw new Ma.n();
        }

        public final o b(long j10) {
            return j10 != 16 ? new c(j10, null) : b.f7335b;
        }
    }

    public static final class b implements o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f7335b = new b();

        private b() {
        }

        @Override // I0.o
        public float a() {
            return Float.NaN;
        }

        @Override // I0.o
        public long b() {
            return Z.f19739b.e();
        }

        @Override // I0.o
        public P i() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static float g(o oVar) {
        return ((I0.b) oVar).a();
    }

    float a();

    long b();

    default o d(p012ab.a aVar) {
        return !p026bb.n.c(this, b.f7335b) ? this : (o) aVar.invoke();
    }

    default o f(o oVar) {
        boolean z10 = oVar instanceof I0.b;
        if (z10 && (this instanceof I0.b)) {
            I0.b bVar = (I0.b) oVar;
            return new I0.b(bVar.j(), l.b(bVar.a(), new p012ab.a() { // from class: I0.m
                @Override // p012ab.a
                public final Object invoke() {
                    return Float.valueOf(o.g(this.f7331q));
                }
            }));
        }
        if (!z10 || (this instanceof I0.b)) {
            return (z10 || !(this instanceof I0.b)) ? oVar.d(new p012ab.a() { // from class: I0.n
                @Override // p012ab.a
                public final Object invoke() {
                    return o.e(this.f7332q);
                }
            }) : this;
        }
        return oVar;
    }

    P i();

    /* JADX INFO: Access modifiers changed from: private */
    static o e(o oVar) {
        return oVar;
    }
}
