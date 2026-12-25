.class final LR8/m$f;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR8/m;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:LR8/m;

.field final synthetic w:I

.field final synthetic x:I

.field final synthetic y:Landroid/content/Intent;


# direct methods
.method constructor <init>(LR8/m;IILandroid/content/Intent;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR8/m$f;->v:LR8/m;

    .line 2
    .line 3
    iput p2, p0, LR8/m$f;->w:I

    .line 4
    .line 5
    iput p3, p0, LR8/m$f;->x:I

    .line 6
    .line 7
    iput-object p4, p0, LR8/m$f;->y:Landroid/content/Intent;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, LSa/m;-><init>(ILQa/e;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 6

    .line 1
    new-instance v0, LR8/m$f;

    .line 2
    .line 3
    iget-object v1, p0, LR8/m$f;->v:LR8/m;

    .line 4
    .line 5
    iget v2, p0, LR8/m$f;->w:I

    .line 6
    .line 7
    iget v3, p0, LR8/m$f;->x:I

    .line 8
    .line 9
    iget-object v4, p0, LR8/m$f;->y:Landroid/content/Intent;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LR8/m$f;-><init>(LR8/m;IILandroid/content/Intent;LQa/e;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LR8/m$f;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LR8/m$f;->v:LR8/m;

    .line 28
    .line 29
    invoke-static {p1}, LR8/m;->q(LR8/m;)Lxc/w;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput v2, p0, LR8/m$f;->u:I

    .line 34
    .line 35
    invoke-interface {p1, p0}, Lxc/V;->v0(LQa/e;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    :goto_0
    sget-object p1, LFa/a;->a:LFa/a;

    .line 43
    .line 44
    invoke-virtual {p1}, LFa/a;->a()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    iget-object p1, p0, LR8/m$f;->v:LR8/m;

    .line 51
    .line 52
    invoke-virtual {p1}, LR8/m;->A()Lcom/facebook/react/u;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lcom/facebook/react/u;->getReactInstanceManager()Lcom/facebook/react/I;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Lcom/facebook/react/I;->D()Lcom/facebook/react/bridge/ReactContext;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-nez p1, :cond_3

    .line 65
    .line 66
    new-instance p1, LR8/m$f$a;

    .line 67
    .line 68
    iget-object v0, p0, LR8/m$f;->v:LR8/m;

    .line 69
    .line 70
    iget v1, p0, LR8/m$f;->w:I

    .line 71
    .line 72
    iget v2, p0, LR8/m$f;->x:I

    .line 73
    .line 74
    iget-object v3, p0, LR8/m$f;->y:Landroid/content/Intent;

    .line 75
    .line 76
    invoke-direct {p1, v0, v1, v2, v3}, LR8/m$f$a;-><init>(LR8/m;IILandroid/content/Intent;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, LR8/m$f;->v:LR8/m;

    .line 80
    .line 81
    invoke-virtual {v0}, LR8/m;->A()Lcom/facebook/react/u;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lcom/facebook/react/u;->getReactInstanceManager()Lcom/facebook/react/I;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0, p1}, Lcom/facebook/react/I;->s(Lcom/facebook/react/A;)V

    .line 90
    .line 91
    .line 92
    sget-object p1, LMa/D;->a:LMa/D;

    .line 93
    .line 94
    return-object p1

    .line 95
    :cond_3
    iget-object p1, p0, LR8/m$f;->v:LR8/m;

    .line 96
    .line 97
    invoke-virtual {p1}, LR8/m;->A()Lcom/facebook/react/u;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget v0, p0, LR8/m$f;->w:I

    .line 102
    .line 103
    iget v1, p0, LR8/m$f;->x:I

    .line 104
    .line 105
    iget-object v2, p0, LR8/m$f;->y:Landroid/content/Intent;

    .line 106
    .line 107
    invoke-virtual {p1, v0, v1, v2}, Lcom/facebook/react/u;->onActivityResult(IILandroid/content/Intent;)V

    .line 108
    .line 109
    .line 110
    sget-object p1, LMa/D;->a:LMa/D;

    .line 111
    .line 112
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LR8/m$f;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR8/m$f;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LR8/m$f;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LR8/m$f;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
