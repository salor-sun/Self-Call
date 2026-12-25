package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f28923d = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f28924c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Executor executor, p174m4.i iVar, ContentResolver contentResolver) {
        super(executor, iVar);
        p026bb.n.g(executor, "executor");
        p026bb.n.g(iVar, "pooledByteBufferFactory");
        p026bb.n.g(contentResolver, "contentResolver");
        this.f28924c = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected p203o5.k e(p287u5.b bVar) throws FileNotFoundException {
        p026bb.n.g(bVar, "imageRequest");
        InputStream inputStreamOpenInputStream = this.f28924c.openInputStream(bVar.v());
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException("ContentResolver returned null InputStream");
        }
        p203o5.k kVarD = d(inputStreamOpenInputStream, -1);
        p026bb.n.f(kVarD, "getEncodedImage(...)");
        return kVarD;
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected String f() {
        return "QualifiedResourceFetchProducer";
    }
}
