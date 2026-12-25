package p169m;

import Z0.b;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.AbstractC1736b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f39154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f39155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f39156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f39157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f39158g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f39160i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f39162k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f39163l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f39164m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f39165n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f39166o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f39159h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39161j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f39167p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f39168q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f39169r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f39170s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f39171t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f39163l = context;
        this.f39152a = i11;
        this.f39153b = i10;
        this.f39154c = i13;
        this.f39155d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f39162k;
        if (drawable != null) {
            if (this.f39169r || this.f39170s) {
                Drawable drawableR = Y0.a.r(drawable);
                this.f39162k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f39162k = drawableMutate;
                if (this.f39169r) {
                    Y0.a.o(drawableMutate, this.f39167p);
                }
                if (this.f39170s) {
                    Y0.a.p(this.f39162k, this.f39168q);
                }
            }
        }
    }

    @Override // Z0.b
    public AbstractC1736b a() {
        return null;
    }

    @Override // Z0.b
    public b b(AbstractC1736b abstractC1736b) {
        throw new UnsupportedOperationException();
    }

    @Override // Z0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // Z0.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // Z0.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // Z0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // Z0.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // Z0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // Z0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f39161j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f39160i;
    }

    @Override // Z0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f39165n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f39153b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f39162k;
    }

    @Override // Z0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f39167p;
    }

    @Override // Z0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f39168q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f39157f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f39152a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // Z0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f39159h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f39158g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f39154c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f39155d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f39156e;
        return charSequence != null ? charSequence : this.f39155d;
    }

    @Override // Z0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f39166o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // Z0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f39171t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f39171t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f39171t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f39171t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f39160i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f39171t = (z10 ? 1 : 0) | (this.f39171t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f39171t = (z10 ? 2 : 0) | (this.f39171t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f39171t = (z10 ? 16 : 0) | (this.f39171t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f39162k = drawable;
        c();
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f39167p = colorStateList;
        this.f39169r = true;
        c();
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f39168q = mode;
        this.f39170s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f39157f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f39158g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f39164m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f39158g = c10;
        this.f39160i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f39155d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f39156e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f39171t = (this.f39171t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f39160i = Character.toLowerCase(c10);
        this.f39161j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public b setContentDescription(CharSequence charSequence) {
        this.f39165n = charSequence;
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f39158g = c10;
        this.f39159h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f39155d = this.f39163l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public b setTooltipText(CharSequence charSequence) {
        this.f39166o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f39162k = V0.b.d(this.f39163l, i10);
        c();
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f39158g = c10;
        this.f39159h = KeyEvent.normalizeMetaState(i10);
        this.f39160i = Character.toLowerCase(c11);
        this.f39161j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // Z0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }
}
