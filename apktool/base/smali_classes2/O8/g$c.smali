.class final LO8/g$c;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/g;-><init>(LM8/P0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field synthetic w:Ljava/lang/Object;

.field synthetic x:Ljava/lang/Object;

.field final synthetic y:LO8/g;


# direct methods
.method constructor <init>(LO8/g;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/g$c;->y:LO8/g;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM8/h1;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LO8/g$c;->z(LM8/h1;Ljava/lang/Boolean;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LO8/g$c;->w:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM8/h1;

    .line 4
    .line 5
    iget-object v1, p0, LO8/g$c;->x:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget v3, p0, LO8/g$c;->v:I

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    if-ne v3, v4, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, LO8/g$c;->u:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Ljava/lang/String;

    .line 23
    .line 24
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    .line 34
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0}, LM8/j1;->c()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    iget-object v3, p0, LO8/g$c;->y:LO8/g;

    .line 48
    .line 49
    invoke-static {v3}, LO8/g;->e(LO8/g;)Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-interface {v3, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_5

    .line 58
    .line 59
    :cond_2
    :try_start_1
    iget-object v3, p0, LO8/g$c;->y:LO8/g;

    .line 60
    .line 61
    invoke-static {v3}, LO8/g;->d(LO8/g;)LM8/P0;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {v3}, LM8/P0;->m()LM8/Q;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v3}, LM8/Q;->a()Lab/o;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    if-eqz v3, :cond_4

    .line 74
    .line 75
    invoke-static {v0}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    iput-object v5, p0, LO8/g$c;->w:Ljava/lang/Object;

    .line 80
    .line 81
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    iput-object v5, p0, LO8/g$c;->x:Ljava/lang/Object;

    .line 86
    .line 87
    iput-object p1, p0, LO8/g$c;->u:Ljava/lang/Object;

    .line 88
    .line 89
    iput v4, p0, LO8/g$c;->v:I

    .line 90
    .line 91
    invoke-interface {v3, v0, v1, p0}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-ne v0, v2, :cond_3

    .line 96
    .line 97
    return-object v2

    .line 98
    :cond_3
    move-object v0, p1

    .line 99
    :goto_0
    move-object p1, v0

    .line 100
    :cond_4
    if-eqz p1, :cond_5

    .line 101
    .line 102
    iget-object v0, p0, LO8/g$c;->y:LO8/g;

    .line 103
    .line 104
    invoke-static {v0}, LO8/g;->e(LO8/g;)Ljava/util/Set;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 109
    .line 110
    .line 111
    :cond_5
    sget-object p1, LMa/D;->a:LMa/D;

    .line 112
    .line 113
    return-object p1

    .line 114
    :goto_1
    iget-object v0, p0, LO8/g$c;->y:LO8/g;

    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {v0, v1}, LO8/g;->m(LO8/g;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw p1
.end method

.method public final z(LM8/h1;Ljava/lang/Boolean;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LO8/g$c;

    .line 2
    .line 3
    iget-object v1, p0, LO8/g$c;->y:LO8/g;

    .line 4
    .line 5
    invoke-direct {v0, v1, p3}, LO8/g$c;-><init>(LO8/g;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LO8/g$c;->w:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p2, v0, LO8/g$c;->x:Ljava/lang/Object;

    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LO8/g$c;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
