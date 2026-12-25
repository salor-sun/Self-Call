package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class b0 extends p143k1.c implements View.OnClickListener {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final SearchView f21111B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final SearchableInfo f21112C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Context f21113D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final WeakHashMap f21114E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final int f21115F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f21116G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f21117H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private ColorStateList f21118I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f21119J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f21120K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f21121L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f21122M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f21123N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f21124O;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f21125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f21126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f21127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f21128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f21129e;

        public a(View view) {
            this.f21125a = (TextView) view.findViewById(R.id.text1);
            this.f21126b = (TextView) view.findViewById(R.id.text2);
            this.f21127c = (ImageView) view.findViewById(R.id.icon1);
            this.f21128d = (ImageView) view.findViewById(R.id.icon2);
            this.f21129e = (ImageView) view.findViewById(p099h.f.f36233r);
        }
    }

    public b0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f21116G = false;
        this.f21117H = 1;
        this.f21119J = -1;
        this.f21120K = -1;
        this.f21121L = -1;
        this.f21122M = -1;
        this.f21123N = -1;
        this.f21124O = -1;
        this.f21111B = searchView;
        this.f21112C = searchableInfo;
        this.f21115F = searchView.getSuggestionCommitIconResId();
        this.f21113D = context;
        this.f21114E = weakHashMap;
    }

    private void A(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable j(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f21114E.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence k(CharSequence charSequence) {
        if (this.f21118I == null) {
            TypedValue typedValue = new TypedValue();
            this.f21113D.getTheme().resolveAttribute(p099h.a.f36103K, typedValue, true);
            this.f21118I = this.f21113D.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f21118I, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable l(ComponentName componentName) {
        PackageManager packageManager = this.f21113D.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("SuggestionsAdapter", e10.toString());
            return null;
        }
    }

    private Drawable m(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f21114E.containsKey(strFlattenToShortString)) {
            Drawable drawableL = l(componentName);
            this.f21114E.put(strFlattenToShortString, drawableL != null ? drawableL.getConstantState() : null);
            return drawableL;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f21114E.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f21113D.getResources());
    }

    public static String n(Cursor cursor, String str) {
        return v(cursor, cursor.getColumnIndex(str));
    }

    private Drawable o() {
        Drawable drawableM = m(this.f21112C.getSearchActivity());
        return drawableM != null ? drawableM : this.f21113D.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable p(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return q(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f21113D.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException e10) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e10);
                    return drawableCreateFromStream;
                }
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e11) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e11);
                }
                throw th;
            }
        } catch (FileNotFoundException e12) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
        return null;
    }

    private Drawable r(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f21113D.getPackageName() + "/" + i10;
            Drawable drawableJ = j(str2);
            if (drawableJ != null) {
                return drawableJ;
            }
            Drawable drawableD = V0.b.d(this.f21113D, i10);
            z(str2, drawableD);
            return drawableD;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableJ2 = j(str);
            if (drawableJ2 != null) {
                return drawableJ2;
            }
            Drawable drawableP = p(Uri.parse(str));
            z(str, drawableP);
            return drawableP;
        }
    }

    private Drawable s(Cursor cursor) {
        int i10 = this.f21122M;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableR = r(cursor.getString(i10));
        return drawableR != null ? drawableR : o();
    }

    private Drawable t(Cursor cursor) {
        int i10 = this.f21123N;
        if (i10 == -1) {
            return null;
        }
        return r(cursor.getString(i10));
    }

    private static String v(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    private void x(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void y(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private void z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f21114E.put(str, drawable.getConstantState());
        }
    }

    @Override // p143k1.a, k1.b.a
    public void a(Cursor cursor) {
        if (this.f21116G) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f21119J = cursor.getColumnIndex("suggest_text_1");
                this.f21120K = cursor.getColumnIndex("suggest_text_2");
                this.f21121L = cursor.getColumnIndex("suggest_text_2_url");
                this.f21122M = cursor.getColumnIndex("suggest_icon_1");
                this.f21123N = cursor.getColumnIndex("suggest_icon_2");
                this.f21124O = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e10);
        }
    }

    @Override // k1.b.a
    public Cursor b(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f21111B.getVisibility() == 0 && this.f21111B.getWindowVisibility() == 0) {
            try {
                Cursor cursorU = u(this.f21112C, string, 50);
                if (cursorU != null) {
                    cursorU.getCount();
                    return cursorU;
                }
            } catch (RuntimeException e10) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e10);
            }
        }
        return null;
    }

    @Override // p143k1.a, k1.b.a
    public CharSequence convertToString(Cursor cursor) {
        String strN;
        String strN2;
        if (cursor == null) {
            return null;
        }
        String strN3 = n(cursor, "suggest_intent_query");
        if (strN3 != null) {
            return strN3;
        }
        if (this.f21112C.shouldRewriteQueryFromData() && (strN2 = n(cursor, "suggest_intent_data")) != null) {
            return strN2;
        }
        if (!this.f21112C.shouldRewriteQueryFromText() || (strN = n(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strN;
    }

    @Override // p143k1.a
    public void d(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.f21124O;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.f21125a != null) {
            y(aVar.f21125a, v(cursor, this.f21119J));
        }
        if (aVar.f21126b != null) {
            String strV = v(cursor, this.f21121L);
            CharSequence charSequenceK = strV != null ? k(strV) : v(cursor, this.f21120K);
            if (TextUtils.isEmpty(charSequenceK)) {
                TextView textView = aVar.f21125a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f21125a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f21125a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f21125a.setMaxLines(1);
                }
            }
            y(aVar.f21126b, charSequenceK);
        }
        ImageView imageView = aVar.f21127c;
        if (imageView != null) {
            x(imageView, s(cursor), 4);
        }
        ImageView imageView2 = aVar.f21128d;
        if (imageView2 != null) {
            x(imageView2, t(cursor), 8);
        }
        int i12 = this.f21117H;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            aVar.f21129e.setVisibility(8);
            return;
        }
        aVar.f21129e.setVisibility(0);
        aVar.f21129e.setTag(aVar.f21125a.getText());
        aVar.f21129e.setOnClickListener(this);
    }

    @Override // p143k1.c, p143k1.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewG = super.g(context, cursor, viewGroup);
        viewG.setTag(new a(viewG));
        ((ImageView) viewG.findViewById(p099h.f.f36233r)).setImageResource(this.f21115F);
        return viewG;
    }

    @Override // p143k1.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewF = f(this.f21113D, c(), viewGroup);
            if (viewF != null) {
                ((a) viewF.getTag()).f21125a.setText(e10.toString());
            }
            return viewF;
        }
    }

    @Override // p143k1.a, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewG = g(this.f21113D, c(), viewGroup);
            if (viewG != null) {
                ((a) viewG.getTag()).f21125a.setText(e10.toString());
            }
            return viewG;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        A(c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        A(c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f21111B.S((CharSequence) tag);
        }
    }

    Drawable q(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f21113D.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor u(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f21113D.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void w(int i10) {
        this.f21117H = i10;
    }
}
