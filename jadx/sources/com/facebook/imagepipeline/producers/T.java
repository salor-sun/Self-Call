package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class T implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f28829b;

    class a extends m0 {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ g0 f28830v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e0 f28831w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p287u5.b f28832x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2029n interfaceC2029n, g0 g0Var, e0 e0Var, String str, g0 g0Var2, e0 e0Var2, p287u5.b bVar) {
            super(interfaceC2029n, g0Var, e0Var, str);
            this.f28830v = g0Var2;
            this.f28831w = e0Var2;
            this.f28832x = bVar;
        }

        @Override // com.facebook.imagepipeline.producers.m0, p104h4.h
        protected void e(Exception exc) {
            super.e(exc);
            this.f28830v.b(this.f28831w, "VideoThumbnailProducer", false);
            this.f28831w.j("local", "video");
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
        public p188n4.a c() throws Throwable {
            String strI;
            try {
                strI = T.this.i(this.f28832x);
            } catch (IllegalArgumentException unused) {
                strI = null;
            }
            Bitmap bitmapCreateVideoThumbnail = strI != null ? ThumbnailUtils.createVideoThumbnail(strI, T.g(this.f28832x)) : null;
            if (bitmapCreateVideoThumbnail == null) {
                bitmapCreateVideoThumbnail = T.h(T.this.f28829b, this.f28832x.v());
            }
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            p203o5.f fVarN = p203o5.f.N(bitmapCreateVideoThumbnail, p091g5.f.b(), p203o5.o.f40417d, 0);
            this.f28831w.o("image_format", "thumbnail");
            fVarN.J(this.f28831w.getExtras());
            return p188n4.a.W(fVarN);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.m0, p104h4.h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(p188n4.a aVar) {
            super.f(aVar);
            this.f28830v.b(this.f28831w, "VideoThumbnailProducer", aVar != null);
            this.f28831w.j("local", "video");
        }
    }

    class b extends AbstractC2021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f28834a;

        b(m0 m0Var) {
            this.f28834a = m0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f28834a.a();
        }
    }

    public T(Executor executor, ContentResolver contentResolver) {
        this.f28828a = executor;
        this.f28829b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(p287u5.b bVar) {
        return (bVar.n() > 96 || bVar.m() > 96) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap h(ContentResolver contentResolver, Uri uri) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            p132j4.k.g(parcelFileDescriptorOpenFileDescriptor);
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(-1L);
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
                return frameAtTime;
            } catch (FileNotFoundException unused2) {
                if (mediaMetadataRetriever != null) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                if (mediaMetadataRetriever2 != null) {
                    try {
                        mediaMetadataRetriever2.release();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused5) {
            mediaMetadataRetriever = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i(p287u5.b bVar) {
        return p244r4.f.e(this.f28829b, bVar.v());
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        g0 g0VarU = e0Var.u();
        p287u5.b bVarE = e0Var.E();
        e0Var.j("local", "video");
        a aVar = new a(interfaceC2029n, g0VarU, e0Var, "VideoThumbnailProducer", g0VarU, e0Var, bVarE);
        e0Var.b(new b(aVar));
        this.f28828a.execute(aVar);
    }
}
