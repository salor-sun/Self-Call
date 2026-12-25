package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class LocalExifThumbnailProducer implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p174m4.i f28809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f28810c;

    private class Api24Utils {
        ExifInterface a(FileDescriptor fileDescriptor) {
            return new ExifInterface(fileDescriptor);
        }

        private Api24Utils() {
        }
    }

    class a extends m0 {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p287u5.b f28812v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2029n interfaceC2029n, g0 g0Var, e0 e0Var, String str, p287u5.b bVar) {
            super(interfaceC2029n, g0Var, e0Var, str);
            this.f28812v = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p104h4.h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(p203o5.k kVar) {
            p203o5.k.e(kVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.m0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map i(p203o5.k kVar) {
            return p132j4.g.of("createdThumbnail", Boolean.toString(kVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p104h4.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public p203o5.k c() {
            ExifInterface exifInterfaceG = LocalExifThumbnailProducer.this.g(this.f28812v.v());
            if (exifInterfaceG == null || !exifInterfaceG.hasThumbnail()) {
                return null;
            }
            return LocalExifThumbnailProducer.this.e(LocalExifThumbnailProducer.this.f28809b.d((byte[]) p132j4.k.g(exifInterfaceG.getThumbnail())), exifInterfaceG);
        }
    }

    class b extends AbstractC2021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f28814a;

        b(m0 m0Var) {
            this.f28814a = m0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f28814a.a();
        }
    }

    public LocalExifThumbnailProducer(Executor executor, p174m4.i iVar, ContentResolver contentResolver) {
        this.f28808a = executor;
        this.f28809b = iVar;
        this.f28810c = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p203o5.k e(p174m4.h hVar, ExifInterface exifInterface) {
        Pair pairD = p357z5.c.d(new p174m4.j(hVar));
        int iH = h(exifInterface);
        int iIntValue = pairD != null ? ((Integer) pairD.first).intValue() : -1;
        int iIntValue2 = pairD != null ? ((Integer) pairD.second).intValue() : -1;
        p188n4.a aVarW = p188n4.a.W(hVar);
        try {
            p203o5.k kVar = new p203o5.k(aVarW);
            p188n4.a.E(aVarW);
            kVar.G0(p006a5.b.f19923b);
            kVar.M0(iH);
            kVar.R0(iIntValue);
            kVar.B0(iIntValue2);
            return kVar;
        } catch (Throwable th) {
            p188n4.a.E(aVarW);
            throw th;
        }
    }

    private int h(ExifInterface exifInterface) {
        return p357z5.f.a(Integer.parseInt((String) p132j4.k.g(exifInterface.getAttribute("Orientation"))));
    }

    @Override // com.facebook.imagepipeline.producers.u0
    public boolean a(p119i5.g gVar) {
        return v0.b(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, gVar);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        g0 g0VarU = e0Var.u();
        p287u5.b bVarE = e0Var.E();
        e0Var.j("local", "exif");
        a aVar = new a(interfaceC2029n, g0VarU, e0Var, "LocalExifThumbnailProducer", bVarE);
        e0Var.b(new b(aVar));
        this.f28808a.execute(aVar);
    }

    boolean f(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canRead();
    }

    ExifInterface g(Uri uri) {
        String strE = p244r4.f.e(this.f28810c, uri);
        if (strE == null) {
            return null;
        }
        try {
            if (f(strE)) {
                return new ExifInterface(strE);
            }
            AssetFileDescriptor assetFileDescriptorA = p244r4.f.a(this.f28810c, uri);
            if (assetFileDescriptorA != null) {
                ExifInterface exifInterfaceA = new Api24Utils().a(assetFileDescriptorA.getFileDescriptor());
                assetFileDescriptorA.close();
                return exifInterfaceA;
            }
            return null;
        } catch (IOException unused) {
        } catch (StackOverflowError unused2) {
            p146k4.a.i(LocalExifThumbnailProducer.class, "StackOverflowError in ExifInterface constructor");
        }
    }
}
