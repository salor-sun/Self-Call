package com.facebook.imagepipeline.memory;

import p132j4.k;
import p245r5.E;
import p245r5.F;
import p245r5.z;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p188n4.h f28711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f28712b;

    class a implements p188n4.h {
        a() {
        }

        @Override // p188n4.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr) {
            d.this.b(bArr);
        }
    }

    static class b extends e {
        public b(p174m4.d dVar, E e10, F f10) {
            super(dVar, e10, f10);
        }

        @Override // com.facebook.imagepipeline.memory.a
        com.facebook.imagepipeline.memory.b y(int i10) {
            return new h(q(i10), this.f28696c.f42368g, 0);
        }
    }

    public d(p174m4.d dVar, E e10) {
        k.b(Boolean.valueOf(e10.f42368g > 0));
        this.f28712b = new b(dVar, e10, z.h());
        this.f28711a = new a();
    }

    public p188n4.a a(int i10) {
        return p188n4.a.a0((byte[]) this.f28712b.get(i10), this.f28711a);
    }

    public void b(byte[] bArr) {
        this.f28712b.a(bArr);
    }
}
