package I6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import com.github.penfeizhou.animation.io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.github.penfeizhou.animation.decode.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f7561A = "b";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private J6.b f7562w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f7563x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Paint f7564y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C0109b f7565z;

    /* JADX INFO: renamed from: I6.b$b, reason: collision with other inner class name */
    private static class C0109b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        byte f7566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Rect f7567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ByteBuffer f7568c;

        private C0109b() {
            this.f7567b = new Rect();
        }
    }

    public b(S6.b bVar, com.github.penfeizhou.animation.decode.b.j jVar) {
        super(bVar, jVar);
        Paint paint = new Paint();
        this.f7564y = paint;
        this.f7565z = new C0109b();
        paint.setAntiAlias(true);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void M() {
        this.f7565z.f7568c = null;
        this.f7562w = null;
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected void O(com.github.penfeizhou.animation.decode.a aVar) {
        if (aVar == null || this.f31218p == null) {
            return;
        }
        try {
            Bitmap bitmapI = I(this.f31218p.width() / this.f31213k, this.f31218p.height() / this.f31213k);
            Canvas canvas = (Canvas) this.f31216n.get(bitmapI);
            if (canvas == null) {
                canvas = new Canvas(bitmapI);
                this.f31216n.put(bitmapI, canvas);
            }
            Canvas canvas2 = canvas;
            if (aVar instanceof c) {
                this.f31217o.rewind();
                bitmapI.copyPixelsFromBuffer(this.f31217o);
                if (this.f31207e == 0) {
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                } else {
                    canvas2.save();
                    canvas2.clipRect(this.f7565z.f7567b);
                    C0109b c0109b = this.f7565z;
                    byte b10 = c0109b.f7566a;
                    if (b10 == 1) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else if (b10 == 2) {
                        c0109b.f7568c.rewind();
                        bitmapI.copyPixelsFromBuffer(this.f7565z.f7568c);
                    }
                    canvas2.restore();
                }
                if (((c) aVar).f7573b == 2) {
                    C0109b c0109b2 = this.f7565z;
                    if (c0109b2.f7566a != 2) {
                        c0109b2.f7568c.rewind();
                        bitmapI.copyPixelsToBuffer(this.f7565z.f7568c);
                    }
                }
                this.f7565z.f7566a = ((c) aVar).f7573b;
                canvas2.save();
                if (((c) aVar).f7572a == 0) {
                    int i10 = aVar.frameX;
                    int i11 = this.f31213k;
                    int i12 = aVar.frameY;
                    canvas2.clipRect(i10 / i11, i12 / i11, (i10 + aVar.frameWidth) / i11, (i12 + aVar.frameHeight) / i11);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                }
                Rect rect = this.f7565z.f7567b;
                int i13 = aVar.frameX;
                int i14 = this.f31213k;
                int i15 = aVar.frameY;
                rect.set(i13 / i14, i15 / i14, (i13 + aVar.frameWidth) / i14, (i15 + aVar.frameHeight) / i14);
                canvas2.restore();
            }
            Bitmap bitmapI2 = I(aVar.frameWidth, aVar.frameHeight);
            L(aVar.draw(canvas2, this.f7564y, this.f31213k, bitmapI2, C()));
            L(bitmapI2);
            this.f31217o.rewind();
            bitmapI.copyPixelsToBuffer(this.f31217o);
            L(bitmapI);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public J6.a A(Reader reader) {
        return new J6.a(reader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public J6.b C() {
        if (this.f7562w == null) {
            this.f7562w = new J6.b();
        }
        return this.f7562w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.penfeizhou.animation.decode.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Rect K(J6.a aVar) throws d.a {
        List<e> listB = d.b(aVar);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        c cVar = null;
        boolean z10 = false;
        int i10 = 0;
        int i11 = 0;
        for (e eVar : listB) {
            boolean z11 = eVar instanceof i;
            if (z11) {
                Log.e(f7561A, "chunk read reach to end");
                break;
            }
            if (eVar instanceof I6.a) {
                this.f7563x = ((I6.a) eVar).f7560f;
                z10 = true;
            } else if (eVar instanceof f) {
                cVar = new c(aVar, (f) eVar);
                cVar.f7576e = arrayList;
                cVar.f7574c = bArr;
                this.f31206d.add(cVar);
            } else if (eVar instanceof g) {
                if (cVar != null) {
                    cVar.f7575d.add(eVar);
                }
            } else if (eVar instanceof h) {
                if (!z10) {
                    k kVar = new k(aVar);
                    kVar.frameWidth = i10;
                    kVar.frameHeight = i11;
                    this.f31206d.add(kVar);
                    this.f7563x = 1;
                    break;
                }
                if (cVar != null) {
                    cVar.f7575d.add(eVar);
                }
            } else if (eVar instanceof j) {
                j jVar = (j) eVar;
                i10 = jVar.f7596e;
                i11 = jVar.f7597f;
                bArr = jVar.f7598g;
            } else if (!z11) {
                arrayList.add(eVar);
            }
        }
        int i12 = i10 * i11;
        int i13 = this.f31213k;
        this.f31217o = ByteBuffer.allocate(((i12 / (i13 * i13)) + 1) * 4);
        C0109b c0109b = this.f7565z;
        int i14 = this.f31213k;
        c0109b.f7568c = ByteBuffer.allocate(((i12 / (i14 * i14)) + 1) * 4);
        return new Rect(0, 0, i10, i11);
    }

    @Override // com.github.penfeizhou.animation.decode.b
    protected int x() {
        return this.f7563x;
    }
}
