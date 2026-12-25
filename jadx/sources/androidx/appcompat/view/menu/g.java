package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC1736b;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Z0.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private View f20599A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC1736b f20600B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private MenuItem.OnActionExpandListener f20601C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f20603E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f20608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f20609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f20610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f20611h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f20613j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f20615l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    e f20617n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f20618o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f20619p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f20620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f20621r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f20622s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f20629z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f20612i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20614k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20616m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f20623t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f20624u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f20625v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20626w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f20627x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f20628y = 16;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f20602D = false;

    class a implements AbstractC1736b.InterfaceC0319b {
        a() {
        }

        @Override // androidx.core.view.AbstractC1736b.InterfaceC0319b
        public void onActionProviderVisibilityChanged(boolean z10) {
            g gVar = g.this;
            gVar.f20617n.M(gVar);
        }
    }

    g(e eVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f20617n = eVar;
        this.f20604a = i11;
        this.f20605b = i10;
        this.f20606c = i12;
        this.f20607d = i13;
        this.f20608e = charSequence;
        this.f20629z = i14;
    }

    private static void d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f20627x && (this.f20625v || this.f20626w)) {
            drawable = Y0.a.r(drawable).mutate();
            if (this.f20625v) {
                Y0.a.o(drawable, this.f20623t);
            }
            if (this.f20626w) {
                Y0.a.p(drawable, this.f20624u);
            }
            this.f20627x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f20617n.K() && g() != 0;
    }

    public boolean B() {
        return (this.f20629z & 4) == 4;
    }

    @Override // Z0.b
    public AbstractC1736b a() {
        return this.f20600B;
    }

    @Override // Z0.b
    public Z0.b b(AbstractC1736b abstractC1736b) {
        AbstractC1736b abstractC1736b2 = this.f20600B;
        if (abstractC1736b2 != null) {
            abstractC1736b2.g();
        }
        this.f20599A = null;
        this.f20600B = abstractC1736b;
        this.f20617n.N(true);
        AbstractC1736b abstractC1736b3 = this.f20600B;
        if (abstractC1736b3 != null) {
            abstractC1736b3.i(new a());
        }
        return this;
    }

    public void c() {
        this.f20617n.L(this);
    }

    @Override // Z0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f20629z & 8) == 0) {
            return false;
        }
        if (this.f20599A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f20601C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f20617n.f(this);
        }
        return false;
    }

    @Override // Z0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f20601C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f20617n.m(this);
        }
        return false;
    }

    public int f() {
        return this.f20607d;
    }

    char g() {
        return this.f20617n.J() ? this.f20613j : this.f20611h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // Z0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f20599A;
        if (view != null) {
            return view;
        }
        AbstractC1736b abstractC1736b = this.f20600B;
        if (abstractC1736b == null) {
            return null;
        }
        View viewC = abstractC1736b.c(this);
        this.f20599A = viewC;
        return viewC;
    }

    @Override // Z0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f20614k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f20613j;
    }

    @Override // Z0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f20621r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f20605b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f20615l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f20616m == 0) {
            return null;
        }
        Drawable drawableB = p113i.a.b(this.f20617n.w(), this.f20616m);
        this.f20616m = 0;
        this.f20615l = drawableB;
        return e(drawableB);
    }

    @Override // Z0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f20623t;
    }

    @Override // Z0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f20624u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f20610g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f20604a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f20603E;
    }

    @Override // Z0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f20612i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f20611h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f20606c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f20618o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f20608e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f20609f;
        return charSequence != null ? charSequence : this.f20608e;
    }

    @Override // Z0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f20622s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f20617n.w().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f20617n.w()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(p099h.h.f36274m));
        }
        int i10 = this.f20617n.J() ? this.f20614k : this.f20612i;
        d(sb2, i10, 65536, resources.getString(p099h.h.f36270i));
        d(sb2, i10, 4096, resources.getString(p099h.h.f36266e));
        d(sb2, i10, 2, resources.getString(p099h.h.f36265d));
        d(sb2, i10, 1, resources.getString(p099h.h.f36271j));
        d(sb2, i10, 4, resources.getString(p099h.h.f36273l));
        d(sb2, i10, 8, resources.getString(p099h.h.f36269h));
        if (cG == '\b') {
            sb2.append(resources.getString(p099h.h.f36267f));
        } else if (cG == '\n') {
            sb2.append(resources.getString(p099h.h.f36268g));
        } else if (cG != ' ') {
            sb2.append(cG);
        } else {
            sb2.append(resources.getString(p099h.h.f36272k));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f20618o != null;
    }

    CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.f()) ? getTitle() : getTitleCondensed();
    }

    @Override // Z0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f20602D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f20628y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f20628y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f20628y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC1736b abstractC1736b = this.f20600B;
        if (abstractC1736b == null || !abstractC1736b.f()) {
            return (this.f20628y & 8) == 0;
        }
        return (this.f20628y & 8) == 0 && this.f20600B.b();
    }

    public boolean j() {
        AbstractC1736b abstractC1736b;
        if ((this.f20629z & 8) != 0) {
            if (this.f20599A == null && (abstractC1736b = this.f20600B) != null) {
                this.f20599A = abstractC1736b.c(this);
            }
            if (this.f20599A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f20620q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f20617n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f20619p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f20610g != null) {
            try {
                this.f20617n.w().startActivity(this.f20610g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        AbstractC1736b abstractC1736b = this.f20600B;
        return abstractC1736b != null && abstractC1736b.d();
    }

    public boolean l() {
        return (this.f20628y & 32) == 32;
    }

    public boolean m() {
        return (this.f20628y & 4) != 0;
    }

    public boolean n() {
        return (this.f20629z & 1) == 1;
    }

    public boolean o() {
        return (this.f20629z & 2) == 2;
    }

    @Override // Z0.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Z0.b setActionView(int i10) {
        Context contextW = this.f20617n.w();
        setActionView(LayoutInflater.from(contextW).inflate(i10, (ViewGroup) new LinearLayout(contextW), false));
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Z0.b setActionView(View view) {
        int i10;
        this.f20599A = view;
        this.f20600B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f20604a) > 0) {
            view.setId(i10);
        }
        this.f20617n.L(this);
        return this;
    }

    public void r(boolean z10) {
        this.f20602D = z10;
        this.f20617n.N(false);
    }

    void s(boolean z10) {
        int i10 = this.f20628y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f20628y = i11;
        if (i10 != i11) {
            this.f20617n.N(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f20613j == c10) {
            return this;
        }
        this.f20613j = Character.toLowerCase(c10);
        this.f20617n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f20628y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f20628y = i11;
        if (i10 != i11) {
            this.f20617n.N(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f20628y & 4) != 0) {
            this.f20617n.Y(this);
            return this;
        }
        s(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f20628y |= 16;
        } else {
            this.f20628y &= -17;
        }
        this.f20617n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f20616m = 0;
        this.f20615l = drawable;
        this.f20627x = true;
        this.f20617n.N(false);
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f20623t = colorStateList;
        this.f20625v = true;
        this.f20627x = true;
        this.f20617n.N(false);
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f20624u = mode;
        this.f20626w = true;
        this.f20627x = true;
        this.f20617n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f20610g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f20611h == c10) {
            return this;
        }
        this.f20611h = c10;
        this.f20617n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f20601C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f20620q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f20611h = c10;
        this.f20613j = Character.toLowerCase(c11);
        this.f20617n.N(false);
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f20629z = i10;
        this.f20617n.L(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f20608e = charSequence;
        this.f20617n.N(false);
        m mVar = this.f20618o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f20609f = charSequence;
        this.f20617n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f20617n.M(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f20628y = (z10 ? 4 : 0) | (this.f20628y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f20608e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f20628y |= 32;
        } else {
            this.f20628y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f20603E = contextMenuInfo;
    }

    @Override // Z0.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Z0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(m mVar) {
        this.f20618o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z10) {
        int i10 = this.f20628y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f20628y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f20617n.C();
    }

    @Override // android.view.MenuItem
    public Z0.b setContentDescription(CharSequence charSequence) {
        this.f20621r = charSequence;
        this.f20617n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public Z0.b setTooltipText(CharSequence charSequence) {
        this.f20622s = charSequence;
        this.f20617n.N(false);
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f20613j == c10 && this.f20614k == i10) {
            return this;
        }
        this.f20613j = Character.toLowerCase(c10);
        this.f20614k = KeyEvent.normalizeMetaState(i10);
        this.f20617n.N(false);
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f20611h == c10 && this.f20612i == i10) {
            return this;
        }
        this.f20611h = c10;
        this.f20612i = KeyEvent.normalizeMetaState(i10);
        this.f20617n.N(false);
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f20611h = c10;
        this.f20612i = KeyEvent.normalizeMetaState(i10);
        this.f20613j = Character.toLowerCase(c11);
        this.f20614k = KeyEvent.normalizeMetaState(i11);
        this.f20617n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f20615l = null;
        this.f20616m = i10;
        this.f20627x = true;
        this.f20617n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f20617n.w().getString(i10));
    }
}
