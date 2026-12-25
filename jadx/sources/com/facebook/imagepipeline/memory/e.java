package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import p026bb.n;
import p245r5.E;
import p245r5.F;

/* JADX INFO: loaded from: classes.dex */
public class e extends a implements p174m4.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f28714k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p174m4.d dVar, E e10, F f10) {
        super(dVar, e10, f10);
        n.g(dVar, "memoryTrimmableRegistry");
        n.g(e10, "poolParams");
        n.g(f10, "poolStatsTracker");
        SparseIntArray sparseIntArray = e10.f42364c;
        if (sparseIntArray != null) {
            this.f28714k = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f28714k[i10] = sparseIntArray.keyAt(i10);
            }
        } else {
            this.f28714k = new int[0];
        }
        t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public byte[] h(int i10) {
        return new byte[i10];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void l(byte[] bArr) {
        n.g(bArr, "value");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public int p(byte[] bArr) {
        n.g(bArr, "value");
        return bArr.length;
    }

    @Override // com.facebook.imagepipeline.memory.a
    protected int o(int i10) {
        if (i10 <= 0) {
            throw new a.b(Integer.valueOf(i10));
        }
        for (int i11 : this.f28714k) {
            if (i11 >= i10) {
                return i11;
            }
        }
        return i10;
    }

    @Override // com.facebook.imagepipeline.memory.a
    protected int q(int i10) {
        return i10;
    }
}
