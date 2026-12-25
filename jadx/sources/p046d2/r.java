package p046d2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator f34184h = new Comparator() { // from class: d2.p
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return r.b((r.b) obj, (r.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator f34185i = new Comparator() { // from class: d2.q
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((r.b) obj).f34195c, ((r.b) obj2).f34195c);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34186a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f34190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f34191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f34192g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f34188c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f34187b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f34189d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f34194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f34195c;

        private b() {
        }
    }

    public r(int i10) {
        this.f34186a = i10;
    }

    public static /* synthetic */ int b(b bVar, b bVar2) {
        return bVar.f34193a - bVar2.f34193a;
    }

    private void d() {
        if (this.f34189d != 1) {
            Collections.sort(this.f34187b, f34184h);
            this.f34189d = 1;
        }
    }

    private void e() {
        if (this.f34189d != 0) {
            Collections.sort(this.f34187b, f34185i);
            this.f34189d = 0;
        }
    }

    public void c(int i10, float f10) {
        b bVar;
        d();
        int i11 = this.f34192g;
        if (i11 > 0) {
            b[] bVarArr = this.f34188c;
            int i12 = i11 - 1;
            this.f34192g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f34190e;
        this.f34190e = i13 + 1;
        bVar.f34193a = i13;
        bVar.f34194b = i10;
        bVar.f34195c = f10;
        this.f34187b.add(bVar);
        this.f34191f += i10;
        while (true) {
            int i14 = this.f34191f;
            int i15 = this.f34186a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = (b) this.f34187b.get(0);
            int i17 = bVar2.f34194b;
            if (i17 <= i16) {
                this.f34191f -= i17;
                this.f34187b.remove(0);
                int i18 = this.f34192g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f34188c;
                    this.f34192g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f34194b = i17 - i16;
                this.f34191f -= i16;
            }
        }
    }

    public float f(float f10) {
        e();
        float f11 = f10 * this.f34191f;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f34187b.size(); i11++) {
            b bVar = (b) this.f34187b.get(i11);
            i10 += bVar.f34194b;
            if (i10 >= f11) {
                return bVar.f34195c;
            }
        }
        if (this.f34187b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.f34187b;
        return ((b) arrayList.get(arrayList.size() - 1)).f34195c;
    }

    public void g() {
        this.f34187b.clear();
        this.f34189d = -1;
        this.f34190e = 0;
        this.f34191f = 0;
    }
}
