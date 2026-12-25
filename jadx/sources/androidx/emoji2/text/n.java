package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p241r1.b f23685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f23686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f23687c = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f23688d;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f23689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p f23690b;

        private a() {
            this(1);
        }

        a a(int i10) {
            SparseArray sparseArray = this.f23689a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i10);
        }

        final p b() {
            return this.f23690b;
        }

        void c(p pVar, int i10, int i11) {
            a aVarA = a(pVar.b(i10));
            if (aVarA == null) {
                aVarA = new a();
                this.f23689a.put(pVar.b(i10), aVarA);
            }
            if (i11 > i10) {
                aVarA.c(pVar, i10 + 1, i11);
            } else {
                aVarA.f23690b = pVar;
            }
        }

        a(int i10) {
            this.f23689a = new SparseArray(i10);
        }
    }

    private n(Typeface typeface, p241r1.b bVar) {
        this.f23688d = typeface;
        this.f23685a = bVar;
        this.f23686b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(p241r1.b bVar) {
        int iK = bVar.k();
        for (int i10 = 0; i10 < iK; i10++) {
            p pVar = new p(this, i10);
            Character.toChars(pVar.f(), this.f23686b, i10 * 2);
            h(pVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            p016b1.j.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            p016b1.j.b();
        }
    }

    public char[] c() {
        return this.f23686b;
    }

    public p241r1.b d() {
        return this.f23685a;
    }

    int e() {
        return this.f23685a.l();
    }

    a f() {
        return this.f23687c;
    }

    Typeface g() {
        return this.f23688d;
    }

    void h(p pVar) {
        p073f1.g.h(pVar, "emoji metadata cannot be null");
        p073f1.g.b(pVar.c() > 0, "invalid metadata codepoint length");
        this.f23687c.c(pVar, 0, pVar.c() - 1);
    }
}
