package G1;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: G1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0894p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f6192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f6193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f6194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f6195e;

    /* JADX INFO: renamed from: G1.p$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6197b;

        private a(String str, int i10) {
            this.f6196a = str;
            this.f6197b = i10;
        }

        public static a a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, C0894p.h(bArr));
            return new a(str, C0894p.f(i10, str));
        }
    }

    /* JADX INFO: renamed from: G1.p$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f6200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f6201d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f6202e = new int[4];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f6203f = 9729;

        private b(String str, int i10, int i11) {
            this.f6198a = str;
            this.f6199b = i10;
            this.f6200c = i11;
        }

        public static b a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, C0894p.h(bArr));
            return new b(str, C0894p.i(i10, str), iArr2[0]);
        }
    }

    public C0894p(String str, String str2) throws AbstractC0895q.a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f6191a = iGlCreateProgram;
        AbstractC0895q.b();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        AbstractC0895q.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f6194d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f6192b = new a[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            a aVarA = a.a(this.f6191a, i10);
            this.f6192b[i10] = aVarA;
            this.f6194d.put(aVarA.f6196a, aVarA);
        }
        this.f6195e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f6191a, 35718, iArr3, 0);
        this.f6193c = new b[iArr3[0]];
        for (int i11 = 0; i11 < iArr3[0]; i11++) {
            b bVarA = b.a(this.f6191a, i11);
            this.f6193c[i11] = bVarA;
            this.f6195e.put(bVarA.f6198a, bVarA);
        }
        AbstractC0895q.b();
    }

    private static void d(int i10, int i11, String str) throws AbstractC0895q.a {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        AbstractC0895q.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        AbstractC0895q.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    private int g(String str) {
        return f(this.f6191a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    public int e(String str) throws AbstractC0895q.a {
        int iG = g(str);
        GLES20.glEnableVertexAttribArray(iG);
        AbstractC0895q.b();
        return iG;
    }

    public int j(String str) {
        return i(this.f6191a, str);
    }
}
