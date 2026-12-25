package p245r5;

import android.graphics.Bitmap;
import p132j4.k;
import p188n4.h;
import p357z5.c;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f42372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f42373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f42376e;

    class a implements h {
        a() {
        }

        @Override // p188n4.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Bitmap bitmap) {
            try {
                g.this.a(bitmap);
            } finally {
                bitmap.recycle();
            }
        }
    }

    public g(int i10, int i11) {
        k.b(Boolean.valueOf(i10 > 0));
        k.b(Boolean.valueOf(i11 > 0));
        this.f42374c = i10;
        this.f42375d = i11;
        this.f42376e = new a();
    }

    public synchronized void a(Bitmap bitmap) {
        int iJ = c.j(bitmap);
        k.c(this.f42372a > 0, "No bitmaps registered.");
        long j10 = iJ;
        k.d(j10 <= this.f42373b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(iJ), Long.valueOf(this.f42373b));
        this.f42373b -= j10;
        this.f42372a--;
    }

    public synchronized int b() {
        return this.f42372a;
    }

    public synchronized int c() {
        return this.f42374c;
    }

    public synchronized int d() {
        return this.f42375d;
    }

    public h e() {
        return this.f42376e;
    }

    public synchronized long f() {
        return this.f42373b;
    }

    public synchronized boolean g(Bitmap bitmap) {
        int iJ = c.j(bitmap);
        int i10 = this.f42372a;
        if (i10 < this.f42374c) {
            long j10 = this.f42373b;
            long j11 = iJ;
            if (j10 + j11 <= this.f42375d) {
                this.f42372a = i10 + 1;
                this.f42373b = j10 + j11;
                return true;
            }
        }
        return false;
    }
}
