package P4;

import Ma.D;
import Na.AbstractC1199u;
import Na.N;
import Na.O;
import Na.X;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class g implements j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f12799n = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p091g5.d f12800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L4.c f12801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O4.c f12802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final K4.d f12803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConcurrentHashMap f12806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile int f12807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f12808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h f12809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map f12811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Set f12812m;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p188n4.a f12813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f12814b;

        public a(p188n4.a aVar) {
            n.g(aVar, "bitmapRef");
            this.f12813a = aVar;
        }

        public final p188n4.a a() {
            return this.f12813a;
        }

        public final boolean b() {
            return !this.f12814b && this.f12813a.T();
        }

        public final void c() {
            p188n4.a.E(this.f12813a);
        }

        public final void d(boolean z10) {
            this.f12814b = z10;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public g(p091g5.d dVar, L4.c cVar, O4.c cVar2, K4.d dVar2, int i10) {
        n.g(dVar, "platformBitmapFactory");
        n.g(cVar, "bitmapFrameRenderer");
        n.g(cVar2, "fpsCompressor");
        n.g(dVar2, "animationInformation");
        this.f12800a = dVar;
        this.f12801b = cVar;
        this.f12802c = cVar2;
        this.f12803d = dVar2;
        this.f12804e = i10;
        int iE = p111hb.g.e((k(l()) * i10) / 1000, 1);
        this.f12805f = iE;
        this.f12806g = new ConcurrentHashMap();
        this.f12809j = new h(l().a());
        this.f12810k = -1;
        this.f12811l = O.i();
        this.f12812m = X.d();
        d(k(l()));
        this.f12807h = (int) (iE * 0.5f);
    }

    private final void f(p188n4.a aVar) {
        if (aVar.T()) {
            new Canvas((Bitmap) aVar.M()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
    }

    private final boolean g(int i10, int i11, int i12, int i13) throws IOException {
        int iIntValue;
        p188n4.a aVarA;
        List listD = this.f12809j.d(i10, this.f12805f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (this.f12812m.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList.add(obj);
            }
        }
        Set setY0 = AbstractC1199u.Y0(arrayList);
        Set setKeySet = this.f12806g.keySet();
        n.f(setKeySet, "<get-keys>(...)");
        ArrayDeque arrayDeque = new ArrayDeque(X.h(setKeySet, setY0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (this.f12806g.get(Integer.valueOf(iIntValue2)) == null) {
                int i14 = this.f12810k;
                if (i14 != -1 && !setY0.contains(Integer.valueOf(i14))) {
                    return false;
                }
                Integer num = (Integer) arrayDeque.pollFirst();
                int iIntValue3 = num != null ? num.intValue() : -1;
                a aVar = (a) this.f12806g.get(Integer.valueOf(iIntValue3));
                p188n4.a aVarO = (aVar == null || (aVarA = aVar.a()) == null) ? null : aVarA.o();
                if (aVarO == null) {
                    p188n4.a aVarA2 = this.f12800a.a(i11, i12);
                    n.f(aVarA2, "createBitmap(...)");
                    aVar = new a(aVarA2);
                    aVarO = aVar.a().clone();
                }
                aVar.d(true);
                try {
                    o(aVarO, iIntValue2, i11, i12);
                    D d10 = D.f10906a;
                    Xa.c.a(aVarO, null);
                    this.f12806g.remove(Integer.valueOf(iIntValue3));
                    aVar.d(false);
                    this.f12806g.put(Integer.valueOf(iIntValue2), aVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(aVarO, th);
                        throw th2;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            iIntValue = (int) (this.f12805f * 0.5f);
        } else {
            int size = arrayList.size();
            iIntValue = ((Number) arrayList.get(p111hb.g.m((int) (size * 0.5f), 0, size - 1))).intValue();
        }
        this.f12807h = iIntValue;
        return true;
    }

    static /* synthetic */ boolean h(g gVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return gVar.g(i10, i11, i12, i13);
    }

    private final P4.a i(int i10) {
        P4.a aVar;
        Iterator it = new p111hb.f(0, this.f12809j.b()).iterator();
        do {
            aVar = null;
            if (!it.hasNext()) {
                break;
            }
            int iA = this.f12809j.a(i10 - ((N) it).nextInt());
            a aVar2 = (a) this.f12806g.get(Integer.valueOf(iA));
            if (aVar2 != null) {
                if (!aVar2.b()) {
                    aVar2 = null;
                }
                if (aVar2 != null) {
                    aVar = new P4.a(iA, aVar2.a());
                }
            }
        } while (aVar == null);
        return aVar;
    }

    private final l j(int i10) {
        P4.a aVarI = i(i10);
        if (aVarI == null) {
            return new l(null, l.a.MISSING);
        }
        p188n4.a aVarClone = aVarI.a().clone();
        n.f(aVarClone, "clone(...)");
        this.f12810k = aVarI.b();
        return new l(aVarClone, l.a.NEAREST);
    }

    private final int k(K4.d dVar) {
        return (int) p111hb.g.f(TimeUnit.SECONDS.toMillis(1L) / ((long) (dVar.k() / dVar.a())), 1L);
    }

    private final void m(final int i10, final int i11) {
        if (this.f12808i) {
            return;
        }
        this.f12808i = true;
        O4.b.f12260a.b(new Runnable() { // from class: P4.f
            @Override // java.lang.Runnable
            public final void run() {
                g.n(this.f12796q, i10, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(g gVar, int i10, int i11) {
        n.g(gVar, "this$0");
        while (true) {
            g gVar2 = gVar;
            int i12 = i10;
            int i13 = i11;
            if (h(gVar2, p111hb.g.e(gVar.f12810k, 0), i12, i13, 0, 8, null)) {
                gVar2.f12808i = false;
                return;
            } else {
                gVar = gVar2;
                i10 = i12;
                i11 = i13;
            }
        }
    }

    private final void o(p188n4.a aVar, int i10, int i11, int i12) throws IOException {
        p188n4.a aVarA;
        p188n4.a aVarO;
        P4.a aVarI = i(i10);
        if (aVarI != null && (aVarA = aVarI.a()) != null && (aVarO = aVarA.o()) != null) {
            try {
                int iB = aVarI.b();
                if (iB < i10) {
                    Object objM = aVarO.M();
                    n.f(objM, "get(...)");
                    p(aVar, (Bitmap) objM);
                    Iterator it = new p111hb.f(iB + 1, i10).iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((N) it).nextInt();
                        L4.c cVar = this.f12801b;
                        Object objM2 = aVar.M();
                        n.f(objM2, "get(...)");
                        cVar.a(iNextInt, (Bitmap) objM2);
                    }
                    Xa.c.a(aVarO, null);
                    return;
                }
                D d10 = D.f10906a;
                Xa.c.a(aVarO, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(aVarO, th);
                    throw th2;
                }
            }
        }
        f(aVar);
        Iterator it2 = new p111hb.f(0, i10).iterator();
        while (it2.hasNext()) {
            int iNextInt2 = ((N) it2).nextInt();
            L4.c cVar2 = this.f12801b;
            Object objM3 = aVar.M();
            n.f(objM3, "get(...)");
            cVar2.a(iNextInt2, (Bitmap) objM3);
        }
    }

    private final p188n4.a p(p188n4.a aVar, Bitmap bitmap) {
        if (aVar.T() && !n.c(aVar.M(), bitmap)) {
            Canvas canvas = new Canvas((Bitmap) aVar.M());
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        return aVar;
    }

    @Override // P4.j
    public void a() {
        j.a.a(this);
    }

    @Override // P4.j
    public void b(int i10, int i11, p012ab.a aVar) {
        n.g(aVar, "onAnimationLoaded");
        m(i10, i11);
        aVar.invoke();
    }

    @Override // P4.j
    public l c(int i10, int i11, int i12) {
        Integer num = (Integer) this.f12811l.get(Integer.valueOf(i10));
        if (num == null) {
            return j(i10);
        }
        int iIntValue = num.intValue();
        this.f12810k = iIntValue;
        a aVar = (a) this.f12806g.get(num);
        if (aVar == null || !aVar.b()) {
            aVar = null;
        }
        if (aVar == null) {
            m(i11, i12);
            return j(iIntValue);
        }
        if (this.f12809j.c(this.f12807h, iIntValue, this.f12805f)) {
            m(i11, i12);
        }
        return new l(aVar.a().clone(), l.a.SUCCESS);
    }

    @Override // P4.j
    public void clear() {
        Collection collectionValues = this.f12806g.values();
        n.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a) it.next()).c();
        }
        this.f12806g.clear();
        this.f12810k = -1;
    }

    @Override // P4.j
    public void d(int i10) {
        Map mapA = this.f12802c.a(l().k() * p111hb.g.e(l().b(), 1), l().a(), p111hb.g.i(i10, k(l())));
        this.f12811l = mapA;
        this.f12812m = AbstractC1199u.Y0(mapA.values());
    }

    public K4.d l() {
        return this.f12803d;
    }
}
