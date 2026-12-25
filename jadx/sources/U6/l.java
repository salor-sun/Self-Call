package U6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.github.penfeizhou.animation.io.Reader;

/* JADX INFO: loaded from: classes2.dex */
public class l extends com.github.penfeizhou.animation.decode.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f17401A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f17402B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f17403C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private V6.b f17404D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Paint f17405w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Paint f17406x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f17407y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f17408z;

    public l(S6.b bVar, com.github.penfeizhou.animation.decode.b.j jVar) {
        super(bVar, jVar);
        Paint paint = new Paint();
        this.f17405w = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void O(com.github.penfeizhou.animation.decode.a aVar) {
        Bitmap bitmapI;
        Bitmap bitmapI2;
        int i10;
        if (aVar == null || this.f31218p == null || this.f31218p.width() <= 0 || this.f31218p.height() <= 0 || (bitmapI = I(this.f31218p.width() / this.f31213k, this.f31218p.height() / this.f31213k)) == null) {
            return;
        }
        Canvas canvas = (Canvas) this.f31216n.get(bitmapI);
        if (canvas == null) {
            canvas = new Canvas(bitmapI);
            this.f31216n.put(bitmapI, canvas);
        }
        Canvas canvas2 = canvas;
        this.f31217o.rewind();
        bitmapI.copyPixelsFromBuffer(this.f31217o);
        int i11 = this.f31207e;
        if (i11 != 0) {
            com.github.penfeizhou.animation.decode.a aVar2 = (com.github.penfeizhou.animation.decode.a) this.f31206d.get(i11 - 1);
            if ((aVar2 instanceof d) && ((d) aVar2).f17388d) {
                int i12 = aVar2.frameX;
                int i13 = this.f31213k;
                int i14 = aVar2.frameY;
                canvas2.drawRect((i12 * 2.0f) / i13, (i14 * 2.0f) / i13, ((i12 * 2) + aVar2.frameWidth) / i13, ((i14 * 2) + aVar2.frameHeight) / i13, this.f17405w);
            }
        } else if (this.f17402B) {
            canvas2.drawColor(0, PorterDuff.Mode.SRC);
        } else {
            canvas2.drawColor(this.f17403C, PorterDuff.Mode.SRC);
        }
        int i15 = aVar.frameWidth;
        if (i15 <= 0 || (i10 = aVar.frameHeight) <= 0) {
            bitmapI2 = null;
        } else {
            int i16 = this.f31213k;
            bitmapI2 = I(i15 / i16, i10 / i16);
        }
        Bitmap bitmap = bitmapI2;
        L(aVar.draw(canvas2, this.f17406x, this.f31213k, bitmap, C()));
        L(bitmap);
        this.f31217o.rewind();
        bitmapI.copyPixelsToBuffer(this.f31217o);
        L(bitmapI);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public V6.a A(Reader reader) {
        return new V6.a(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public V6.b C() {
        if (this.f17404D == null) {
            this.f17404D = new V6.b();
        }
        return this.f17404D;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Rect K(V6.a aVar) {
        boolean z10 = false;
        boolean z11 = false;
        for (e eVar : m.b(aVar)) {
            if (eVar instanceof k) {
                k kVar = (k) eVar;
                this.f17408z = kVar.f17399e;
                this.f17401A = kVar.f17400f;
                this.f17402B = kVar.d();
                z11 = true;
            } else if (eVar instanceof b) {
                b bVar = (b) eVar;
                this.f17403C = bVar.f17371d;
                this.f17407y = bVar.f17372e;
                z10 = true;
            } else if (eVar instanceof c) {
                this.f31206d.add(new d(aVar, (c) eVar));
            }
        }
        if (!z10) {
            if (!z11) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(aVar.toInputStream(), null, options);
                this.f17408z = options.outWidth;
                this.f17401A = options.outHeight;
            }
            this.f31206d.add(new h(aVar, this.f17408z, this.f17401A));
            this.f17407y = 1;
        }
        Paint paint = new Paint();
        this.f17406x = paint;
        paint.setAntiAlias(true);
        if (!this.f17402B) {
            this.f17405w.setColor(this.f17403C);
        }
        return new Rect(0, 0, this.f17408z, this.f17401A);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        return this.f17407y;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M() {
    }
}
