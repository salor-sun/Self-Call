package p049d5;

import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p048d4.d;
import p105h5.n;
import p132j4.i;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f34274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f34275b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f34277d = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n.b f34276c = new a();

    class a implements n.b {
        a() {
        }

        @Override // h5.n.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d dVar, boolean z10) {
            c.this.f(dVar, z10);
        }
    }

    static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f34279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f34280b;

        public b(d dVar, int i10) {
            this.f34279a = dVar;
            this.f34280b = i10;
        }

        @Override // p048d4.d
        public String a() {
            return null;
        }

        @Override // p048d4.d
        public boolean b(Uri uri) {
            return this.f34279a.b(uri);
        }

        @Override // p048d4.d
        public boolean c() {
            return false;
        }

        @Override // p048d4.d
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f34280b == bVar.f34280b && this.f34279a.equals(bVar.f34279a)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p048d4.d
        public int hashCode() {
            return (this.f34279a.hashCode() * 1013) + this.f34280b;
        }

        public String toString() {
            return i.b(this).b("imageCacheKey", this.f34279a).a("frameIndex", this.f34280b).toString();
        }
    }

    public c(d dVar, n nVar) {
        this.f34274a = dVar;
        this.f34275b = nVar;
    }

    private b e(int i10) {
        return new b(this.f34274a, i10);
    }

    private synchronized d g() {
        d dVar;
        Iterator it = this.f34277d.iterator();
        if (it.hasNext()) {
            dVar = (d) it.next();
            it.remove();
        } else {
            dVar = null;
        }
        return dVar;
    }

    public p188n4.a a(int i10, p188n4.a aVar) {
        return this.f34275b.d(e(i10), aVar, this.f34276c);
    }

    public boolean b(int i10) {
        return this.f34275b.contains(e(i10));
    }

    public p188n4.a c(int i10) {
        return this.f34275b.get(e(i10));
    }

    public p188n4.a d() {
        p188n4.a aVarE;
        do {
            d dVarG = g();
            if (dVarG == null) {
                return null;
            }
            aVarE = this.f34275b.e(dVarG);
        } while (aVarE == null);
        return aVarE;
    }

    public synchronized void f(d dVar, boolean z10) {
        try {
            if (z10) {
                this.f34277d.add(dVar);
            } else {
                this.f34277d.remove(dVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
