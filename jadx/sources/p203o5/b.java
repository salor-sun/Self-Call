package p203o5;

import android.graphics.Bitmap;
import p132j4.k;
import p188n4.a;
import p188n4.h;
import p357z5.c;

/* JADX INFO: loaded from: classes.dex */
public class b extends a implements f {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f40388y = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f40389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile Bitmap f40390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p f40391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f40392w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f40393x;

    protected b(Bitmap bitmap, h hVar, p pVar, int i10, int i11) {
        this.f40390u = (Bitmap) k.g(bitmap);
        this.f40389t = a.a0(this.f40390u, (h) k.g(hVar));
        this.f40391v = pVar;
        this.f40392w = i10;
        this.f40393x = i11;
    }

    private synchronized a T() {
        a aVar;
        aVar = this.f40389t;
        this.f40389t = null;
        this.f40390u = null;
        return aVar;
    }

    private static int U(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    private static int W(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    public static boolean Y() {
        return f40388y;
    }

    @Override // p203o5.f
    public synchronized a A() {
        return a.u(this.f40389t);
    }

    @Override // p203o5.a, p203o5.e
    public p D0() {
        return this.f40391v;
    }

    @Override // p203o5.d
    public Bitmap H0() {
        return this.f40390u;
    }

    @Override // p203o5.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a aVarT = T();
        if (aVarT != null) {
            aVarT.close();
        }
    }

    @Override // p203o5.e, p203o5.m
    public int getHeight() {
        int i10;
        return (this.f40392w % 180 != 0 || (i10 = this.f40393x) == 5 || i10 == 7) ? W(this.f40390u) : U(this.f40390u);
    }

    @Override // p203o5.e, p203o5.m
    public int getWidth() {
        int i10;
        return (this.f40392w % 180 != 0 || (i10 = this.f40393x) == 5 || i10 == 7) ? U(this.f40390u) : W(this.f40390u);
    }

    @Override // p203o5.f
    public int i0() {
        return this.f40393x;
    }

    @Override // p203o5.e
    public synchronized boolean isClosed() {
        return this.f40389t == null;
    }

    @Override // p203o5.e
    public int k() {
        return c.j(this.f40390u);
    }

    @Override // p203o5.f
    public int u0() {
        return this.f40392w;
    }

    protected b(a aVar, p pVar, int i10, int i11) {
        a aVar2 = (a) k.g(aVar.o());
        this.f40389t = aVar2;
        this.f40390u = (Bitmap) aVar2.M();
        this.f40391v = pVar;
        this.f40392w = i10;
        this.f40393x = i11;
    }
}
