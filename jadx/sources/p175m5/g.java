package p175m5;

import java.util.Collections;
import java.util.List;
import p132j4.k;
import p203o5.o;
import p203o5.p;

/* JADX INFO: loaded from: classes.dex */
public class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f39340a;

    private static class a implements b {
        @Override // m5.g.b
        public List a() {
            return Collections.EMPTY_LIST;
        }

        @Override // m5.g.b
        public int b() {
            return 0;
        }

        private a() {
        }
    }

    public interface b {
        List a();

        int b();
    }

    public g() {
        this(new a());
    }

    @Override // p175m5.e
    public int a(int i10) {
        List listA = this.f39340a.a();
        if (listA == null || listA.isEmpty()) {
            return i10 + 1;
        }
        for (int i11 = 0; i11 < listA.size(); i11++) {
            if (((Integer) listA.get(i11)).intValue() > i10) {
                return ((Integer) listA.get(i11)).intValue();
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override // p175m5.e
    public p b(int i10) {
        return o.d(i10, i10 >= this.f39340a.b(), false);
    }

    @Override // p175m5.e
    public boolean c() {
        return true;
    }

    public g(b bVar) {
        this.f39340a = (b) k.g(bVar);
    }
}
