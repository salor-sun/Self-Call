.class final Landroidx/compose/ui/focus/q$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/focus/q;->l(Landroidx/compose/ui/focus/k;LZ/g;ILkotlin/jvm/functions/Function1;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/focus/k;

.field final synthetic s:Landroidx/compose/ui/focus/k;

.field final synthetic t:LZ/g;

.field final synthetic u:I

.field final synthetic v:Lkotlin/jvm/functions/Function1;


# direct methods
.method constructor <init>(Landroidx/compose/ui/focus/k;Landroidx/compose/ui/focus/k;LZ/g;ILkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/focus/q$b;->r:Landroidx/compose/ui/focus/k;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/ui/focus/q$b;->s:Landroidx/compose/ui/focus/k;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/ui/focus/q$b;->t:LZ/g;

    .line 6
    .line 7
    iput p4, p0, Landroidx/compose/ui/focus/q$b;->u:I

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/ui/focus/q$b;->v:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lm0/c$a;)Ljava/lang/Boolean;
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/q$b;->r:Landroidx/compose/ui/focus/k;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/compose/ui/focus/q$b;->s:Landroidx/compose/ui/focus/k;

    .line 4
    .line 5
    invoke-static {v1}, Lo0/k;->m(Lo0/j;)Lo0/n0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lo0/n0;->getFocusOwner()LY/j;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, LY/j;->g()Landroidx/compose/ui/focus/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/q$b;->s:Landroidx/compose/ui/focus/k;

    .line 23
    .line 24
    iget-object v1, p0, Landroidx/compose/ui/focus/q$b;->t:LZ/g;

    .line 25
    .line 26
    iget v2, p0, Landroidx/compose/ui/focus/q$b;->u:I

    .line 27
    .line 28
    iget-object v3, p0, Landroidx/compose/ui/focus/q$b;->v:Lkotlin/jvm/functions/Function1;

    .line 29
    .line 30
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/focus/q;->a(Landroidx/compose/ui/focus/k;LZ/g;ILkotlin/jvm/functions/Function1;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    invoke-interface {p1}, Lm0/c$a;->a()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p1, 0x0

    .line 48
    return-object p1

    .line 49
    :cond_2
    :goto_0
    return-object v1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/ui/focus/q$b;->a(Lm0/c$a;)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
