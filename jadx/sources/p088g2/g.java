package p088g2;

import G1.AbstractC0895q;
import G1.C0894p;
import android.opengl.GLES20;
import android.util.Log;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f35687j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float[] f35688k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f35689l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f35690m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f35691n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f35692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f35693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f35694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0894p f35695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f35700i;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f35701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f35702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f35703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f35704d;

        public a(e.b bVar) {
            this.f35701a = bVar.a();
            this.f35702b = AbstractC0895q.e(bVar.f35685c);
            this.f35703c = AbstractC0895q.e(bVar.f35686d);
            int i10 = bVar.f35684b;
            if (i10 == 1) {
                this.f35704d = 5;
            } else if (i10 != 2) {
                this.f35704d = 4;
            } else {
                this.f35704d = 6;
            }
        }
    }

    g() {
    }

    public static boolean c(e eVar) {
        e.a aVar = eVar.f35678a;
        e.a aVar2 = eVar.f35679b;
        return aVar.b() == 1 && aVar.a(0).f35683a == 0 && aVar2.b() == 1 && aVar2.a(0).f35683a == 0;
    }

    public void a(int i10, float[] fArr, boolean z10) {
        float[] fArr2;
        a aVar = z10 ? this.f35694c : this.f35693b;
        if (aVar == null) {
            return;
        }
        int i11 = this.f35692a;
        if (i11 == 1) {
            fArr2 = z10 ? f35689l : f35688k;
        } else if (i11 == 2) {
            fArr2 = z10 ? f35691n : f35690m;
        } else {
            fArr2 = f35687j;
        }
        GLES20.glUniformMatrix3fv(this.f35697f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f35696e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f35700i, 0);
        try {
            AbstractC0895q.b();
        } catch (AbstractC0895q.a e10) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e10);
        }
        GLES20.glVertexAttribPointer(this.f35698g, 3, 5126, false, 12, (Buffer) aVar.f35702b);
        try {
            AbstractC0895q.b();
        } catch (AbstractC0895q.a e11) {
            Log.e("ProjectionRenderer", "Failed to load position data", e11);
        }
        GLES20.glVertexAttribPointer(this.f35699h, 2, 5126, false, 8, (Buffer) aVar.f35703c);
        try {
            AbstractC0895q.b();
        } catch (AbstractC0895q.a e12) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e12);
        }
        GLES20.glDrawArrays(aVar.f35704d, 0, aVar.f35701a);
        try {
            AbstractC0895q.b();
        } catch (AbstractC0895q.a e13) {
            Log.e("ProjectionRenderer", "Failed to render", e13);
        }
    }

    public void b() {
        try {
            C0894p c0894p = new C0894p("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f35695d = c0894p;
            this.f35696e = c0894p.j("uMvpMatrix");
            this.f35697f = this.f35695d.j("uTexMatrix");
            this.f35698g = this.f35695d.e("aPosition");
            this.f35699h = this.f35695d.e("aTexCoords");
            this.f35700i = this.f35695d.j("uTexture");
        } catch (AbstractC0895q.a e10) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }

    public void d(e eVar) {
        if (c(eVar)) {
            this.f35692a = eVar.f35680c;
            a aVar = new a(eVar.f35678a.a(0));
            this.f35693b = aVar;
            if (!eVar.f35681d) {
                aVar = new a(eVar.f35679b.a(0));
            }
            this.f35694c = aVar;
        }
    }
}
