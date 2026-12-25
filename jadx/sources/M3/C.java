package M3;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class C implements D3.j {
    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public F3.v b(Bitmap bitmap, int i10, int i11, D3.h hVar) {
        return new a(bitmap);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Bitmap bitmap, D3.h hVar) {
        return true;
    }

    private static final class a implements F3.v {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Bitmap f9547q;

        a(Bitmap bitmap) {
            this.f9547q = bitmap;
        }

        @Override // F3.v
        public int a() {
            return Z3.l.i(this.f9547q);
        }

        @Override // F3.v
        public Class b() {
            return Bitmap.class;
        }

        @Override // F3.v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f9547q;
        }

        @Override // F3.v
        public void recycle() {
        }
    }
}
