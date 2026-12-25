package G3;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class j implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f6312k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f6313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f6314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f6316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f6317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f6318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6322j;

    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    j(long j10, k kVar, Set set) {
        this.f6315c = j10;
        this.f6317e = j10;
        this.f6313a = kVar;
        this.f6314b = set;
        this.f6316d = new b();
    }

    private static void f(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    private static Bitmap g(int i10, int i11, Bitmap.Config config) {
        if (config == null) {
            config = f6312k;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Log.v("LruBitmapPool", "Hits=" + this.f6319g + ", misses=" + this.f6320h + ", puts=" + this.f6321i + ", evictions=" + this.f6322j + ", currentSize=" + this.f6318f + ", maxSize=" + this.f6317e + "\nStrategy=" + this.f6313a);
    }

    private void j() {
        q(this.f6317e);
    }

    private static Set k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i10 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i10 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static k l() {
        return new m();
    }

    private synchronized Bitmap m(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapD;
        try {
            f(config);
            bitmapD = this.f6313a.d(i10, i11, config != null ? config : f6312k);
            if (bitmapD == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f6313a.b(i10, i11, config));
                }
                this.f6320h++;
            } else {
                this.f6319g++;
                this.f6318f -= (long) this.f6313a.e(bitmapD);
                this.f6316d.a(bitmapD);
                p(bitmapD);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f6313a.b(i10, i11, config));
            }
            h();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapD;
    }

    private static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j10) {
        while (this.f6318f > j10) {
            try {
                Bitmap bitmapRemoveLast = this.f6313a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        i();
                    }
                    this.f6318f = 0L;
                    return;
                }
                this.f6316d.a(bitmapRemoveLast);
                this.f6318f -= (long) this.f6313a.e(bitmapRemoveLast);
                this.f6322j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f6313a.a(bitmapRemoveLast));
                }
                h();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // G3.d
    public void a(int i10) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i10);
        }
        if (i10 >= 40 || i10 >= 20) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            q(n() / 2);
        }
    }

    @Override // G3.d
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        q(0L);
    }

    @Override // G3.d
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f6313a.e(bitmap) <= this.f6317e && this.f6314b.contains(bitmap.getConfig())) {
                int iE = this.f6313a.e(bitmap);
                this.f6313a.c(bitmap);
                this.f6316d.b(bitmap);
                this.f6321i++;
                this.f6318f += (long) iE;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f6313a.a(bitmap));
                }
                h();
                j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f6313a.a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f6314b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // G3.d
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM = m(i10, i11, config);
        if (bitmapM == null) {
            return g(i10, i11, config);
        }
        bitmapM.eraseColor(0);
        return bitmapM;
    }

    @Override // G3.d
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM = m(i10, i11, config);
        return bitmapM == null ? g(i10, i11, config) : bitmapM;
    }

    public long n() {
        return this.f6317e;
    }

    public j(long j10) {
        this(j10, l(), k());
    }

    private static final class b implements a {
        b() {
        }

        @Override // G3.j.a
        public void a(Bitmap bitmap) {
        }

        @Override // G3.j.a
        public void b(Bitmap bitmap) {
        }
    }
}
