package p337y;

import K0.t;
import androidx.compose.ui.layout.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f45489a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v f45490b = a.f45493e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final v f45491c = e.f45496e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final v f45492d = c.f45494e;

    private static final class a extends v {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f45493e = new a();

        private a() {
            super(null);
        }

        @Override // p337y.v
        public int a(int i10, t tVar, m mVar, int i11) {
            return i10 / 2;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final v a(T.d.b bVar) {
            return new d(bVar);
        }

        private b() {
        }
    }

    private static final class c extends v {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f45494e = new c();

        private c() {
            super(null);
        }

        @Override // p337y.v
        public int a(int i10, t tVar, m mVar, int i11) {
            if (tVar == t.Ltr) {
                return i10;
            }
            return 0;
        }
    }

    private static final class d extends v {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final T.d.b f45495e;

        public d(T.d.b bVar) {
            super(null);
            this.f45495e = bVar;
        }

        @Override // p337y.v
        public int a(int i10, t tVar, m mVar, int i11) {
            return this.f45495e.a(0, i10, tVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && n.c(this.f45495e, ((d) obj).f45495e);
        }

        public int hashCode() {
            return this.f45495e.hashCode();
        }

        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.f45495e + ')';
        }
    }

    private static final class e extends v {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f45496e = new e();

        private e() {
            super(null);
        }

        @Override // p337y.v
        public int a(int i10, t tVar, m mVar, int i11) {
            if (tVar == t.Ltr) {
                return 0;
            }
            return i10;
        }
    }

    public /* synthetic */ v(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int a(int i10, t tVar, m mVar, int i11);

    public Integer b(m mVar) {
        return null;
    }

    public boolean c() {
        return false;
    }

    private v() {
    }
}
