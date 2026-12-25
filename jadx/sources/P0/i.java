package P0;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f12602o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12604b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12608f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f12612j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12605c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12606d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12607e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12609g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f12610h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f12611i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f12613k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12614l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12615m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    HashSet f12616n = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f12612j = aVar;
    }

    static void b() {
        f12602o++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f12614l;
            if (i10 >= i11) {
                b[] bVarArr = this.f12613k;
                if (i11 >= bVarArr.length) {
                    this.f12613k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f12613k;
                int i12 = this.f12614l;
                bVarArr2[i12] = bVar;
                this.f12614l = i12 + 1;
                return;
            }
            if (this.f12613k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void c(b bVar) {
        int i10 = this.f12614l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f12613k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f12613k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f12614l--;
                return;
            }
            i11++;
        }
    }

    public void d() {
        this.f12604b = null;
        this.f12612j = a.UNKNOWN;
        this.f12607e = 0;
        this.f12605c = -1;
        this.f12606d = -1;
        this.f12608f = 0.0f;
        this.f12609g = false;
        int i10 = this.f12614l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12613k[i11] = null;
        }
        this.f12614l = 0;
        this.f12615m = 0;
        this.f12603a = false;
        Arrays.fill(this.f12611i, 0.0f);
    }

    public void e(d dVar, float f10) {
        this.f12608f = f10;
        this.f12609g = true;
        int i10 = this.f12614l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12613k[i11].B(dVar, this, false);
        }
        this.f12614l = 0;
    }

    public void f(a aVar, String str) {
        this.f12612j = aVar;
    }

    public final void g(b bVar) {
        int i10 = this.f12614l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12613k[i11].C(bVar, false);
        }
        this.f12614l = 0;
    }

    public String toString() {
        if (this.f12604b != null) {
            return "" + this.f12604b;
        }
        return "" + this.f12605c;
    }
}
