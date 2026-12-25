package p317w7;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
abstract class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f44957a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f44958b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f44959c;

    b(int i10) {
    }

    public final b a(Object obj) {
        int i10;
        obj.getClass();
        int length = this.f44957a.length;
        int i11 = this.f44958b;
        int i12 = i11 + 1;
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i12 <= length) {
            i10 = length;
        } else {
            i10 = (length >> 1) + length + 1;
            if (i10 < i12) {
                int iHighestOneBit = Integer.highestOneBit(i11);
                i10 = iHighestOneBit + iHighestOneBit;
            }
            if (i10 < 0) {
                i10 = Integer.MAX_VALUE;
            }
        }
        if (i10 > length || this.f44959c) {
            this.f44957a = Arrays.copyOf(this.f44957a, i10);
            this.f44959c = false;
        }
        Object[] objArr = this.f44957a;
        int i13 = this.f44958b;
        this.f44958b = i13 + 1;
        objArr[i13] = obj;
        return this;
    }
}
