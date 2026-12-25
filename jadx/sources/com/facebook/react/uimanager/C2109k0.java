package com.facebook.react.uimanager;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.uimanager.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2109k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f30184e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f30185f = {1, 2, 4, 8, 16, 32, 64, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, 2048};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f30186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f30187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30189d;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.k0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] b() {
            return new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN};
        }

        private a() {
        }
    }

    public C2109k0(float f10, float[] fArr) {
        p026bb.n.g(fArr, "spacing");
        this.f30186a = f10;
        this.f30187b = fArr;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000c  */
    public final float a(int i10) {
        float f10;
        if (i10 != 4 && i10 != 5) {
            switch (i10) {
                case 9:
                case 10:
                case 11:
                    f10 = Float.NaN;
                    break;
                default:
                    f10 = this.f30186a;
                    break;
            }
        } else {
            f10 = Float.NaN;
        }
        int i11 = this.f30188c;
        if (i11 != 0) {
            int[] iArr = f30185f;
            if ((iArr[i10] & i11) != 0) {
                return this.f30187b[i10];
            }
            if (this.f30189d) {
                char c10 = (i10 == 1 || i10 == 3) ? (char) 7 : (char) 6;
                if ((iArr[c10] & i11) != 0) {
                    return this.f30187b[c10];
                }
                if ((i11 & iArr[8]) != 0) {
                    return this.f30187b[8];
                }
            }
        }
        return f10;
    }

    public final float b(int i10) {
        return this.f30187b[i10];
    }

    public final boolean c(int i10, float f10) {
        int i11;
        if (C2120q.a(this.f30187b[i10], f10)) {
            return false;
        }
        this.f30187b[i10] = f10;
        if (com.facebook.yoga.g.a(f10)) {
            i11 = (~f30185f[i10]) & this.f30188c;
        } else {
            i11 = f30185f[i10] | this.f30188c;
        }
        this.f30188c = i11;
        int[] iArr = f30185f;
        this.f30189d = ((iArr[8] & i11) == 0 && (iArr[7] & i11) == 0 && (iArr[6] & i11) == 0 && (i11 & iArr[9]) == 0) ? false : true;
        return true;
    }

    public C2109k0() {
        this(0.0f, f30184e.b());
    }

    public C2109k0(float f10) {
        this(f10, f30184e.b());
    }
}
