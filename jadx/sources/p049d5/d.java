package p049d5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import p020b5.e;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p020b5.a f34281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f34282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f34283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f34284d;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34285a;

        static {
            int[] iArr = new int[c.values().length];
            f34285a = iArr;
            try {
                iArr[c.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34285a[c.NOT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34285a[c.ABORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34285a[c.SKIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface b {
        void a(int i10, Bitmap bitmap);

        p188n4.a b(int i10);
    }

    private enum c {
        REQUIRED,
        NOT_REQUIRED,
        SKIP,
        ABORT
    }

    public d(p020b5.a aVar, boolean z10, b bVar) {
        this.f34281a = aVar;
        this.f34282b = bVar;
        this.f34284d = z10;
        Paint paint = new Paint();
        this.f34283c = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    private void a(Canvas canvas, p020b5.b bVar) {
        int i10 = bVar.f27054b;
        int i11 = bVar.f27055c;
        canvas.drawRect(i10, i11, i10 + bVar.f27056d, i11 + bVar.f27057e, this.f34283c);
    }

    private c b(int i10) {
        p020b5.b bVarC = this.f34281a.c(i10);
        p020b5.b.EnumC0364b enumC0364b = bVarC.f27059g;
        if (enumC0364b == p020b5.b.EnumC0364b.DISPOSE_DO_NOT) {
            return c.REQUIRED;
        }
        if (enumC0364b == p020b5.b.EnumC0364b.DISPOSE_TO_BACKGROUND) {
            return c(bVarC) ? c.NOT_REQUIRED : c.REQUIRED;
        }
        return enumC0364b == p020b5.b.EnumC0364b.DISPOSE_TO_PREVIOUS ? c.SKIP : c.ABORT;
    }

    private boolean c(p020b5.b bVar) {
        return bVar.f27054b == 0 && bVar.f27055c == 0 && bVar.f27056d == this.f34281a.j() && bVar.f27057e == this.f34281a.h();
    }

    private boolean d(int i10) {
        if (i10 == 0) {
            return true;
        }
        p020b5.b bVarC = this.f34281a.c(i10);
        p020b5.b bVarC2 = this.f34281a.c(i10 - 1);
        if (bVarC.f27058f == b5.b.a.NO_BLEND && c(bVarC)) {
            return true;
        }
        return bVarC2.f27059g == p020b5.b.EnumC0364b.DISPOSE_TO_BACKGROUND && c(bVarC2);
    }

    private void e(Bitmap bitmap) {
        e eVarK = this.f34281a.k();
        if (eVarK == null) {
            return;
        }
        eVarK.c();
    }

    private int f(int i10, Canvas canvas) {
        while (i10 >= 0) {
            int i11 = a.f34285a[b(i10).ordinal()];
            if (i11 == 1) {
                p020b5.b bVarC = this.f34281a.c(i10);
                p188n4.a aVarB = this.f34282b.b(i10);
                if (aVarB != null) {
                    try {
                        canvas.drawBitmap((Bitmap) aVarB.M(), 0.0f, 0.0f, (Paint) null);
                        if (bVarC.f27059g == p020b5.b.EnumC0364b.DISPOSE_TO_BACKGROUND) {
                            a(canvas, bVarC);
                        }
                        return i10 + 1;
                    } finally {
                        if (!this.f34284d) {
                            aVarB.close();
                        }
                    }
                }
                if (d(i10)) {
                    return i10;
                }
                i10--;
            } else {
                if (i11 == 2) {
                    return i10 + 1;
                }
                if (i11 == 3) {
                    return i10;
                }
                i10--;
            }
        }
        return 0;
    }

    public void g(int i10, Bitmap bitmap) {
        this.f34281a.i(i10, new Canvas(bitmap));
    }

    public void h(int i10, Bitmap bitmap) {
        if (this.f34284d) {
            g(i10, bitmap);
            return;
        }
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        for (int iF = !d(i10) ? f(i10 - 1, canvas) : i10; iF < i10; iF++) {
            p020b5.b bVarC = this.f34281a.c(iF);
            p020b5.b.EnumC0364b enumC0364b = bVarC.f27059g;
            if (enumC0364b != p020b5.b.EnumC0364b.DISPOSE_TO_PREVIOUS) {
                if (bVarC.f27058f == b5.b.a.NO_BLEND) {
                    a(canvas, bVarC);
                }
                this.f34281a.e(iF, canvas);
                this.f34282b.a(iF, bitmap);
                if (enumC0364b == p020b5.b.EnumC0364b.DISPOSE_TO_BACKGROUND) {
                    a(canvas, bVarC);
                }
            }
        }
        p020b5.b bVarC2 = this.f34281a.c(i10);
        if (bVarC2.f27058f == b5.b.a.NO_BLEND) {
            a(canvas, bVarC2);
        }
        this.f34281a.e(i10, canvas);
        e(bitmap);
    }
}
