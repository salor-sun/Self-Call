package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class I extends L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f28791d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f28792e = {"_id", "_data"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f28793c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Executor executor, p174m4.i iVar, ContentResolver contentResolver) {
        super(executor, iVar);
        p026bb.n.g(executor, "executor");
        p026bb.n.g(iVar, "pooledByteBufferFactory");
        p026bb.n.g(contentResolver, "contentResolver");
        this.f28793c = contentResolver;
    }

    private final p203o5.k g(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f28793c.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            p203o5.k kVarD = d(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
            p026bb.n.f(kVarD, "getEncodedImage(...)");
            parcelFileDescriptorOpenFileDescriptor.close();
            return kVarD;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected p203o5.k e(p287u5.b bVar) throws IOException {
        p203o5.k kVarG;
        InputStream inputStreamCreateInputStream;
        p026bb.n.g(bVar, "imageRequest");
        Uri uriV = bVar.v();
        p026bb.n.f(uriV, "getSourceUri(...)");
        if (!p244r4.f.j(uriV)) {
            if (p244r4.f.i(uriV) && (kVarG = g(uriV)) != null) {
                return kVarG;
            }
            InputStream inputStreamOpenInputStream = this.f28793c.openInputStream(uriV);
            if (inputStreamOpenInputStream != null) {
                return d(inputStreamOpenInputStream, -1);
            }
            throw new IllegalStateException("Required value was null.");
        }
        String string = uriV.toString();
        p026bb.n.f(string, "toString(...)");
        if (p308vc.q.x(string, "/photo", false, 2, null)) {
            inputStreamCreateInputStream = this.f28793c.openInputStream(uriV);
        } else {
            String string2 = uriV.toString();
            p026bb.n.f(string2, "toString(...)");
            if (p308vc.q.x(string2, "/display_photo", false, 2, null)) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f28793c.openAssetFileDescriptor(uriV, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    inputStreamCreateInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                } catch (IOException unused) {
                    throw new IOException("Contact photo does not exist: " + uriV);
                }
            } else {
                InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(this.f28793c, uriV);
                if (inputStreamOpenContactPhotoInputStream == null) {
                    throw new IOException("Contact photo does not exist: " + uriV);
                }
                inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
            }
        }
        if (inputStreamCreateInputStream != null) {
            return d(inputStreamCreateInputStream, -1);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected String f() {
        return "LocalContentUriFetchProducer";
    }
}
