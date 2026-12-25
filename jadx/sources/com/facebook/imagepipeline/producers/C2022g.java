package com.facebook.imagepipeline.producers;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2022g extends C2024i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f28915d = new a(null);

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2022g(p105h5.x xVar, p105h5.k kVar, d0 d0Var) {
        super(xVar, kVar, d0Var);
        p026bb.n.g(xVar, "memoryCache");
        p026bb.n.g(kVar, "cacheKeyFactory");
        p026bb.n.g(d0Var, "inputProducer");
    }

    @Override // com.facebook.imagepipeline.producers.C2024i
    protected String d() {
        return "pipe_ui";
    }

    @Override // com.facebook.imagepipeline.producers.C2024i
    protected String e() {
        return "BitmapMemoryCacheGetProducer";
    }

    @Override // com.facebook.imagepipeline.producers.C2024i
    protected InterfaceC2029n g(InterfaceC2029n interfaceC2029n, p048d4.d dVar, boolean z10) {
        p026bb.n.g(interfaceC2029n, "consumer");
        p026bb.n.g(dVar, "cacheKey");
        return interfaceC2029n;
    }
}
