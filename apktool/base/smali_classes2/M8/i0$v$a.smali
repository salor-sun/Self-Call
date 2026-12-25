.class final LM8/i0$v$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$v;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:I

.field final synthetic y:LM8/l1;

.field final synthetic z:LM8/i0;


# direct methods
.method constructor <init>(LM8/l1;LM8/i0;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$v$a;->y:LM8/l1;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$v$a;->z:LM8/i0;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, LM8/i0$v$a;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$v$a;->y:LM8/l1;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$v$a;->z:LM8/i0;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, LM8/i0$v$a;-><init>(LM8/l1;LM8/i0;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$v$a;->x:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    iget v0, p0, LM8/i0$v$a;->u:I

    .line 14
    .line 15
    iget-object v1, p0, LM8/i0$v$a;->w:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, LN8/c;

    .line 18
    .line 19
    iget-object v4, p0, LM8/i0$v$a;->v:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v4, Lcom/android/billingclient/api/a;

    .line 22
    .line 23
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LM8/i0$v$a;->y:LM8/l1;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1}, LM8/l1;->a()Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {v3}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {p1, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    move p1, v2

    .line 56
    :goto_0
    iget-object v1, p0, LM8/i0$v$a;->z:LM8/i0;

    .line 57
    .line 58
    invoke-static {v1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_9

    .line 63
    .line 64
    iget-object v4, p0, LM8/i0$v$a;->z:LM8/i0;

    .line 65
    .line 66
    invoke-static {v4, v1}, LM8/i0;->l0(LM8/i0;Lcom/android/billingclient/api/a;)LN8/c;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    iget-object v5, p0, LM8/i0$v$a;->z:LM8/i0;

    .line 71
    .line 72
    invoke-static {v5}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    iput-object v6, p0, LM8/i0$v$a;->v:Ljava/lang/Object;

    .line 81
    .line 82
    iput-object v4, p0, LM8/i0$v$a;->w:Ljava/lang/Object;

    .line 83
    .line 84
    iput p1, p0, LM8/i0$v$a;->u:I

    .line 85
    .line 86
    iput v3, p0, LM8/i0$v$a;->x:I

    .line 87
    .line 88
    invoke-static {v1, v5, v3, p0}, LN8/r;->m(Lcom/android/billingclient/api/a;LN8/h;ZLQa/e;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-ne v1, v0, :cond_3

    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_3
    move v0, p1

    .line 96
    move-object p1, v1

    .line 97
    move-object v1, v4

    .line 98
    :goto_1
    check-cast p1, Ljava/util/List;

    .line 99
    .line 100
    iget-object v4, p0, LM8/i0$v$a;->z:LM8/i0;

    .line 101
    .line 102
    invoke-static {v4, p1, v1}, LM8/i0;->n0(LM8/i0;Ljava/util/List;LN8/c;)V

    .line 103
    .line 104
    .line 105
    if-eqz v0, :cond_4

    .line 106
    .line 107
    return-object p1

    .line 108
    :cond_4
    new-instance v0, Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_8

    .line 122
    .line 123
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    move-object v4, v1

    .line 128
    check-cast v4, LM8/h1;

    .line 129
    .line 130
    instance-of v5, v4, LM8/i1;

    .line 131
    .line 132
    if-eqz v5, :cond_6

    .line 133
    .line 134
    check-cast v4, LM8/i1;

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_6
    const/4 v4, 0x0

    .line 138
    :goto_3
    if-eqz v4, :cond_7

    .line 139
    .line 140
    invoke-virtual {v4}, LM8/i1;->o()Ljava/lang/Boolean;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-static {v3}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    invoke-static {v4, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    goto :goto_4

    .line 153
    :cond_7
    move v4, v2

    .line 154
    :goto_4
    if-nez v4, :cond_5

    .line 155
    .line 156
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_8
    return-object v0

    .line 161
    :cond_9
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 162
    .line 163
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
    invoke-virtual {p0, p1, p2}, LM8/i0$v$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LM8/i0$v$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$v$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$v$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
