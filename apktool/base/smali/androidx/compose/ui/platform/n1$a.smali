.class final Landroidx/compose/ui/platform/n1$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/n1;->k(Lkotlin/jvm/functions/Function2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/platform/n1;

.field final synthetic s:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/n1;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/platform/n1$a;->r:Landroidx/compose/ui/platform/n1;

    iput-object p2, p0, Landroidx/compose/ui/platform/n1$a;->s:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/platform/AndroidComposeView$b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n1$a;->r:Landroidx/compose/ui/platform/n1;

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/n1;->C(Landroidx/compose/ui/platform/n1;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView$b;->a()Landroidx/lifecycle/r;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Landroidx/lifecycle/r;->y()Landroidx/lifecycle/k;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Landroidx/compose/ui/platform/n1$a;->r:Landroidx/compose/ui/platform/n1;

    .line 18
    .line 19
    iget-object v1, p0, Landroidx/compose/ui/platform/n1$a;->s:Lkotlin/jvm/functions/Function2;

    .line 20
    .line 21
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/n1;->F(Landroidx/compose/ui/platform/n1;Lkotlin/jvm/functions/Function2;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Landroidx/compose/ui/platform/n1$a;->r:Landroidx/compose/ui/platform/n1;

    .line 25
    .line 26
    invoke-static {v0}, Landroidx/compose/ui/platform/n1;->A(Landroidx/compose/ui/platform/n1;)Landroidx/lifecycle/k;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Landroidx/compose/ui/platform/n1$a;->r:Landroidx/compose/ui/platform/n1;

    .line 33
    .line 34
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/n1;->D(Landroidx/compose/ui/platform/n1;Landroidx/lifecycle/k;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Landroidx/compose/ui/platform/n1$a;->r:Landroidx/compose/ui/platform/n1;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroidx/lifecycle/k;->a(Landroidx/lifecycle/q;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-virtual {p1}, Landroidx/lifecycle/k;->b()Landroidx/lifecycle/k$b;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, Landroidx/lifecycle/k$b;->s:Landroidx/lifecycle/k$b;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroidx/lifecycle/k$b;->f(Landroidx/lifecycle/k$b;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    iget-object p1, p0, Landroidx/compose/ui/platform/n1$a;->r:Landroidx/compose/ui/platform/n1;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n1;->G()LG/x;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance v0, Landroidx/compose/ui/platform/n1$a$a;

    .line 62
    .line 63
    iget-object v1, p0, Landroidx/compose/ui/platform/n1$a;->r:Landroidx/compose/ui/platform/n1;

    .line 64
    .line 65
    iget-object v2, p0, Landroidx/compose/ui/platform/n1$a;->s:Lkotlin/jvm/functions/Function2;

    .line 66
    .line 67
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/platform/n1$a$a;-><init>(Landroidx/compose/ui/platform/n1;Lkotlin/jvm/functions/Function2;)V

    .line 68
    .line 69
    .line 70
    const v1, 0x4f523a4f

    .line 71
    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-static {v1, v2, v0}, LO/g;->c(IZLjava/lang/Object;)LO/b;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-interface {p1, v0}, LG/x;->k(Lkotlin/jvm/functions/Function2;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/platform/AndroidComposeView$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/n1$a;->a(Landroidx/compose/ui/platform/AndroidComposeView$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
