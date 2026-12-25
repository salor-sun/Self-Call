package p025ba;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements j, e, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final JavaScriptTypedArray f27303q;

    public c(JavaScriptTypedArray javaScriptTypedArray) {
        n.g(javaScriptTypedArray, "rawArray");
        this.f27303q = javaScriptTypedArray;
    }

    @Override // p025ba.i
    public JavaScriptTypedArray a() {
        return this.f27303q;
    }

    @Override // p025ba.j
    public int b() {
        return this.f27303q.b();
    }

    @Override // p025ba.j
    public int getLength() {
        return this.f27303q.getLength();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return e.a.a(this);
    }

    @Override // p025ba.j
    public int n() {
        return this.f27303q.n();
    }

    @Override // p025ba.e
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Float get(int i10) {
        if (i10 < 0 || i10 >= getLength()) {
            throw new IndexOutOfBoundsException();
        }
        return Float.valueOf(p(i10 * 4));
    }

    public float p(int i10) {
        return this.f27303q.readFloat(i10);
    }

    @Override // p025ba.j
    public ByteBuffer toDirectBuffer() {
        return this.f27303q.toDirectBuffer();
    }

    @Override // p025ba.j
    public void write(byte[] bArr, int i10, int i11) {
        n.g(bArr, "buffer");
        this.f27303q.write(bArr, i10, i11);
    }
}
