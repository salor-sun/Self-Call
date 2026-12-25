package N2;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11399f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11401h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f11408o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11394a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11395b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f11396c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11397d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11398e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11400g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11402i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11403j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11404k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11405l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11406m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11407n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11409p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11410q = false;

    private static int B(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    public c A(boolean z10) {
        this.f11404k = z10 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f11402i) {
            return this.f11401h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f11410q;
    }

    public int c() {
        if (this.f11400g) {
            return this.f11399f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String d() {
        return this.f11398e;
    }

    public float e() {
        return this.f11408o;
    }

    public int f() {
        return this.f11407n;
    }

    public int g() {
        return this.f11409p;
    }

    public int h(String str, String str2, Set set, String str3) {
        if (this.f11394a.isEmpty() && this.f11395b.isEmpty() && this.f11396c.isEmpty() && this.f11397d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iB = B(B(B(0, this.f11394a, str, 1073741824), this.f11395b, str2, 2), this.f11397d, str3, 4);
        if (iB == -1 || !set.containsAll(this.f11396c)) {
            return 0;
        }
        return iB + (this.f11396c.size() * 4);
    }

    public int i() {
        int i10 = this.f11405l;
        if (i10 == -1 && this.f11406m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f11406m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f11402i;
    }

    public boolean k() {
        return this.f11400g;
    }

    public boolean l() {
        return this.f11403j == 1;
    }

    public boolean m() {
        return this.f11404k == 1;
    }

    public c n(int i10) {
        this.f11401h = i10;
        this.f11402i = true;
        return this;
    }

    public c o(boolean z10) {
        this.f11405l = z10 ? 1 : 0;
        return this;
    }

    public c p(boolean z10) {
        this.f11410q = z10;
        return this;
    }

    public c q(int i10) {
        this.f11399f = i10;
        this.f11400g = true;
        return this;
    }

    public c r(String str) {
        this.f11398e = str == null ? null : p009a8.b.e(str);
        return this;
    }

    public c s(float f10) {
        this.f11408o = f10;
        return this;
    }

    public c t(int i10) {
        this.f11407n = i10;
        return this;
    }

    public c u(boolean z10) {
        this.f11406m = z10 ? 1 : 0;
        return this;
    }

    public c v(int i10) {
        this.f11409p = i10;
        return this;
    }

    public void w(String[] strArr) {
        this.f11396c = new HashSet(Arrays.asList(strArr));
    }

    public void x(String str) {
        this.f11394a = str;
    }

    public void y(String str) {
        this.f11395b = str;
    }

    public void z(String str) {
        this.f11397d = str;
    }
}
