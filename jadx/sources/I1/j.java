package I1;

import G1.AbstractC0879a;
import G1.InterfaceC0885g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC0885g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p009a8.q f7396e = p009a8.r.a(new p009a8.q() { // from class: I1.g
        @Override // p009a8.q
        public final Object get() {
            return com.google.common.util.concurrent.r.b(Executors.newSingleThreadExecutor());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.util.concurrent.q f7397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f7398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BitmapFactory.Options f7399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7400d;

    public j(Context context) {
        this((com.google.common.util.concurrent.q) AbstractC0879a.i((com.google.common.util.concurrent.q) f7396e.get()), new o.a(context));
    }

    public static /* synthetic */ Bitmap d(j jVar, byte[] bArr) {
        jVar.getClass();
        return AbstractC0928c.a(bArr, bArr.length, jVar.f7399c, jVar.f7400d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap g(f fVar, Uri uri, BitmapFactory.Options options, int i10) {
        try {
            fVar.g(new n(uri));
            byte[] bArrB = m.b(fVar);
            return AbstractC0928c.a(bArrB, bArrB.length, options, i10);
        } finally {
            fVar.close();
        }
    }

    @Override // G1.InterfaceC0885g
    public com.google.common.util.concurrent.o b(final Uri uri) {
        return this.f7397a.submit(new Callable() { // from class: I1.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                j jVar = this.f7394a;
                return j.g(jVar.f7398b.a(), uri, jVar.f7399c, jVar.f7400d);
            }
        });
    }

    @Override // G1.InterfaceC0885g
    public com.google.common.util.concurrent.o c(final byte[] bArr) {
        return this.f7397a.submit(new Callable() { // from class: I1.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.d(this.f7392a, bArr);
            }
        });
    }

    public j(com.google.common.util.concurrent.q qVar, f.a aVar) {
        this(qVar, aVar, null);
    }

    public j(com.google.common.util.concurrent.q qVar, f.a aVar, BitmapFactory.Options options) {
        this(qVar, aVar, options, -1);
    }

    public j(com.google.common.util.concurrent.q qVar, f.a aVar, BitmapFactory.Options options, int i10) {
        this.f7397a = qVar;
        this.f7398b = aVar;
        this.f7399c = options;
        this.f7400d = i10;
    }
}
