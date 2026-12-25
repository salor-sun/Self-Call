package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f23335k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f23337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f23338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f23339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f23342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f23343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f23344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f23345j;

    static class a {
        static int a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        static String b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        static int c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e12);
                return -1;
            }
        }

        static Uri d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        static Icon e(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f23336a) {
                case -1:
                    return (Icon) iconCompat.f23337b;
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f23337b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.e(), iconCompat.f23340e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f23337b, iconCompat.f23340e, iconCompat.f23341f);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f23337b);
                    break;
                case 5:
                    iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(IconCompat.a((Bitmap) iconCompat.f23337b, false)) : b.a((Bitmap) iconCompat.f23337b);
                    break;
                case 6:
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.g());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.g());
                        }
                        InputStream inputStreamH = iconCompat.h(context);
                        if (inputStreamH == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.g());
                        }
                        if (i10 < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(inputStreamH), false));
                        } else {
                            iconCreateWithBitmap = b.a(BitmapFactory.decodeStream(inputStreamH));
                        }
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f23342g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f23343h;
            if (mode != IconCompat.f23335k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    static class b {
        static Icon a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f23336a = -1;
        this.f23338c = null;
        this.f23339d = null;
        this.f23340e = 0;
        this.f23341f = 0;
        this.f23342g = null;
        this.f23343h = f23335k;
        this.f23344i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        p073f1.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f23337b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Resources resources, String str, int i10) {
        p073f1.c.c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f23340e = i10;
        if (resources != null) {
            try {
                iconCompat.f23337b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f23337b = str;
        }
        iconCompat.f23345j = str;
        return iconCompat;
    }

    private static String m(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public int d() {
        int i10 = this.f23336a;
        if (i10 == -1) {
            return a.a(this.f23337b);
        }
        if (i10 == 2) {
            return this.f23340e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String e() {
        int i10 = this.f23336a;
        if (i10 == -1) {
            return a.b(this.f23337b);
        }
        if (i10 == 2) {
            String str = this.f23345j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f23337b).split(":", -1)[0] : this.f23345j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int f() {
        int i10 = this.f23336a;
        return i10 == -1 ? a.c(this.f23337b) : i10;
    }

    public Uri g() {
        int i10 = this.f23336a;
        if (i10 == -1) {
            return a.d(this.f23337b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f23337b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream h(Context context) {
        Uri uriG = g();
        String scheme = uriG.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriG);
            } catch (Exception e10) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriG, e10);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f23337b));
        } catch (FileNotFoundException e11) {
            Log.w("IconCompat", "Unable to load image from path: " + uriG, e11);
            return null;
        }
    }

    public void i() {
        this.f23343h = PorterDuff.Mode.valueOf(this.f23344i);
        switch (this.f23336a) {
            case -1:
                Parcelable parcelable = this.f23339d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f23337b = parcelable;
                return;
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f23339d;
                if (parcelable2 != null) {
                    this.f23337b = parcelable2;
                    return;
                }
                byte[] bArr = this.f23338c;
                this.f23337b = bArr;
                this.f23336a = 3;
                this.f23340e = 0;
                this.f23341f = bArr.length;
                return;
            case 2:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 6:
                String str = new String(this.f23338c, Charset.forName("UTF-16"));
                this.f23337b = str;
                if (this.f23336a == 2 && this.f23345j == null) {
                    this.f23345j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f23337b = this.f23338c;
                return;
        }
    }

    public void j(boolean z10) {
        this.f23344i = this.f23343h.name();
        switch (this.f23336a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f23339d = (Parcelable) this.f23337b;
                return;
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.f23339d = (Parcelable) this.f23337b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f23337b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f23338c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f23338c = ((String) this.f23337b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f23338c = (byte[]) this.f23337b;
                return;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 6:
                this.f23338c = this.f23337b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Icon k() {
        return l(null);
    }

    public Icon l(Context context) {
        return a.e(this, context);
    }

    public String toString() {
        if (this.f23336a == -1) {
            return String.valueOf(this.f23337b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(m(this.f23336a));
        switch (this.f23336a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f23337b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f23337b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f23345j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(d())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f23340e);
                if (this.f23341f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f23341f);
                }
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f23337b);
                break;
        }
        if (this.f23342g != null) {
            sb2.append(" tint=");
            sb2.append(this.f23342g);
        }
        if (this.f23343h != f23335k) {
            sb2.append(" mode=");
            sb2.append(this.f23343h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    IconCompat(int i10) {
        this.f23338c = null;
        this.f23339d = null;
        this.f23340e = 0;
        this.f23341f = 0;
        this.f23342g = null;
        this.f23343h = f23335k;
        this.f23344i = null;
        this.f23336a = i10;
    }
}
