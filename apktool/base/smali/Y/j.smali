.class public interface abstract LY/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY/h;


# direct methods
.method public static synthetic d(LY/j;Landroid/view/KeyEvent;Lab/a;ILjava/lang/Object;)Z
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p2, LY/j$a;->r:LY/j$a;

    .line 8
    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, LY/j;->c(Landroid/view/KeyEvent;Lab/a;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method


# virtual methods
.method public abstract a(Landroidx/compose/ui/focus/b;LZ/g;)Z
.end method

.method public abstract b()V
.end method

.method public abstract c(Landroid/view/KeyEvent;Lab/a;)Z
.end method

.method public abstract e(Lk0/b;Lab/a;)Z
.end method

.method public abstract f(Landroid/view/KeyEvent;)Z
.end method

.method public abstract g()Landroidx/compose/ui/focus/k;
.end method

.method public abstract h(Landroidx/compose/ui/focus/k;)V
.end method

.method public abstract i()V
.end method

.method public abstract j()Landroidx/compose/ui/e;
.end method

.method public abstract k(LY/d;)V
.end method

.method public abstract l()Z
.end method

.method public abstract m(ZZZI)Z
.end method

.method public abstract n()LY/n;
.end method

.method public abstract o()LZ/g;
.end method

.method public abstract p(Landroidx/compose/ui/focus/k;)V
.end method

.method public abstract q()V
.end method

.method public abstract r(Lg0/c;Lab/a;)Z
.end method

.method public abstract s(ILZ/g;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;
.end method

.method public abstract t()Lq/L;
.end method
