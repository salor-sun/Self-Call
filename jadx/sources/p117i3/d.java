package p117i3;

import Ma.r;
import Qa.e;
import Ra.b;
import java.util.List;
import p061e3.j;
import p229q3.f;
import p229q3.l;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f37619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f37620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f37622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p243r3.f f37623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f37624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f37625g;

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f37626t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f37627u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f37628v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f37630x;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f37628v = obj;
            this.f37630x |= Integer.MIN_VALUE;
            return d.this.h(this);
        }
    }

    public d(f fVar, List list, int i10, f fVar2, p243r3.f fVar3, j jVar, boolean z10) {
        this.f37619a = fVar;
        this.f37620b = list;
        this.f37621c = i10;
        this.f37622d = fVar2;
        this.f37623e = fVar3;
        this.f37624f = jVar;
        this.f37625g = z10;
    }

    private final void c(f fVar, c cVar) {
        if (fVar.c() != this.f37619a.c()) {
            throw new IllegalStateException(("Interceptor '" + cVar + "' cannot modify the request's context.").toString());
        }
        if (fVar.d() == l.f42006a) {
            throw new IllegalStateException(("Interceptor '" + cVar + "' cannot set the request's data to null.").toString());
        }
        if (fVar.y() != this.f37619a.y()) {
            throw new IllegalStateException(("Interceptor '" + cVar + "' cannot modify the request's target.").toString());
        }
        if (fVar.x() == this.f37619a.x()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + cVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    private final d d(int i10, f fVar, p243r3.f fVar2) {
        return new d(this.f37619a, this.f37620b, i10, fVar, fVar2, this.f37624f, this.f37625g);
    }

    static /* synthetic */ d e(d dVar, int i10, f fVar, p243r3.f fVar2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dVar.f37621c;
        }
        if ((i11 & 2) != 0) {
            fVar = dVar.b();
        }
        if ((i11 & 4) != 0) {
            fVar2 = dVar.a();
        }
        return dVar.d(i10, fVar, fVar2);
    }

    @Override // i3.c.a
    public p243r3.f a() {
        return this.f37623e;
    }

    @Override // i3.c.a
    public f b() {
        return this.f37622d;
    }

    public final j f() {
        return this.f37624f;
    }

    public final boolean g() {
        return this.f37625g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(e eVar) {
        a aVar;
        c cVar;
        d dVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f37630x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f37630x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f37628v;
        Object objE = b.e();
        int i11 = aVar.f37630x;
        if (i11 == 0) {
            r.b(obj);
            c cVar2 = (c) this.f37620b.get(this.f37621c);
            d dVarE = e(this, this.f37621c + 1, null, null, 6, null);
            aVar.f37626t = this;
            aVar.f37627u = cVar2;
            aVar.f37630x = 1;
            Object objA = cVar2.a(dVarE, aVar);
            if (objA == objE) {
                return objE;
            }
            cVar = cVar2;
            obj = objA;
            dVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (c) aVar.f37627u;
            dVar = (d) aVar.f37626t;
            r.b(obj);
        }
        p229q3.j jVar = (p229q3.j) obj;
        dVar.c(jVar.b(), cVar);
        return jVar;
    }
}
