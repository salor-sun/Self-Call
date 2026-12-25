package Ab;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Ab.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0647u {
    Hb.u a(Qb.c cVar, boolean z10);

    Set b(Qb.c cVar);

    Hb.g c(a aVar);

    /* JADX INFO: renamed from: Ab.u$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Qb.b f639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Hb.g f641c;

        public a(Qb.b bVar, byte[] bArr, Hb.g gVar) {
            p026bb.n.g(bVar, "classId");
            this.f639a = bVar;
            this.f640b = bArr;
            this.f641c = gVar;
        }

        public final Qb.b a() {
            return this.f639a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p026bb.n.c(this.f639a, aVar.f639a) && p026bb.n.c(this.f640b, aVar.f640b) && p026bb.n.c(this.f641c, aVar.f641c);
        }

        public int hashCode() {
            int iHashCode = this.f639a.hashCode() * 31;
            byte[] bArr = this.f640b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            Hb.g gVar = this.f641c;
            return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f639a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f640b) + ", outerClass=" + this.f641c + ')';
        }

        public /* synthetic */ a(Qb.b bVar, byte[] bArr, Hb.g gVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, (i10 & 2) != 0 ? null : bArr, (i10 & 4) != 0 ? null : gVar);
        }
    }
}
