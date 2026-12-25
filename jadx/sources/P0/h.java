package P0;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class h extends P0.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f12593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f12594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f12596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f12597l;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f12605c - iVar2.f12605c;
        }
    }

    class b implements Comparable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i f12599q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        h f12600r;

        public b(h hVar) {
            this.f12600r = hVar;
        }

        public boolean a(i iVar, float f10) {
            boolean z10 = true;
            if (!this.f12599q.f12603a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f12611i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f12599q.f12611i[i10] = f12;
                    } else {
                        this.f12599q.f12611i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f12599q.f12611i;
                float f13 = fArr[i11] + (iVar.f12611i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f12599q.f12611i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.G(this.f12599q);
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f12599q.f12605c - ((i) obj).f12605c;
        }

        public void f(i iVar) {
            this.f12599q = iVar;
        }

        public final boolean g() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f12599q.f12611i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean h(i iVar) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = iVar.f12611i[i10];
                float f11 = this.f12599q.f12611i[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void j() {
            Arrays.fill(this.f12599q.f12611i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f12599q != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f12599q.f12611i[i10] + " ";
                }
            }
            return str + "] " + this.f12599q;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f12592g = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        this.f12593h = new i[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT];
        this.f12594i = new i[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT];
        this.f12595j = 0;
        this.f12596k = new b(this);
        this.f12597l = cVar;
    }

    private final void F(i iVar) {
        int i10;
        int i11 = this.f12595j + 1;
        i[] iVarArr = this.f12593h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f12593h = iVarArr2;
            this.f12594i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f12593h;
        int i12 = this.f12595j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f12595j = i13;
        if (i13 > 1 && iVarArr3[i12].f12605c > iVar.f12605c) {
            int i14 = 0;
            while (true) {
                i10 = this.f12595j;
                if (i14 >= i10) {
                    break;
                }
                this.f12594i[i14] = this.f12593h[i14];
                i14++;
            }
            Arrays.sort(this.f12594i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f12595j; i15++) {
                this.f12593h[i15] = this.f12594i[i15];
            }
        }
        iVar.f12603a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f12595j) {
            if (this.f12593h[i10] == iVar) {
                while (true) {
                    int i11 = this.f12595j;
                    if (i10 >= i11 - 1) {
                        this.f12595j = i11 - 1;
                        iVar.f12603a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f12593h;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // P0.b
    public void C(P0.b bVar, boolean z10) {
        i iVar = bVar.f12559a;
        if (iVar == null) {
            return;
        }
        P0.b.a aVar = bVar.f12563e;
        int iH = aVar.h();
        for (int i10 = 0; i10 < iH; i10++) {
            i iVarC = aVar.c(i10);
            float fJ = aVar.j(i10);
            this.f12596k.f(iVarC);
            if (this.f12596k.a(iVar, fJ)) {
                F(iVarC);
            }
            this.f12560b += bVar.f12560b * fJ;
        }
        G(iVar);
    }

    @Override // P0.b, P0.d.a
    public void a(i iVar) {
        this.f12596k.f(iVar);
        this.f12596k.j();
        iVar.f12611i[iVar.f12607e] = 1.0f;
        F(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // P0.b, P0.d.a
    public i b(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f12595j; i11++) {
            i iVar = this.f12593h[i11];
            if (!zArr[iVar.f12605c]) {
                this.f12596k.f(iVar);
                if (i10 == -1) {
                    if (this.f12596k.g()) {
                        i10 = i11;
                    }
                } else if (this.f12596k.h(this.f12593h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f12593h[i10];
    }

    @Override // P0.b, P0.d.a
    public void clear() {
        this.f12595j = 0;
        this.f12560b = 0.0f;
    }

    @Override // P0.b
    public String toString() {
        String str = " goal -> (" + this.f12560b + ") : ";
        for (int i10 = 0; i10 < this.f12595j; i10++) {
            this.f12596k.f(this.f12593h[i10]);
            str = str + this.f12596k + " ";
        }
        return str;
    }
}
