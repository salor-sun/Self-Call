package com.facebook.react.uimanager;

import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f29932a = new C();

    public static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final C0411a f29933f = new C0411a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double[] f29934a = new double[4];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double[] f29935b = new double[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double[] f29936c = new double[3];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double[] f29937d = new double[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double[] f29938e = new double[3];

        /* JADX INFO: renamed from: com.facebook.react.uimanager.C$a$a, reason: collision with other inner class name */
        private static final class C0411a {
            public /* synthetic */ C0411a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void b(double[] dArr) {
                int length = dArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    dArr[i10] = 0.0d;
                }
            }

            private C0411a() {
            }
        }

        public final void a() {
            C0411a c0411a = f29933f;
            c0411a.b(this.f29934a);
            c0411a.b(this.f29935b);
            c0411a.b(this.f29936c);
            c0411a.b(this.f29937d);
            c0411a.b(this.f29938e);
        }
    }

    private C() {
    }

    public static final void a(double[] dArr, double d10) {
        p026bb.n.g(dArr, "m");
        dArr[11] = ((double) (-1)) / d10;
    }

    public static final void b(double[] dArr, double d10) {
        p026bb.n.g(dArr, "m");
        dArr[5] = Math.cos(d10);
        dArr[6] = Math.sin(d10);
        dArr[9] = -Math.sin(d10);
        dArr[10] = Math.cos(d10);
    }

    public static final void c(double[] dArr, double d10) {
        p026bb.n.g(dArr, "m");
        dArr[0] = Math.cos(d10);
        dArr[2] = -Math.sin(d10);
        dArr[8] = Math.sin(d10);
        dArr[10] = Math.cos(d10);
    }

    public static final void d(double[] dArr, double d10) {
        p026bb.n.g(dArr, "m");
        dArr[0] = Math.cos(d10);
        dArr[1] = Math.sin(d10);
        dArr[4] = -Math.sin(d10);
        dArr[5] = Math.cos(d10);
    }

    public static final void e(double[] dArr, double d10) {
        p026bb.n.g(dArr, "m");
        dArr[0] = d10;
    }

    public static final void f(double[] dArr, double d10) {
        p026bb.n.g(dArr, "m");
        dArr[5] = d10;
    }

    public static final void g(double[] dArr, double d10) {
        p026bb.n.g(dArr, "m");
        dArr[4] = Math.tan(d10);
    }

    public static final void h(double[] dArr, double d10) {
        p026bb.n.g(dArr, "m");
        dArr[1] = Math.tan(d10);
    }

    public static final void i(double[] dArr, double d10, double d11) {
        p026bb.n.g(dArr, "m");
        dArr[12] = d10;
        dArr[13] = d11;
    }

    public static final void j(double[] dArr, double d10, double d11, double d12) {
        p026bb.n.g(dArr, "m");
        dArr[12] = d10;
        dArr[13] = d11;
        dArr[14] = d12;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d0 A[LOOP:3: B:36:0x00ce->B:37:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00df A[LOOP:4: B:39:0x00dd->B:40:0x00df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ea A[LOOP:5: B:42:0x00e8->B:43:0x00ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x018f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0193 A[LOOP:6: B:47:0x0191->B:48:0x0193, LOOP_END] */
    public static final void k(double[] dArr, a aVar) {
        char c10;
        int i10;
        double[][] dArr2;
        int i11;
        int i12;
        double[] dArrY;
        int i13;
        p026bb.n.g(dArr, Snapshot.TRANSFORM_MATRIX);
        p026bb.n.g(aVar, "ctx");
        A5.a.a(dArr.length == 16);
        double[] dArr3 = aVar.f29934a;
        double[] dArr4 = aVar.f29935b;
        double[] dArr5 = aVar.f29936c;
        double[] dArr6 = aVar.f29937d;
        double[] dArr7 = aVar.f29938e;
        if (f29932a.o(dArr[15])) {
            return;
        }
        double[][] dArr8 = new double[4][];
        for (int i14 = 0; i14 < 4; i14++) {
            dArr8[i14] = new double[4];
        }
        double[] dArr9 = new double[16];
        for (int i15 = 0; i15 < 4; i15++) {
            for (int i16 = 0; i16 < 4; i16++) {
                int i17 = (i15 * 4) + i16;
                double d10 = dArr[i17] / dArr[15];
                dArr8[i15][i16] = d10;
                if (i16 == 3) {
                    d10 = 0.0d;
                }
                dArr9[i17] = d10;
            }
        }
        dArr9[15] = 1.0d;
        C c11 = f29932a;
        if (c11.o(m(dArr9))) {
            return;
        }
        if (c11.o(dArr8[0][3])) {
            c10 = 2;
            if (c11.o(dArr8[1][3]) && c11.o(dArr8[2][3])) {
                dArr3[2] = 0.0d;
                dArr3[1] = 0.0d;
                dArr3[0] = 0.0d;
                dArr3[3] = 1.0d;
            }
            for (i10 = 0; i10 < 3; i10++) {
                dArr6[i10] = dArr8[3][i10];
            }
            dArr2 = new double[3][];
            for (i11 = 0; i11 < 3; i11++) {
                dArr2[i11] = new double[3];
            }
            for (i12 = 0; i12 < 3; i12++) {
                double[] dArr10 = dArr2[i12];
                double[] dArr11 = dArr8[i12];
                dArr10[0] = dArr11[0];
                dArr10[1] = dArr11[1];
                dArr10[c10] = dArr11[c10];
            }
            double dX = x(dArr2[0]);
            dArr4[0] = dX;
            double[] dArrY2 = y(dArr2[0], dX);
            dArr2[0] = dArrY2;
            double dW = w(dArrY2, dArr2[1]);
            dArr5[0] = dW;
            double[] dArrU = u(dArr2[1], dArr2[0], 1.0d, -dW);
            dArr2[1] = dArrU;
            double dX2 = x(dArrU);
            dArr4[1] = dX2;
            dArr2[1] = y(dArr2[1], dX2);
            dArr5[0] = dArr5[0] / dArr4[1];
            double dW2 = w(dArr2[0], dArr2[c10]);
            dArr5[1] = dW2;
            double[] dArrU2 = u(dArr2[c10], dArr2[0], 1.0d, -dW2);
            dArr2[c10] = dArrU2;
            double dW3 = w(dArr2[1], dArrU2);
            dArr5[c10] = dW3;
            double[] dArrU3 = u(dArr2[c10], dArr2[1], 1.0d, -dW3);
            dArr2[c10] = dArrU3;
            double dX3 = x(dArrU3);
            dArr4[c10] = dX3;
            dArrY = y(dArr2[c10], dX3);
            dArr2[c10] = dArrY;
            double d11 = dArr5[1];
            double d12 = dArr4[c10];
            dArr5[1] = d11 / d12;
            dArr5[c10] = dArr5[c10] / d12;
            if (w(dArr2[0], v(dArr2[1], dArrY)) < 0.0d) {
                for (i13 = 0; i13 < 3; i13++) {
                    dArr4[i13] = dArr4[i13] * (-1.0d);
                    double[] dArr12 = dArr2[i13];
                    dArr12[0] = dArr12[0] * (-1.0d);
                    dArr12[1] = dArr12[1] * (-1.0d);
                    dArr12[c10] = dArr12[c10] * (-1.0d);
                }
            }
            double[] dArr13 = dArr2[c10];
            dArr7[0] = s((-Math.atan2(dArr13[1], dArr13[c10])) * 57.29577951308232d);
            double[] dArr14 = dArr2[c10];
            double d13 = -dArr14[0];
            double d14 = dArr14[1];
            double d15 = dArr14[c10];
            dArr7[1] = s((-Math.atan2(d13, Math.sqrt((d14 * d14) + (d15 * d15)))) * 57.29577951308232d);
            dArr7[c10] = s((-Math.atan2(dArr2[1][0], dArr2[0][0])) * 57.29577951308232d);
        }
        c10 = 2;
        double d16 = dArr8[0][3];
        double d17 = dArr8[1][3];
        double d18 = dArr8[c10][3];
        double d19 = dArr8[3][3];
        double[] dArr15 = new double[4];
        dArr15[0] = d16;
        dArr15[1] = d17;
        dArr15[c10] = d18;
        dArr15[3] = d19;
        q(dArr15, t(n(dArr9)), dArr3);
        while (i10 < 3) {
            dArr6[i10] = dArr8[3][i10];
        }
        dArr2 = new double[3][];
        while (i11 < 3) {
            dArr2[i11] = new double[3];
        }
        while (i12 < 3) {
            double[] dArr16 = dArr2[i12];
            double[] dArr17 = dArr8[i12];
            dArr16[0] = dArr17[0];
            dArr16[1] = dArr17[1];
            dArr16[c10] = dArr17[c10];
        }
        double dX4 = x(dArr2[0]);
        dArr4[0] = dX4;
        double[] dArrY3 = y(dArr2[0], dX4);
        dArr2[0] = dArrY3;
        double dW4 = w(dArrY3, dArr2[1]);
        dArr5[0] = dW4;
        double[] dArrU4 = u(dArr2[1], dArr2[0], 1.0d, -dW4);
        dArr2[1] = dArrU4;
        double dX5 = x(dArrU4);
        dArr4[1] = dX5;
        dArr2[1] = y(dArr2[1], dX5);
        dArr5[0] = dArr5[0] / dArr4[1];
        double dW5 = w(dArr2[0], dArr2[c10]);
        dArr5[1] = dW5;
        double[] dArrU5 = u(dArr2[c10], dArr2[0], 1.0d, -dW5);
        dArr2[c10] = dArrU5;
        double dW6 = w(dArr2[1], dArrU5);
        dArr5[c10] = dW6;
        double[] dArrU6 = u(dArr2[c10], dArr2[1], 1.0d, -dW6);
        dArr2[c10] = dArrU6;
        double dX6 = x(dArrU6);
        dArr4[c10] = dX6;
        dArrY = y(dArr2[c10], dX6);
        dArr2[c10] = dArrY;
        double d110 = dArr5[1];
        double d111 = dArr4[c10];
        dArr5[1] = d110 / d111;
        dArr5[c10] = dArr5[c10] / d111;
        if (w(dArr2[0], v(dArr2[1], dArrY)) < 0.0d) {
            while (i13 < 3) {
                dArr4[i13] = dArr4[i13] * (-1.0d);
                double[] dArr18 = dArr2[i13];
                dArr18[0] = dArr18[0] * (-1.0d);
                dArr18[1] = dArr18[1] * (-1.0d);
                dArr18[c10] = dArr18[c10] * (-1.0d);
            }
        }
        double[] dArr19 = dArr2[c10];
        dArr7[0] = s((-Math.atan2(dArr19[1], dArr19[c10])) * 57.29577951308232d);
        double[] dArr110 = dArr2[c10];
        double d112 = -dArr110[0];
        double d113 = dArr110[1];
        double d114 = dArr110[c10];
        dArr7[1] = s((-Math.atan2(d112, Math.sqrt((d113 * d113) + (d114 * d114)))) * 57.29577951308232d);
        dArr7[c10] = s((-Math.atan2(dArr2[1][0], dArr2[0][0])) * 57.29577951308232d);
    }

    public static final double l(double d10) {
        return (d10 * 3.141592653589793d) / ((double) 180);
    }

    public static final double m(double[] dArr) {
        p026bb.n.g(dArr, "matrix");
        double d10 = dArr[0];
        double d11 = dArr[1];
        double d12 = dArr[2];
        double d13 = dArr[3];
        double d14 = dArr[4];
        double d15 = dArr[5];
        double d16 = dArr[6];
        double d17 = dArr[7];
        double d18 = dArr[8];
        double d19 = dArr[9];
        double d20 = dArr[10];
        double d21 = dArr[11];
        double d22 = dArr[12];
        double d23 = dArr[13];
        double d24 = dArr[14];
        double d25 = dArr[15];
        double d26 = d13 * d16;
        double d27 = d12 * d17;
        double d28 = d13 * d15;
        double d29 = d11 * d17;
        double d30 = d12 * d15;
        double d31 = d11 * d16;
        double d32 = d13 * d14;
        double d33 = d17 * d10;
        double d34 = d12 * d14;
        double d35 = d16 * d10;
        double d36 = d11 * d14;
        double d37 = d10 * d15;
        return ((((((((((((((((((((((((d26 * d19) * d22) - ((d27 * d19) * d22)) - ((d28 * d20) * d22)) + ((d29 * d20) * d22)) + ((d30 * d21) * d22)) - ((d31 * d21) * d22)) - ((d26 * d18) * d23)) + ((d27 * d18) * d23)) + ((d32 * d20) * d23)) - ((d33 * d20) * d23)) - ((d34 * d21) * d23)) + ((d35 * d21) * d23)) + ((d28 * d18) * d24)) - ((d29 * d18) * d24)) - ((d32 * d19) * d24)) + ((d33 * d19) * d24)) + ((d36 * d21) * d24)) - ((d21 * d37) * d24)) - ((d30 * d18) * d25)) + ((d31 * d18) * d25)) + ((d34 * d19) * d25)) - ((d35 * d19) * d25)) - ((d36 * d20) * d25)) + (d37 * d20 * d25);
    }

    public static final double[] n(double[] dArr) {
        p026bb.n.g(dArr, "matrix");
        double dM = m(dArr);
        if (f29932a.o(dM)) {
            return dArr;
        }
        double d10 = dArr[0];
        double d11 = dArr[1];
        double d12 = dArr[2];
        double d13 = dArr[3];
        double d14 = dArr[4];
        double d15 = dArr[5];
        double d16 = dArr[6];
        double d17 = dArr[7];
        double d18 = dArr[8];
        double d19 = dArr[9];
        double d20 = dArr[10];
        double d21 = dArr[11];
        double d22 = dArr[12];
        double d23 = dArr[13];
        double d24 = dArr[14];
        double d25 = dArr[15];
        double d26 = d16 * d21;
        double d27 = d17 * d20;
        double d28 = d17 * d19;
        double d29 = d15 * d21;
        double d30 = d16 * d19;
        double d31 = d15 * d20;
        double d32 = d13 * d20;
        double d33 = d12 * d21;
        double d34 = d13 * d19;
        double d35 = d11 * d21;
        double d36 = d12 * d19;
        double d37 = d11 * d20;
        double d38 = d12 * d17;
        double d39 = d13 * d16;
        double d40 = d13 * d15;
        double d41 = d11 * d17;
        double d42 = d12 * d15;
        double d43 = d11 * d16;
        double d44 = (d27 * d22) - (d26 * d22);
        double d45 = d17 * d18;
        double d46 = d14 * d21;
        double d47 = d16 * d18;
        double d48 = d14 * d20;
        double d49 = (d33 * d22) - (d32 * d22);
        double d50 = d13 * d18;
        double d51 = d10 * d21;
        double d52 = d12 * d18;
        double d53 = d10 * d20;
        double d54 = d13 * d14;
        double d55 = d17 * d10;
        double d56 = d12 * d14;
        double d57 = d16 * d10;
        double d58 = (((d29 * d22) - (d28 * d22)) + (d45 * d23)) - (d46 * d23);
        double d59 = d15 * d18;
        double d60 = d14 * d19;
        double d61 = (((d34 * d22) - (d35 * d22)) - (d50 * d23)) + (d51 * d23);
        double d62 = d11 * d18;
        double d63 = d10 * d19;
        double d64 = d11 * d14;
        double d65 = d10 * d15;
        return new double[]{((((((d26 * d23) - (d27 * d23)) + (d28 * d24)) - (d29 * d24)) - (d30 * d25)) + (d31 * d25)) / dM, ((((((d32 * d23) - (d33 * d23)) - (d34 * d24)) + (d35 * d24)) + (d36 * d25)) - (d37 * d25)) / dM, ((((((d38 * d23) - (d39 * d23)) + (d40 * d24)) - (d41 * d24)) - (d42 * d25)) + (d43 * d25)) / dM, ((((((d39 * d19) - (d38 * d19)) - (d40 * d20)) + (d41 * d20)) + (d42 * d21)) - (d43 * d21)) / dM, ((((d44 - (d45 * d24)) + (d46 * d24)) + (d47 * d25)) - (d48 * d25)) / dM, ((((d49 + (d50 * d24)) - (d51 * d24)) - (d52 * d25)) + (d53 * d25)) / dM, ((((((d39 * d22) - (d38 * d22)) - (d54 * d24)) + (d55 * d24)) + (d56 * d25)) - (d57 * d25)) / dM, ((((((d38 * d18) - (d39 * d18)) + (d54 * d20)) - (d55 * d20)) - (d56 * d21)) + (d57 * d21)) / dM, ((d58 - (d59 * d25)) + (d60 * d25)) / dM, ((d61 + (d62 * d25)) - (d63 * d25)) / dM, ((((((d41 * d22) - (d40 * d22)) + (d54 * d23)) - (d55 * d23)) - (d64 * d25)) + (d25 * d65)) / dM, ((((((d40 * d18) - (d41 * d18)) - (d54 * d19)) + (d55 * d19)) + (d64 * d21)) - (d21 * d65)) / dM, ((((((d30 * d22) - (d31 * d22)) - (d47 * d23)) + (d48 * d23)) + (d59 * d24)) - (d60 * d24)) / dM, ((((((d37 * d22) - (d36 * d22)) + (d52 * d23)) - (d53 * d23)) - (d62 * d24)) + (d63 * d24)) / dM, ((((((d42 * d22) - (d22 * d43)) - (d56 * d23)) + (d23 * d57)) + (d64 * d24)) - (d24 * d65)) / dM, ((((((d43 * d18) - (d42 * d18)) + (d56 * d19)) - (d57 * d19)) - (d64 * d20)) + (d65 * d20)) / dM};
    }

    private final boolean o(double d10) {
        return !Double.isNaN(d10) && Math.abs(d10) < 1.0E-5d;
    }

    public static final void p(double[] dArr, double[] dArr2, double[] dArr3) {
        p026bb.n.g(dArr, "out");
        p026bb.n.g(dArr2, "a");
        p026bb.n.g(dArr3, "b");
        double d10 = dArr2[0];
        double d11 = dArr2[1];
        double d12 = dArr2[2];
        double d13 = dArr2[3];
        double d14 = dArr2[4];
        double d15 = dArr2[5];
        double d16 = dArr2[6];
        double d17 = dArr2[7];
        double d18 = dArr2[8];
        double d19 = dArr2[9];
        double d20 = dArr2[10];
        double d21 = dArr2[11];
        double d22 = dArr2[12];
        double d23 = dArr2[13];
        double d24 = dArr2[14];
        double d25 = dArr2[15];
        double d26 = dArr3[0];
        double d27 = dArr3[1];
        double d28 = dArr3[2];
        double d29 = dArr3[3];
        dArr[0] = (d26 * d10) + (d27 * d14) + (d28 * d18) + (d29 * d22);
        dArr[1] = (d26 * d11) + (d27 * d15) + (d28 * d19) + (d29 * d23);
        dArr[2] = (d26 * d12) + (d27 * d16) + (d28 * d20) + (d29 * d24);
        dArr[3] = (d26 * d13) + (d27 * d17) + (d28 * d21) + (d29 * d25);
        double d30 = dArr3[4];
        double d31 = dArr3[5];
        double d32 = dArr3[6];
        double d33 = dArr3[7];
        dArr[4] = (d30 * d10) + (d31 * d14) + (d32 * d18) + (d33 * d22);
        dArr[5] = (d30 * d11) + (d31 * d15) + (d32 * d19) + (d33 * d23);
        dArr[6] = (d30 * d12) + (d31 * d16) + (d32 * d20) + (d33 * d24);
        dArr[7] = (d30 * d13) + (d31 * d17) + (d32 * d21) + (d33 * d25);
        double d34 = dArr3[8];
        double d35 = dArr3[9];
        double d36 = dArr3[10];
        double d37 = dArr3[11];
        dArr[8] = (d34 * d10) + (d35 * d14) + (d36 * d18) + (d37 * d22);
        dArr[9] = (d34 * d11) + (d35 * d15) + (d36 * d19) + (d37 * d23);
        dArr[10] = (d34 * d12) + (d35 * d16) + (d36 * d20) + (d37 * d24);
        dArr[11] = (d34 * d13) + (d35 * d17) + (d36 * d21) + (d37 * d25);
        double d38 = dArr3[12];
        double d39 = dArr3[13];
        double d40 = dArr3[14];
        double d41 = dArr3[15];
        dArr[12] = (d10 * d38) + (d14 * d39) + (d18 * d40) + (d22 * d41);
        dArr[13] = (d11 * d38) + (d15 * d39) + (d19 * d40) + (d23 * d41);
        dArr[14] = (d12 * d38) + (d16 * d39) + (d20 * d40) + (d24 * d41);
        dArr[15] = (d38 * d13) + (d39 * d17) + (d40 * d21) + (d41 * d25);
    }

    public static final void q(double[] dArr, double[] dArr2, double[] dArr3) {
        p026bb.n.g(dArr, "v");
        p026bb.n.g(dArr2, "m");
        p026bb.n.g(dArr3, "result");
        double d10 = dArr[0];
        double d11 = dArr[1];
        double d12 = dArr[2];
        double d13 = dArr[3];
        dArr3[0] = (dArr2[0] * d10) + (dArr2[4] * d11) + (dArr2[8] * d12) + (dArr2[12] * d13);
        dArr3[1] = (dArr2[1] * d10) + (dArr2[5] * d11) + (dArr2[9] * d12) + (dArr2[13] * d13);
        dArr3[2] = (dArr2[2] * d10) + (dArr2[6] * d11) + (dArr2[10] * d12) + (dArr2[14] * d13);
        dArr3[3] = (d10 * dArr2[3]) + (d11 * dArr2[7]) + (d12 * dArr2[11]) + (d13 * dArr2[15]);
    }

    public static final void r(double[] dArr) {
        p026bb.n.g(dArr, "matrix");
        dArr[14] = 0.0d;
        dArr[13] = 0.0d;
        dArr[12] = 0.0d;
        dArr[11] = 0.0d;
        dArr[9] = 0.0d;
        dArr[8] = 0.0d;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[4] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[15] = 1.0d;
        dArr[10] = 1.0d;
        dArr[5] = 1.0d;
        dArr[0] = 1.0d;
    }

    public static final double s(double d10) {
        return Math.round(d10 * 1000.0d) * 0.001d;
    }

    public static final double[] t(double[] dArr) {
        p026bb.n.g(dArr, "m");
        return new double[]{dArr[0], dArr[4], dArr[8], dArr[12], dArr[1], dArr[5], dArr[9], dArr[13], dArr[2], dArr[6], dArr[10], dArr[14], dArr[3], dArr[7], dArr[11], dArr[15]};
    }

    public static final double[] u(double[] dArr, double[] dArr2, double d10, double d11) {
        p026bb.n.g(dArr, "a");
        p026bb.n.g(dArr2, "b");
        return new double[]{(dArr[0] * d10) + (dArr2[0] * d11), (dArr[1] * d10) + (dArr2[1] * d11), (d10 * dArr[2]) + (d11 * dArr2[2])};
    }

    public static final double[] v(double[] dArr, double[] dArr2) {
        p026bb.n.g(dArr, "a");
        p026bb.n.g(dArr2, "b");
        double d10 = dArr[1];
        double d11 = dArr2[2];
        double d12 = dArr[2];
        double d13 = dArr2[1];
        double d14 = dArr2[0];
        double d15 = dArr[0];
        return new double[]{(d10 * d11) - (d12 * d13), (d12 * d14) - (d11 * d15), (d15 * d13) - (d10 * d14)};
    }

    public static final double w(double[] dArr, double[] dArr2) {
        p026bb.n.g(dArr, "a");
        p026bb.n.g(dArr2, "b");
        return (dArr[0] * dArr2[0]) + (dArr[1] * dArr2[1]) + (dArr[2] * dArr2[2]);
    }

    public static final double x(double[] dArr) {
        p026bb.n.g(dArr, "a");
        double d10 = dArr[0];
        double d11 = dArr[1];
        double d12 = (d10 * d10) + (d11 * d11);
        double d13 = dArr[2];
        return Math.sqrt(d12 + (d13 * d13));
    }

    public static final double[] y(double[] dArr, double d10) {
        p026bb.n.g(dArr, "vector");
        double d11 = 1;
        if (f29932a.o(d10)) {
            d10 = x(dArr);
        }
        double d12 = d11 / d10;
        return new double[]{dArr[0] * d12, dArr[1] * d12, dArr[2] * d12};
    }
}
