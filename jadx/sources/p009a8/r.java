package p009a8;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    static class a implements q, Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private transient Object f19986q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final q f19987r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        volatile transient boolean f19988s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        transient Object f19989t;

        a(q qVar) {
            this.f19987r = (q) l.j(qVar);
        }

        @Override // p009a8.q
        public Object get() {
            if (!this.f19988s) {
                synchronized (this.f19986q) {
                    try {
                        if (!this.f19988s) {
                            Object obj = this.f19987r.get();
                            this.f19989t = obj;
                            this.f19988s = true;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return h.a(this.f19989t);
        }

        public String toString() {
            Object obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (this.f19988s) {
                obj = "<supplier that returned " + this.f19989t + ">";
            } else {
                obj = this.f19987r;
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    static class b implements q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final q f19990t = new q() { // from class: a8.s
            @Override // p009a8.q
            public final Object get() {
                return r.b.a();
            }
        };

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f19991q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private volatile q f19992r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Object f19993s;

        b(q qVar) {
            this.f19992r = (q) l.j(qVar);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // p009a8.q
        public Object get() {
            q qVar = this.f19992r;
            q qVar2 = f19990t;
            if (qVar != qVar2) {
                synchronized (this.f19991q) {
                    try {
                        if (this.f19992r != qVar2) {
                            Object obj = this.f19992r.get();
                            this.f19993s = obj;
                            this.f19992r = qVar2;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return h.a(this.f19993s);
        }

        public String toString() {
            Object obj = this.f19992r;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (obj == f19990t) {
                obj = "<supplier that returned " + this.f19993s + ">";
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static q a(q qVar) {
        if ((qVar instanceof b) || (qVar instanceof a)) {
            return qVar;
        }
        return qVar instanceof Serializable ? new a(qVar) : new b(qVar);
    }
}
