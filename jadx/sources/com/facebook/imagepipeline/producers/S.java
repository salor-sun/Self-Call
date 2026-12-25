package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.CancellationSignal;
import android.util.Size;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class S implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f28820b;

    class a extends m0 {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ g0 f28821v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e0 f28822w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p287u5.b f28823x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f28824y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2029n interfaceC2029n, g0 g0Var, e0 e0Var, String str, g0 g0Var2, e0 e0Var2, p287u5.b bVar, CancellationSignal cancellationSignal) {
            super(interfaceC2029n, g0Var, e0Var, str);
            this.f28821v = g0Var2;
            this.f28822w = e0Var2;
            this.f28823x = bVar;
            this.f28824y = cancellationSignal;
        }

        @Override // com.facebook.imagepipeline.producers.m0, p104h4.h
        protected void d() {
            super.d();
            this.f28824y.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.m0, p104h4.h
        protected void e(Exception exc) {
            super.e(exc);
            this.f28821v.b(this.f28822w, "LocalThumbnailBitmapSdk29Producer", false);
            this.f28822w.j("local", "thumbnail_bitmap");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p104h4.h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(p188n4.a aVar) {
            p188n4.a.E(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.m0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map i(p188n4.a aVar) {
            return p132j4.g.of("createdThumbnail", String.valueOf(aVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p104h4.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public p188n4.a c() throws IOException {
            String strE;
            Bitmap bitmapLoadThumbnail;
            Size size = new Size(this.f28823x.n(), this.f28823x.m());
            try {
                strE = S.this.e(this.f28823x);
            } catch (IllegalArgumentException unused) {
                strE = null;
            }
            if (strE != null) {
                bitmapLoadThumbnail = p160l4.a.c(p160l4.a.b(strE)) ? ThumbnailUtils.createVideoThumbnail(new File(strE), size, this.f28824y) : ThumbnailUtils.createImageThumbnail(new File(strE), size, this.f28824y);
            } else {
                bitmapLoadThumbnail = null;
            }
            if (bitmapLoadThumbnail == null) {
                bitmapLoadThumbnail = S.this.f28820b.loadThumbnail(this.f28823x.v(), size, this.f28824y);
            }
            if (bitmapLoadThumbnail == null) {
                return null;
            }
            p203o5.f fVarN = p203o5.f.N(bitmapLoadThumbnail, p091g5.f.b(), p203o5.o.f40417d, 0);
            this.f28822w.o("image_format", "thumbnail");
            fVarN.J(this.f28822w.getExtras());
            return p188n4.a.W(fVarN);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.m0, p104h4.h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(p188n4.a aVar) {
            super.f(aVar);
            this.f28821v.b(this.f28822w, "LocalThumbnailBitmapSdk29Producer", aVar != null);
            this.f28822w.j("local", "thumbnail_bitmap");
        }
    }

    class b extends AbstractC2021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f28826a;

        b(m0 m0Var) {
            this.f28826a = m0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f28826a.a();
        }
    }

    public S(Executor executor, ContentResolver contentResolver) {
        this.f28819a = executor;
        this.f28820b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(p287u5.b bVar) {
        return p244r4.f.e(this.f28820b, bVar.v());
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        g0 g0VarU = e0Var.u();
        p287u5.b bVarE = e0Var.E();
        e0Var.j("local", "thumbnail_bitmap");
        a aVar = new a(interfaceC2029n, g0VarU, e0Var, "LocalThumbnailBitmapSdk29Producer", g0VarU, e0Var, bVarE, new CancellationSignal());
        e0Var.b(new b(aVar));
        this.f28819a.execute(aVar);
    }
}
