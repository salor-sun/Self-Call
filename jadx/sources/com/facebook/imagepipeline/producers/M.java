package com.facebook.imagepipeline.producers;

import java.io.FileInputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class M extends L {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f28816c = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Executor executor, p174m4.i iVar) {
        super(executor, iVar);
        p026bb.n.g(executor, "executor");
        p026bb.n.g(iVar, "pooledByteBufferFactory");
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected p203o5.k e(p287u5.b bVar) {
        p026bb.n.g(bVar, "imageRequest");
        return d(new FileInputStream(bVar.u().toString()), (int) bVar.u().length());
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected String f() {
        return "LocalFileFetchProducer";
    }
}
