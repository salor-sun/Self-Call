package T1;

import D1.C0739v;
import D1.I;
import D1.J;
import G1.AbstractC0879a;
import G1.Y;
import I1.AbstractC0928c;
import K1.f;
import K1.h;
import android.content.Context;
import android.graphics.Point;
import androidx.media3.exoplayer.O0;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements T1.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Context f16628o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f16629p;

    /* JADX INFO: renamed from: T1.a$a, reason: collision with other inner class name */
    class C0241a extends d {
        C0241a() {
        }

        @Override // K1.g
        public void x() {
            a.this.u(this);
        }
    }

    public interface b {
    }

    public static final class c implements T1.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f16631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16632b;

        public c(Context context) {
            this(context, null);
        }

        @Override // T1.b.a
        public int b(C0739v c0739v) {
            String str = c0739v.f3357o;
            if (str == null || !I.q(str)) {
                return O0.t(0);
            }
            return Y.I0(c0739v.f3357o) ? O0.t(4) : O0.t(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // T1.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this.f16631a, null, this.f16632b, 0 == true ? 1 : 0);
        }

        private c(Context context, b bVar) {
            this.f16631a = context;
            this.f16632b = -1;
        }
    }

    /* synthetic */ a(Context context, b bVar, int i10, C0241a c0241a) {
        this(context, bVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // K1.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public T1.c l(Throwable th) {
        return new T1.c("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // K1.h
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public T1.c m(f fVar, d dVar, boolean z10) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(fVar.f8131t);
        AbstractC0879a.g(byteBuffer.hasArray());
        AbstractC0879a.a(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.f16629p;
            if (iMax == -1) {
                Context context = this.f16628o;
                if (context != null) {
                    Point pointZ = Y.Z(context);
                    int i10 = pointZ.x;
                    int i11 = pointZ.y;
                    C0739v c0739v = fVar.f8129r;
                    if (c0739v != null) {
                        int i12 = c0739v.f3339N;
                        if (i12 != -1) {
                            i10 *= i12;
                        }
                        int i13 = c0739v.f3340O;
                        if (i13 != -1) {
                            i11 *= i13;
                        }
                    }
                    iMax = (Math.max(i10, i11) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            dVar.f16633u = AbstractC0928c.a(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            dVar.f8139r = fVar.f8133v;
            return null;
        } catch (J e10) {
            return new T1.c("Could not decode image data with BitmapFactory.", e10);
        } catch (IOException e11) {
            return new T1.c(e11);
        }
    }

    @Override // K1.h, K1.d
    public /* bridge */ /* synthetic */ d b() {
        return (d) super.b();
    }

    @Override // K1.h
    protected f j() {
        return new f(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // K1.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public d k() {
        return new C0241a();
    }

    private a(Context context, b bVar, int i10) {
        super(new f[1], new d[1]);
        this.f16628o = context;
        this.f16629p = i10;
    }
}
