package p245r5;

import android.graphics.Bitmap;
import p174m4.d;

/* JADX INFO: loaded from: classes.dex */
public class t implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final A f42400a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F f42403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42404e;

    public t(int i10, int i11, F f10, d dVar) {
        this.f42401b = i10;
        this.f42402c = i11;
        this.f42403d = f10;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    private Bitmap h(int i10) {
        this.f42403d.d(i10);
        return Bitmap.createBitmap(1, i10, Bitmap.Config.ALPHA_8);
    }

    private synchronized void k(int i10) {
        Bitmap bitmap;
        while (this.f42404e > i10 && (bitmap = (Bitmap) this.f42400a.pop()) != null) {
            int iA = this.f42400a.a(bitmap);
            this.f42404e -= iA;
            this.f42403d.b(iA);
        }
    }

    @Override // p174m4.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public synchronized Bitmap get(int i10) {
        try {
            int i11 = this.f42404e;
            int i12 = this.f42401b;
            if (i11 > i12) {
                k(i12);
            }
            Bitmap bitmap = (Bitmap) this.f42400a.get(i10);
            if (bitmap == null) {
                return h(i10);
            }
            int iA = this.f42400a.a(bitmap);
            this.f42404e -= iA;
            this.f42403d.e(iA);
            return bitmap;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p174m4.f, p188n4.h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        int iA = this.f42400a.a(bitmap);
        if (iA <= this.f42402c) {
            this.f42403d.c(iA);
            this.f42400a.put(bitmap);
            synchronized (this) {
                this.f42404e += iA;
            }
        }
    }
}
