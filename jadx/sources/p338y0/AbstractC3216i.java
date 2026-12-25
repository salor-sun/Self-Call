package p338y0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: y0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3216i implements C3206d.a {

    /* JADX INFO: renamed from: y0.i$a */
    public static final class a extends AbstractC3216i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f45619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O0 f45620b;

        public a(String str, O0 o10, InterfaceC3218j interfaceC3218j) {
            super(null);
            this.f45619a = str;
            this.f45620b = o10;
        }

        @Override // p338y0.AbstractC3216i
        public InterfaceC3218j a() {
            return null;
        }

        @Override // p338y0.AbstractC3216i
        public O0 b() {
            return this.f45620b;
        }

        public final String c() {
            return this.f45619a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!n.c(this.f45619a, aVar.f45619a) || !n.c(b(), aVar.b())) {
                return false;
            }
            a();
            aVar.a();
            return n.c(null, null);
        }

        public int hashCode() {
            int iHashCode = this.f45619a.hashCode() * 31;
            O0 o0B = b();
            int iHashCode2 = (iHashCode + (o0B != null ? o0B.hashCode() : 0)) * 31;
            a();
            return iHashCode2;
        }

        public String toString() {
            return "LinkAnnotation.Clickable(tag=" + this.f45619a + ')';
        }
    }

    /* JADX INFO: renamed from: y0.i$b */
    public static final class b extends AbstractC3216i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f45621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O0 f45622b;

        public /* synthetic */ b(String str, O0 o10, InterfaceC3218j interfaceC3218j, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : o10, (i10 & 4) != 0 ? null : interfaceC3218j);
        }

        @Override // p338y0.AbstractC3216i
        public InterfaceC3218j a() {
            return null;
        }

        @Override // p338y0.AbstractC3216i
        public O0 b() {
            return this.f45622b;
        }

        public final String c() {
            return this.f45621a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!n.c(this.f45621a, bVar.f45621a) || !n.c(b(), bVar.b())) {
                return false;
            }
            a();
            bVar.a();
            return n.c(null, null);
        }

        public int hashCode() {
            int iHashCode = this.f45621a.hashCode() * 31;
            O0 o0B = b();
            int iHashCode2 = (iHashCode + (o0B != null ? o0B.hashCode() : 0)) * 31;
            a();
            return iHashCode2;
        }

        public String toString() {
            return "LinkAnnotation.Url(url=" + this.f45621a + ')';
        }

        public b(String str, O0 o10, InterfaceC3218j interfaceC3218j) {
            super(null);
            this.f45621a = str;
            this.f45622b = o10;
        }
    }

    public /* synthetic */ AbstractC3216i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract InterfaceC3218j a();

    public abstract O0 b();

    private AbstractC3216i() {
    }
}
