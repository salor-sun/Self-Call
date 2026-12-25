.class final Li3/a$h;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li3/a;->a(Li3/c$a;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Ll3/d$b;

.field final synthetic B:Li3/c$a;

.field u:I

.field final synthetic v:Li3/a;

.field final synthetic w:Lq3/f;

.field final synthetic x:Ljava/lang/Object;

.field final synthetic y:Lq3/o;

.field final synthetic z:Le3/j;


# direct methods
.method constructor <init>(Li3/a;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;Ll3/d$b;Li3/c$a;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li3/a$h;->v:Li3/a;

    .line 2
    .line 3
    iput-object p2, p0, Li3/a$h;->w:Lq3/f;

    .line 4
    .line 5
    iput-object p3, p0, Li3/a$h;->x:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Li3/a$h;->y:Lq3/o;

    .line 8
    .line 9
    iput-object p5, p0, Li3/a$h;->z:Le3/j;

    .line 10
    .line 11
    iput-object p6, p0, Li3/a$h;->A:Ll3/d$b;

    .line 12
    .line 13
    iput-object p7, p0, Li3/a$h;->B:Li3/c$a;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, LSa/m;-><init>(ILQa/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 9

    .line 1
    new-instance v0, Li3/a$h;

    .line 2
    .line 3
    iget-object v1, p0, Li3/a$h;->v:Li3/a;

    .line 4
    .line 5
    iget-object v2, p0, Li3/a$h;->w:Lq3/f;

    .line 6
    .line 7
    iget-object v3, p0, Li3/a$h;->x:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, p0, Li3/a$h;->y:Lq3/o;

    .line 10
    .line 11
    iget-object v5, p0, Li3/a$h;->z:Le3/j;

    .line 12
    .line 13
    iget-object v6, p0, Li3/a$h;->A:Ll3/d$b;

    .line 14
    .line 15
    iget-object v7, p0, Li3/a$h;->B:Li3/c$a;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Li3/a$h;-><init>(Li3/a;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;Ll3/d$b;Li3/c$a;LQa/e;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    iget v0, p0, Li3/a$h;->u:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    move-object v0, p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v0

    .line 25
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Li3/a$h;->v:Li3/a;

    .line 29
    .line 30
    iget-object v2, p0, Li3/a$h;->w:Lq3/f;

    .line 31
    .line 32
    move-object v3, v2

    .line 33
    iget-object v2, p0, Li3/a$h;->x:Ljava/lang/Object;

    .line 34
    .line 35
    move-object v4, v3

    .line 36
    iget-object v3, p0, Li3/a$h;->y:Lq3/o;

    .line 37
    .line 38
    move-object v7, v4

    .line 39
    iget-object v4, p0, Li3/a$h;->z:Le3/j;

    .line 40
    .line 41
    iput v1, p0, Li3/a$h;->u:I

    .line 42
    .line 43
    move-object v5, p0

    .line 44
    move-object v1, v7

    .line 45
    invoke-static/range {v0 .. v5}, Li3/a;->c(Li3/a;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-ne v0, v6, :cond_2

    .line 50
    .line 51
    return-object v6

    .line 52
    :cond_2
    :goto_0
    check-cast v0, Li3/a$b;

    .line 53
    .line 54
    iget-object v1, p0, Li3/a$h;->v:Li3/a;

    .line 55
    .line 56
    invoke-static {v1}, Li3/a;->f(Li3/a;)Lw3/A;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v1}, Lw3/A;->a()V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Li3/a$h;->v:Li3/a;

    .line 64
    .line 65
    invoke-static {v1}, Li3/a;->e(Li3/a;)Ll3/e;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget-object v2, p0, Li3/a$h;->A:Ll3/d$b;

    .line 70
    .line 71
    iget-object v3, p0, Li3/a$h;->w:Lq3/f;

    .line 72
    .line 73
    invoke-virtual {v1, v2, v3, v0}, Ll3/e;->h(Ll3/d$b;Lq3/f;Li3/a$b;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-virtual {v0}, Li3/a$b;->e()Le3/n;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    iget-object v8, p0, Li3/a$h;->w:Lq3/f;

    .line 82
    .line 83
    invoke-virtual {v0}, Li3/a$b;->c()Lf3/j;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    iget-object v2, p0, Li3/a$h;->A:Ll3/d$b;

    .line 88
    .line 89
    if-eqz v1, :cond_3

    .line 90
    .line 91
    :goto_1
    move-object v10, v2

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    const/4 v2, 0x0

    .line 94
    goto :goto_1

    .line 95
    :goto_2
    invoke-virtual {v0}, Li3/a$b;->d()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v11

    .line 99
    invoke-virtual {v0}, Li3/a$b;->f()Z

    .line 100
    .line 101
    .line 102
    move-result v12

    .line 103
    iget-object v0, p0, Li3/a$h;->B:Li3/c$a;

    .line 104
    .line 105
    invoke-static {v0}, Lw3/E;->n(Li3/c$a;)Z

    .line 106
    .line 107
    .line 108
    move-result v13

    .line 109
    new-instance v6, Lq3/s;

    .line 110
    .line 111
    invoke-direct/range {v6 .. v13}, Lq3/s;-><init>(Le3/n;Lq3/f;Lf3/j;Ll3/d$b;Ljava/lang/String;ZZ)V

    .line 112
    .line 113
    .line 114
    return-object v6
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
    invoke-virtual {p0, p1, p2}, Li3/a$h;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Li3/a$h;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Li3/a$h;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Li3/a$h;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
