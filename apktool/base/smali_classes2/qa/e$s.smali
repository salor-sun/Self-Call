.class public final Lqa/e$s;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lqa/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:Lqa/e;


# direct methods
.method public constructor <init>(LQa/e;Lqa/e;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lqa/e$s;->w:Lqa/e;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lqa/e$s;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lqa/e$s;->u:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lqa/e$s;->v:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, [Ljava/lang/Object;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    aget-object v1, p1, v1

    .line 40
    .line 41
    aget-object v4, p1, v3

    .line 42
    .line 43
    aget-object p1, p1, v2

    .line 44
    .line 45
    check-cast p1, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    check-cast v4, Lexpo/modules/kotlin/types/Either;

    .line 52
    .line 53
    check-cast v1, Ljava/lang/String;

    .line 54
    .line 55
    iget-object v5, p0, Lqa/e$s;->w:Lqa/e;

    .line 56
    .line 57
    invoke-static {v5}, Lqa/e;->v(Lqa/e;)LBa/e;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v5, v3}, LBa/e;->t(Z)V

    .line 62
    .line 63
    .line 64
    const-class v5, Ljava/util/List;

    .line 65
    .line 66
    invoke-static {v5}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-virtual {v4, v6}, Lexpo/modules/kotlin/types/Either;->e(Lib/d;)Z

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    if-eqz v7, :cond_4

    .line 75
    .line 76
    invoke-virtual {v4, v6}, Lexpo/modules/kotlin/types/Either;->b(Lib/d;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Ljava/util/List;

    .line 81
    .line 82
    iget-object v4, p0, Lqa/e$s;->w:Lqa/e;

    .line 83
    .line 84
    invoke-static {v4}, Lqa/e;->r(Lqa/e;)Lua/a;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    iput v3, p0, Lqa/e$s;->u:I

    .line 89
    .line 90
    invoke-interface {v4, v1, v2, p1, p0}, Lua/a;->a(Ljava/lang/String;Ljava/util/List;ZLQa/e;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-ne p1, v0, :cond_3

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    return-object p1

    .line 98
    :cond_4
    invoke-static {v5}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {v4, p1}, Lexpo/modules/kotlin/types/Either;->c(Lib/d;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Ljava/util/List;

    .line 107
    .line 108
    iget-object v3, p0, Lqa/e$s;->w:Lqa/e;

    .line 109
    .line 110
    invoke-static {v3}, Lqa/e;->r(Lqa/e;)Lua/a;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    iput v2, p0, Lqa/e$s;->u:I

    .line 115
    .line 116
    invoke-interface {v3, v1, p1, p0}, Lua/a;->b(Ljava/lang/String;Ljava/util/List;LQa/e;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-ne p1, v0, :cond_5

    .line 121
    .line 122
    :goto_0
    return-object v0

    .line 123
    :cond_5
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lqa/e$s;

    .line 2
    .line 3
    iget-object v0, p0, Lqa/e$s;->w:Lqa/e;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lqa/e$s;-><init>(LQa/e;Lqa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lqa/e$s;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lqa/e$s;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
