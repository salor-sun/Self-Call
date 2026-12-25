package com.bumptech.glide.integration.okhttp3;

import Hc.InterfaceC0921e;
import Hc.z;
import J3.h;
import J3.n;
import J3.o;
import J3.r;

/* JADX INFO: loaded from: classes.dex */
public class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0921e.a f28366a;

    /* JADX INFO: renamed from: com.bumptech.glide.integration.okhttp3.a$a, reason: collision with other inner class name */
    public static class C0384a implements o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static volatile InterfaceC0921e.a f28367b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0921e.a f28368a;

        public C0384a() {
            this(a());
        }

        private static InterfaceC0921e.a a() {
            if (f28367b == null) {
                synchronized (C0384a.class) {
                    try {
                        if (f28367b == null) {
                            f28367b = new z();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f28367b;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new a(this.f28368a);
        }

        @Override // J3.o
        public void e() {
        }

        public C0384a(InterfaceC0921e.a aVar) {
            this.f28368a = aVar;
        }
    }

    public a(InterfaceC0921e.a aVar) {
        this.f28366a = aVar;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(h hVar, int i10, int i11, D3.h hVar2) {
        return new n.a(hVar, new C3.a(this.f28366a, hVar));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(h hVar) {
        return true;
    }
}
