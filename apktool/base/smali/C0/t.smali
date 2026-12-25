.class public final LC0/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC0/s;


# instance fields
.field private final a:Landroid/view/View;

.field private final b:Lkotlin/Lazy;

.field private final c:Landroidx/core/view/O;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC0/t;->a:Landroid/view/View;

    .line 5
    .line 6
    sget-object v0, LMa/m;->s:LMa/m;

    .line 7
    .line 8
    new-instance v1, LC0/t$a;

    .line 9
    .line 10
    invoke-direct {v1, p0}, LC0/t$a;-><init>(LC0/t;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LC0/t;->b:Lkotlin/Lazy;

    .line 18
    .line 19
    new-instance v0, Landroidx/core/view/O;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Landroidx/core/view/O;-><init>(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LC0/t;->c:Landroidx/core/view/O;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic a(LC0/t;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/t;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method private final d()Landroid/view/inputmethod/InputMethodManager;
    .locals 1

    .line 1
    iget-object v0, p0, LC0/t;->b:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public b()Z
    .locals 2

    .line 1
    invoke-direct {p0}, LC0/t;->d()Landroid/view/inputmethod/InputMethodManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LC0/t;->a:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/inputmethod/InputMethodManager;->isActive(Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public c(Landroid/view/inputmethod/CursorAnchorInfo;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LC0/t;->d()Landroid/view/inputmethod/InputMethodManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LC0/t;->a:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Landroid/view/inputmethod/InputMethodManager;->updateCursorAnchorInfo(Landroid/view/View;Landroid/view/inputmethod/CursorAnchorInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
