package p173m3;

import Qa.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p229q3.o;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f39237a = a.f39239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f39238b = new p187n3.a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f39239a = new a();

        private a() {
        }
    }

    /* JADX INFO: renamed from: m3.b$b, reason: collision with other inner class name */
    public static final class C0516b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f39240a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q f39241b;

        public C0516b(q qVar) {
            this.f39241b = qVar;
        }

        public final o a() {
            return this.f39240a;
        }

        public final q b() {
            return this.f39241b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0516b)) {
                return false;
            }
            C0516b c0516b = (C0516b) obj;
            return n.c(this.f39240a, c0516b.f39240a) && n.c(this.f39241b, c0516b.f39241b);
        }

        public int hashCode() {
            o oVar = this.f39240a;
            int iHashCode = (oVar != null ? oVar.hashCode() : 0) * 31;
            q qVar = this.f39241b;
            return iHashCode + (qVar != null ? qVar.hashCode() : 0);
        }

        public String toString() {
            return "ReadResult(request=" + this.f39240a + ", response=" + this.f39241b + ')';
        }
    }

    Object a(q qVar, o oVar, o oVar2, e eVar);

    Object b(q qVar, o oVar, q qVar2, o oVar2, e eVar);

    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f39242b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f39243c = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f39244a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public c(q qVar) {
            this.f39244a = qVar;
        }

        public final q a() {
            return this.f39244a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && n.c(this.f39244a, ((c) obj).f39244a);
        }

        public int hashCode() {
            q qVar = this.f39244a;
            if (qVar != null) {
                return qVar.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "WriteResult(response=" + this.f39244a + ')';
        }

        private c() {
            this.f39244a = null;
        }
    }
}
