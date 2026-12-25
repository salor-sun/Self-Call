package Pb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f12907b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(null);
            n.g(str, "name");
            n.g(str2, "desc");
            this.f12906a = str;
            this.f12907b = str2;
        }

        @Override // Pb.d
        public String a() {
            return e() + ':' + d();
        }

        public final String b() {
            return this.f12906a;
        }

        public final String c() {
            return this.f12907b;
        }

        public String d() {
            return this.f12907b;
        }

        public String e() {
            return this.f12906a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return n.c(this.f12906a, aVar.f12906a) && n.c(this.f12907b, aVar.f12907b);
        }

        public int hashCode() {
            return (this.f12906a.hashCode() * 31) + this.f12907b.hashCode();
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f12909b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(null);
            n.g(str, "name");
            n.g(str2, "desc");
            this.f12908a = str;
            this.f12909b = str2;
        }

        public static /* synthetic */ b c(b bVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f12908a;
            }
            if ((i10 & 2) != 0) {
                str2 = bVar.f12909b;
            }
            return bVar.b(str, str2);
        }

        @Override // Pb.d
        public String a() {
            return e() + d();
        }

        public final b b(String str, String str2) {
            n.g(str, "name");
            n.g(str2, "desc");
            return new b(str, str2);
        }

        public String d() {
            return this.f12909b;
        }

        public String e() {
            return this.f12908a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return n.c(this.f12908a, bVar.f12908a) && n.c(this.f12909b, bVar.f12909b);
        }

        public int hashCode() {
            return (this.f12908a.hashCode() * 31) + this.f12909b.hashCode();
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String a();

    public final String toString() {
        return a();
    }

    private d() {
    }
}
