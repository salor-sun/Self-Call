package com.bumptech.glide.load.data;

import M3.y;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f28444a;

    public static final class a implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G3.b f28445a;

        public a(G3.b bVar) {
            this.f28445a = bVar;
        }

        @Override // com.bumptech.glide.load.data.e.a
        public Class a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e b(InputStream inputStream) {
            return new k(inputStream, this.f28445a);
        }
    }

    public k(InputStream inputStream, G3.b bVar) {
        y yVar = new y(inputStream, bVar);
        this.f28444a = yVar;
        yVar.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
        this.f28444a.e();
    }

    public void c() {
        this.f28444a.b();
    }

    @Override // com.bumptech.glide.load.data.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream a() {
        this.f28444a.reset();
        return this.f28444a;
    }
}
