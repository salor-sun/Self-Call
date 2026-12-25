package p079f7;

import Y6.h;
import Y6.i;
import Y6.o;
import Z6.e;
import Z6.f;
import Z6.g;
import Z6.m;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p022b7.c;
import p093g7.AbstractC2427k;
import p093g7.InterfaceC2419c;
import p093g7.InterfaceC2420d;
import p107h7.b;
import p121i7.a;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f35554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f35555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2420d f35556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f35557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f35558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f35559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f35560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f35561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC2419c f35562i;

    public r(Context context, e eVar, InterfaceC2420d interfaceC2420d, x xVar, Executor executor, b bVar, a aVar, a aVar2, InterfaceC2419c interfaceC2419c) {
        this.f35554a = context;
        this.f35555b = eVar;
        this.f35556c = interfaceC2420d;
        this.f35557d = xVar;
        this.f35558e = executor;
        this.f35559f = bVar;
        this.f35560g = aVar;
        this.f35561h = aVar2;
        this.f35562i = interfaceC2419c;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, o oVar, long j10) {
        rVar.f35556c.f0(iterable);
        rVar.f35556c.w(oVar, rVar.f35560g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.f35562i.b();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.f35556c.t(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, o oVar, int i10) {
        rVar.f35557d.a(oVar, i10 + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, o oVar, long j10) {
        rVar.f35556c.w(oVar, rVar.f35560g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            rVar.f35562i.a(((Integer) entry.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final o oVar, final int i10, Runnable runnable) {
        rVar.getClass();
        try {
            b bVar = rVar.f35559f;
            final InterfaceC2420d interfaceC2420d = rVar.f35556c;
            Objects.requireNonNull(interfaceC2420d);
            bVar.e(new b.a() { // from class: f7.i
                @Override // h7.b.a
                public final Object a() {
                    return Integer.valueOf(interfaceC2420d.d());
                }
            });
            if (rVar.k()) {
                rVar.l(oVar, i10);
            } else {
                rVar.f35559f.e(new b.a() { // from class: f7.j
                    @Override // h7.b.a
                    public final Object a() {
                        return r.f(this.f35535a, oVar, i10);
                    }
                });
            }
        } catch (p107h7.a unused) {
            rVar.f35557d.a(oVar, i10 + 1);
        } finally {
            runnable.run();
        }
    }

    public i j(m mVar) {
        b bVar = this.f35559f;
        final InterfaceC2419c interfaceC2419c = this.f35562i;
        Objects.requireNonNull(interfaceC2419c);
        return mVar.a(i.a().i(this.f35560g.a()).k(this.f35561h.a()).j("GDT_CLIENT_METRICS").h(new h(W6.b.b("proto"), ((p022b7.a) bVar.e(new b.a() { // from class: f7.h
            @Override // h7.b.a
            public final Object a() {
                return interfaceC2419c.j();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f35554a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public g l(final o oVar, int i10) {
        g gVarB;
        m mVarA = this.f35555b.a(oVar.b());
        g gVarE = g.e(0L);
        final long j10 = 0;
        while (((Boolean) this.f35559f.e(new b.a() { // from class: f7.k
            @Override // h7.b.a
            public final Object a() {
                return Boolean.valueOf(this.f35538a.f35556c.O0(oVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f35559f.e(new b.a() { // from class: f7.l
                @Override // h7.b.a
                public final Object a() {
                    return this.f35540a.f35556c.q0(oVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVarA == null) {
                p036c7.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                gVarB = g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC2427k) it.next()).b());
                }
                if (oVar.e()) {
                    arrayList.add(j(mVarA));
                }
                gVarB = mVarA.b(f.a().b(arrayList).c(oVar.c()).a());
            }
            gVarE = gVarB;
            if (gVarE.c() == g.a.TRANSIENT_ERROR) {
                final o oVar2 = oVar;
                this.f35559f.e(new b.a() { // from class: f7.m
                    @Override // h7.b.a
                    public final Object a() {
                        return r.b(this.f35542a, iterable, oVar2, j10);
                    }
                });
                this.f35557d.b(oVar2, i10 + 1, true);
                return gVarE;
            }
            o oVar3 = oVar;
            this.f35559f.e(new b.a() { // from class: f7.n
                @Override // h7.b.a
                public final Object a() {
                    return r.e(this.f35546a, iterable);
                }
            });
            if (gVarE.c() == g.a.OK) {
                long jMax = Math.max(j10, gVarE.b());
                if (oVar3.e()) {
                    this.f35559f.e(new b.a() { // from class: f7.o
                        @Override // h7.b.a
                        public final Object a() {
                            return r.c(this.f35548a);
                        }
                    });
                }
                j10 = jMax;
            } else if (gVarE.c() == g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((AbstractC2427k) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                this.f35559f.e(new b.a() { // from class: f7.p
                    @Override // h7.b.a
                    public final Object a() {
                        return r.h(this.f35549a, map);
                    }
                });
            }
            oVar = oVar3;
        }
        final o oVar4 = oVar;
        this.f35559f.e(new b.a() { // from class: f7.q
            @Override // h7.b.a
            public final Object a() {
                return r.g(this.f35551a, oVar4, j10);
            }
        });
        return gVarE;
    }

    public void m(final o oVar, final int i10, final Runnable runnable) {
        this.f35558e.execute(new Runnable() { // from class: f7.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.f35529q, oVar, i10, runnable);
            }
        });
    }
}
