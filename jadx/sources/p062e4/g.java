package p062e4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p048d4.e;
import p048d4.j;
import p132j4.k;
import p230q4.d;

/* JADX INFO: loaded from: classes.dex */
public class g implements k, p090g4.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Class f34537r = g.class;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f34538s = TimeUnit.HOURS.toMillis(2);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f34539t = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CountDownLatch f34542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f34543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p048d4.c f34544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Set f34545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f34546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f34547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p202o4.a f34548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f34549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j f34550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p048d4.a f34551l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f34552m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b f34553n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p230q4.a f34554o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f34555p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f34556q;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (g.this.f34555p) {
                g.this.o();
            }
            g.this.f34556q = true;
            g.this.f34542c.countDown();
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f34558a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f34559b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f34560c = -1;

        b() {
        }

        public synchronized long a() {
            return this.f34560c;
        }

        public synchronized long b() {
            return this.f34559b;
        }

        public synchronized void c(long j10, long j11) {
            if (this.f34558a) {
                this.f34559b += j10;
                this.f34560c += j11;
            }
        }

        public synchronized boolean d() {
            return this.f34558a;
        }

        public synchronized void e() {
            this.f34558a = false;
            this.f34560c = -1L;
            this.f34559b = -1L;
        }

        public synchronized void f(long j10, long j11) {
            this.f34560c = j11;
            this.f34559b = j10;
            this.f34558a = true;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f34561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f34562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f34563c;

        public c(long j10, long j11, long j12) {
            this.f34561a = j10;
            this.f34562b = j11;
            this.f34563c = j12;
        }
    }

    public g(f fVar, j jVar, c cVar, p048d4.c cVar2, p048d4.a aVar, p090g4.b bVar, Executor executor, boolean z10) {
        this.f34540a = cVar.f34562b;
        long j10 = cVar.f34563c;
        this.f34541b = j10;
        this.f34543d = j10;
        this.f34548i = p202o4.a.d();
        this.f34549j = fVar;
        this.f34550k = jVar;
        this.f34546g = -1L;
        this.f34544e = cVar2;
        this.f34547h = cVar.f34561a;
        this.f34551l = aVar;
        this.f34553n = new b();
        this.f34554o = d.a();
        this.f34552m = z10;
        this.f34545f = new HashSet();
        if (bVar != null) {
            bVar.a(this);
        }
        if (!z10) {
            this.f34542c = new CountDownLatch(0);
        } else {
            this.f34542c = new CountDownLatch(1);
            executor.execute(new a());
        }
    }

    private p033c4.a k(f.b bVar, p048d4.d dVar, String str) {
        p033c4.a aVarE;
        synchronized (this.f34555p) {
            aVarE = bVar.e(dVar);
            this.f34545f.add(str);
            this.f34553n.c(aVarE.size(), 1L);
        }
        return aVarE;
    }

    private void l(long j10, d4.c.a aVar) throws IOException {
        try {
            Collection<f.a> collectionM = m(this.f34549j.D());
            long jB = this.f34553n.b();
            long j11 = jB - j10;
            int i10 = 0;
            long j12 = 0;
            for (f.a aVar2 : collectionM) {
                if (j12 > j11) {
                    break;
                }
                long jB2 = this.f34549j.B(aVar2);
                this.f34545f.remove(aVar2.getId());
                if (jB2 > 0) {
                    i10++;
                    j12 += jB2;
                    l lVarE = l.a().j(aVar2.getId()).g(aVar).i(jB2).f(jB - j12).e(j10);
                    p048d4.c cVar = this.f34544e;
                    if (cVar != null) {
                        cVar.f(lVarE);
                    }
                    lVarE.b();
                }
            }
            this.f34553n.c(-j12, -i10);
            this.f34549j.x();
        } catch (IOException e10) {
            this.f34551l.a(p048d4.a.EnumC0449a.EVICTION, f34537r, "evictAboveSize: " + e10.getMessage(), e10);
            throw e10;
        }
    }

    private Collection m(Collection collection) {
        long jNow = this.f34554o.now() + f34538s;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            f.a aVar = (f.a) it.next();
            if (aVar.b() > jNow) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        Collections.sort(arrayList2, this.f34550k.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private void n() {
        synchronized (this.f34555p) {
            try {
                boolean zO = o();
                r();
                long jB = this.f34553n.b();
                if (jB > this.f34543d && !zO) {
                    this.f34553n.e();
                    o();
                }
                long j10 = this.f34543d;
                if (jB > j10) {
                    l((j10 * 9) / 10, d4.c.a.CACHE_FULL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o() {
        long jNow = this.f34554o.now();
        if (this.f34553n.d()) {
            long j10 = this.f34546g;
            if (j10 != -1 && jNow - j10 <= f34539t) {
                return false;
            }
        }
        return p();
    }

    private boolean p() {
        boolean z10;
        long j10;
        long jNow = this.f34554o.now();
        long j11 = f34538s + jNow;
        Set hashSet = (this.f34552m && this.f34545f.isEmpty()) ? this.f34545f : this.f34552m ? new HashSet() : null;
        try {
            long jA = 0;
            long jMax = -1;
            int iA = 0;
            boolean z11 = false;
            int i10 = 0;
            int i11 = 0;
            z10 = false;
            for (f.a aVar : this.f34549j.D()) {
                try {
                    i10++;
                    jA += aVar.a();
                    if (aVar.b() > j11) {
                        i11++;
                        iA = (int) (((long) iA) + aVar.a());
                        j10 = j11;
                        jMax = Math.max(aVar.b() - jNow, jMax);
                        z11 = true;
                    } else {
                        j10 = j11;
                        if (this.f34552m) {
                            k.g(hashSet);
                            hashSet.add(aVar.getId());
                        }
                    }
                    j11 = j10;
                } catch (IOException e10) {
                    e = e10;
                    this.f34551l.a(p048d4.a.EnumC0449a.GENERIC_IO, f34537r, "calcFileCacheSize: " + e.getMessage(), e);
                    return z10;
                }
            }
            if (z11) {
                this.f34551l.a(p048d4.a.EnumC0449a.READ_INVALID_ENTRY, f34537r, "Future timestamp found in " + i11 + " files , with a total size of " + iA + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j12 = i10;
            if (this.f34553n.a() != j12 || this.f34553n.b() != jA) {
                if (this.f34552m && this.f34545f != hashSet) {
                    k.g(hashSet);
                    this.f34545f.clear();
                    this.f34545f.addAll(hashSet);
                }
                this.f34553n.f(jA, j12);
            }
            this.f34546g = jNow;
            return true;
        } catch (IOException e11) {
            e = e11;
            z10 = false;
        }
    }

    private f.b q(String str, p048d4.d dVar) {
        n();
        return this.f34549j.z(str, dVar);
    }

    private void r() {
        if (this.f34548i.f(this.f34549j.v() ? p202o4.a.EnumC0540a.EXTERNAL : p202o4.a.EnumC0540a.INTERNAL, this.f34541b - this.f34553n.b())) {
            this.f34543d = this.f34540a;
        } else {
            this.f34543d = this.f34541b;
        }
    }

    @Override // p062e4.k
    public p033c4.a a(p048d4.d dVar, j jVar) {
        String strA;
        l lVarD = l.a().d(dVar);
        p048d4.c cVar = this.f34544e;
        if (cVar != null) {
            cVar.b(lVarD);
        }
        synchronized (this.f34555p) {
            strA = e.a(dVar);
        }
        lVarD.j(strA);
        try {
            try {
                f.b bVarQ = q(strA, dVar);
                try {
                    bVarQ.f(jVar, dVar);
                    p033c4.a aVarK = k(bVarQ, dVar, strA);
                    lVarD.i(aVarK.size()).f(this.f34553n.b());
                    p048d4.c cVar2 = this.f34544e;
                    if (cVar2 != null) {
                        cVar2.g(lVarD);
                    }
                    if (!bVarQ.d()) {
                        p146k4.a.i(f34537r, "Failed to delete temp file");
                    }
                    lVarD.b();
                    return aVarK;
                } catch (Throwable th) {
                    if (!bVarQ.d()) {
                        p146k4.a.i(f34537r, "Failed to delete temp file");
                    }
                    throw th;
                }
            } catch (IOException e10) {
                lVarD.h(e10);
                p048d4.c cVar3 = this.f34544e;
                if (cVar3 != null) {
                    cVar3.d(lVarD);
                }
                p146k4.a.j(f34537r, "Failed inserting a file into the cache", e10);
                throw e10;
            }
        } catch (Throwable th2) {
            lVarD.b();
            throw th2;
        }
    }

    @Override // p062e4.k
    public p033c4.a b(p048d4.d dVar) {
        p033c4.a aVarC;
        l lVarD = l.a().d(dVar);
        try {
            try {
                synchronized (this.f34555p) {
                    try {
                        List listB = e.b(dVar);
                        String str = null;
                        aVarC = null;
                        for (int i10 = 0; i10 < listB.size(); i10++) {
                            str = (String) listB.get(i10);
                            lVarD.j(str);
                            aVarC = this.f34549j.C(str, dVar);
                            if (aVarC != null) {
                                break;
                            }
                        }
                        if (aVarC == null) {
                            p048d4.c cVar = this.f34544e;
                            if (cVar != null) {
                                cVar.h(lVarD);
                            }
                            this.f34545f.remove(str);
                        } else {
                            k.g(str);
                            p048d4.c cVar2 = this.f34544e;
                            if (cVar2 != null) {
                                cVar2.c(lVarD);
                            }
                            this.f34545f.add(str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                lVarD.b();
                return aVarC;
            } catch (IOException e10) {
                this.f34551l.a(p048d4.a.EnumC0449a.GENERIC_IO, f34537r, "getResource", e10);
                lVarD.h(e10);
                p048d4.c cVar3 = this.f34544e;
                if (cVar3 != null) {
                    cVar3.a(lVarD);
                }
                lVarD.b();
                return null;
            }
        } catch (Throwable th2) {
            lVarD.b();
            throw th2;
        }
    }

    @Override // p062e4.k
    public boolean c(p048d4.d dVar) {
        synchronized (this.f34555p) {
            try {
                List listB = e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    if (this.f34545f.contains((String) listB.get(i10))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p062e4.k
    public void d(p048d4.d dVar) {
        synchronized (this.f34555p) {
            try {
                List listB = e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    String str = (String) listB.get(i10);
                    this.f34549j.remove(str);
                    this.f34545f.remove(str);
                }
            } catch (IOException e10) {
                this.f34551l.a(p048d4.a.EnumC0449a.DELETE_FILE, f34537r, "delete: " + e10.getMessage(), e10);
            }
        }
    }

    @Override // p062e4.k
    public boolean e(p048d4.d dVar) throws Throwable {
        String str;
        IOException e10;
        String str2 = null;
        try {
            try {
                synchronized (this.f34555p) {
                    try {
                        List listB = e.b(dVar);
                        int i10 = 0;
                        while (i10 < listB.size()) {
                            String str3 = (String) listB.get(i10);
                            if (this.f34549j.y(str3, dVar)) {
                                this.f34545f.add(str3);
                                return true;
                            }
                            i10++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th) {
                        str = str2;
                        th = th;
                        try {
                            throw th;
                        } catch (IOException e11) {
                            e10 = e11;
                            l lVarH = l.a().d(dVar).j(str).h(e10);
                            p048d4.c cVar = this.f34544e;
                            if (cVar != null) {
                                cVar.a(lVarH);
                            }
                            lVarH.b();
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            str = null;
            e10 = e12;
        }
    }

    @Override // p062e4.k
    public boolean f(p048d4.d dVar) {
        synchronized (this.f34555p) {
            if (c(dVar)) {
                return true;
            }
            try {
                List listB = e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    String str = (String) listB.get(i10);
                    if (this.f34549j.A(str, dVar)) {
                        this.f34545f.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // p062e4.k
    public void w() {
        synchronized (this.f34555p) {
            try {
                this.f34549j.w();
                this.f34545f.clear();
                p048d4.c cVar = this.f34544e;
                if (cVar != null) {
                    cVar.e();
                }
            } catch (IOException | NullPointerException e10) {
                this.f34551l.a(p048d4.a.EnumC0449a.EVICTION, f34537r, "clearAll: " + e10.getMessage(), e10);
            }
            this.f34553n.e();
        }
    }
}
