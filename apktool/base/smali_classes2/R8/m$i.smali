.class final LR8/m$i;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR8/m;->onDestroy()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:I

.field final synthetic x:LR8/m;


# direct methods
.method constructor <init>(LR8/m;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR8/m$i;->x:LR8/m;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 1

    .line 1
    new-instance p1, LR8/m$i;

    .line 2
    .line 3
    iget-object v0, p0, LR8/m$i;->x:LR8/m;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, LR8/m$i;-><init>(LR8/m;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LR8/m$i;->w:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, LR8/m$i;->v:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, LR8/m;

    .line 19
    .line 20
    iget-object v1, p0, LR8/m$i;->u:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, LGc/a;

    .line 23
    .line 24
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    goto :goto_2

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    iget-object v1, p0, LR8/m$i;->v:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, LR8/m;

    .line 42
    .line 43
    iget-object v3, p0, LR8/m$i;->u:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v3, LGc/a;

    .line 46
    .line 47
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    move-object p1, v3

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LR8/m$i;->x:LR8/m;

    .line 56
    .line 57
    invoke-static {p1}, LR8/m;->r(LR8/m;)LGc/a;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v1, p0, LR8/m$i;->x:LR8/m;

    .line 62
    .line 63
    iput-object p1, p0, LR8/m$i;->u:Ljava/lang/Object;

    .line 64
    .line 65
    iput-object v1, p0, LR8/m$i;->v:Ljava/lang/Object;

    .line 66
    .line 67
    iput v3, p0, LR8/m$i;->w:I

    .line 68
    .line 69
    invoke-interface {p1, v4, p0}, LGc/a;->c(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    if-ne v3, v0, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    :goto_0
    :try_start_1
    invoke-static {v1}, LR8/m;->q(LR8/m;)Lxc/w;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    iput-object p1, p0, LR8/m$i;->u:Ljava/lang/Object;

    .line 81
    .line 82
    iput-object v1, p0, LR8/m$i;->v:Ljava/lang/Object;

    .line 83
    .line 84
    iput v2, p0, LR8/m$i;->w:I

    .line 85
    .line 86
    invoke-interface {v3, p0}, Lxc/V;->v0(LQa/e;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 90
    if-ne v2, v0, :cond_4

    .line 91
    .line 92
    :goto_1
    return-object v0

    .line 93
    :cond_4
    move-object v0, v1

    .line 94
    move-object v1, p1

    .line 95
    :goto_2
    :try_start_2
    invoke-static {v0}, LR8/m;->s(LR8/m;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-eqz v2, :cond_5

    .line 108
    .line 109
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    check-cast v2, Le9/i;

    .line 114
    .line 115
    invoke-static {v0}, LR8/m;->o(LR8/m;)Lcom/facebook/react/q;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-interface {v2, v3}, Le9/i;->b(Landroid/app/Activity;)V

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_5
    invoke-static {v0}, LR8/m;->p(LR8/m;)Le9/h$a;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0}, LR8/m;->A()Lcom/facebook/react/u;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Lcom/facebook/react/u;->onDestroy()V

    .line 131
    .line 132
    .line 133
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    .line 135
    invoke-interface {v1, v4}, LGc/a;->e(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    sget-object p1, LMa/D;->a:LMa/D;

    .line 139
    .line 140
    return-object p1

    .line 141
    :catchall_1
    move-exception v0

    .line 142
    move-object v1, p1

    .line 143
    move-object p1, v0

    .line 144
    :goto_4
    invoke-interface {v1, v4}, LGc/a;->e(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    throw p1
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
    invoke-virtual {p0, p1, p2}, LR8/m$i;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LR8/m$i;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LR8/m$i;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LR8/m$i;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
