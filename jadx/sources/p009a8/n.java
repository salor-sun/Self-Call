package p009a8;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    private static class b implements m, Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f19974q;

        @Override // p009a8.m
        public boolean apply(Object obj) {
            for (int i10 = 0; i10 < this.f19974q.size(); i10++) {
                if (!((m) this.f19974q.get(i10)).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f19974q.equals(((b) obj).f19974q);
            }
            return false;
        }

        public int hashCode() {
            return this.f19974q.hashCode() + 306654252;
        }

        public String toString() {
            return n.d("and", this.f19974q);
        }

        private b(List list) {
            this.f19974q = list;
        }
    }

    public static m b(m mVar, m mVar2) {
        return new b(c((m) l.j(mVar), (m) l.j(mVar2)));
    }

    private static List c(m mVar, m mVar2) {
        return Arrays.asList(mVar, mVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
