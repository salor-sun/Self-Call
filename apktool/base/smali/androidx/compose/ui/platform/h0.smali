.class final Landroidx/compose/ui/platform/h0;
.super Landroidx/compose/ui/e$c;
.source "SourceFile"

# interfaces
.implements Ls0/a;


# instance fields
.field private E:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/e$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/h0;->E:Landroid/view/ViewGroup;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A0(Lm0/i;Lab/a;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p1}, Lm0/j;->e(Lm0/i;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p2}, Lab/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LZ/g;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, LZ/g;->n(J)LZ/g;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object p2, p0, Landroidx/compose/ui/platform/h0;->E:Landroid/view/ViewGroup;

    .line 22
    .line 23
    invoke-static {p1}, La0/s0;->b(LZ/g;)Landroid/graphics/Rect;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 p3, 0x0

    .line 28
    invoke-virtual {p2, p1, p3}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;Z)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    sget-object p1, LMa/D;->a:LMa/D;

    .line 32
    .line 33
    return-object p1
.end method

.method public final M1(Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/h0;->E:Landroid/view/ViewGroup;

    .line 2
    .line 3
    return-void
.end method
