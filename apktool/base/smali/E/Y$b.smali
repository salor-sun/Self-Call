.class final LE/Y$b;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/Y;->h(FLs/i;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:LE/Y;

.field final synthetic x:F

.field final synthetic y:Ls/i;


# direct methods
.method constructor <init>(LE/Y;FLs/i;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/Y$b;->w:LE/Y;

    .line 2
    .line 3
    iput p2, p0, LE/Y$b;->x:F

    .line 4
    .line 5
    iput-object p3, p0, LE/Y$b;->y:Ls/i;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, LE/Y$b;

    .line 2
    .line 3
    iget-object v1, p0, LE/Y$b;->w:LE/Y;

    .line 4
    .line 5
    iget v2, p0, LE/Y$b;->x:F

    .line 6
    .line 7
    iget-object v3, p0, LE/Y$b;->y:Ls/i;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, LE/Y$b;-><init>(LE/Y;FLs/i;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LE/Y$b;->v:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v8

    .line 5
    iget v0, p0, LE/Y$b;->u:I

    .line 6
    .line 7
    const/4 v9, 0x0

    .line 8
    const/4 v10, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0

    .line 28
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LE/Y$b;->v:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lv/k;

    .line 34
    .line 35
    new-instance v2, Lbb/A;

    .line 36
    .line 37
    invoke-direct {v2}, Lbb/A;-><init>()V

    .line 38
    .line 39
    .line 40
    iget-object v3, p0, LE/Y$b;->w:LE/Y;

    .line 41
    .line 42
    invoke-static {v3}, LE/Y;->b(LE/Y;)LG/z0;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v3}, LG/z0;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Ljava/lang/Number;

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    iput v3, v2, Lbb/A;->q:F

    .line 57
    .line 58
    iget-object v3, p0, LE/Y$b;->w:LE/Y;

    .line 59
    .line 60
    invoke-static {v3}, LE/Y;->c(LE/Y;)LG/z0;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iget v4, p0, LE/Y$b;->x:F

    .line 65
    .line 66
    invoke-static {v4}, LSa/b;->b(F)Ljava/lang/Float;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-interface {v3, v4}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object v3, p0, LE/Y$b;->w:LE/Y;

    .line 74
    .line 75
    invoke-static {v3, v1}, LE/Y;->f(LE/Y;Z)V

    .line 76
    .line 77
    .line 78
    :try_start_1
    iget v3, v2, Lbb/A;->q:F

    .line 79
    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v6, 0x2

    .line 82
    invoke-static {v3, v4, v6, v10}, Ls/c;->b(FFILjava/lang/Object;)Ls/b;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget v4, p0, LE/Y$b;->x:F

    .line 87
    .line 88
    invoke-static {v4}, LSa/b;->b(F)Ljava/lang/Float;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    iget-object v6, p0, LE/Y$b;->y:Ls/i;

    .line 93
    .line 94
    move-object v7, v4

    .line 95
    new-instance v4, LE/Y$b$a;

    .line 96
    .line 97
    invoke-direct {v4, v0, v2}, LE/Y$b$a;-><init>(Lv/k;Lbb/A;)V

    .line 98
    .line 99
    .line 100
    iput v1, p0, LE/Y$b;->u:I

    .line 101
    .line 102
    move-object v0, v3

    .line 103
    const/4 v3, 0x0

    .line 104
    move-object v2, v6

    .line 105
    const/4 v6, 0x4

    .line 106
    move-object v1, v7

    .line 107
    const/4 v7, 0x0

    .line 108
    move-object v5, p0

    .line 109
    invoke-static/range {v0 .. v7}, Ls/b;->f(Ls/b;Ljava/lang/Object;Ls/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    if-ne v0, v8, :cond_2

    .line 114
    .line 115
    return-object v8

    .line 116
    :cond_2
    :goto_0
    iget-object v0, p0, LE/Y$b;->w:LE/Y;

    .line 117
    .line 118
    invoke-static {v0}, LE/Y;->c(LE/Y;)LG/z0;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-interface {v0, v10}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, LE/Y$b;->w:LE/Y;

    .line 126
    .line 127
    invoke-static {v0, v9}, LE/Y;->f(LE/Y;Z)V

    .line 128
    .line 129
    .line 130
    sget-object v0, LMa/D;->a:LMa/D;

    .line 131
    .line 132
    return-object v0

    .line 133
    :goto_1
    iget-object v1, p0, LE/Y$b;->w:LE/Y;

    .line 134
    .line 135
    invoke-static {v1}, LE/Y;->c(LE/Y;)LG/z0;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-interface {v1, v10}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object v1, p0, LE/Y$b;->w:LE/Y;

    .line 143
    .line 144
    invoke-static {v1, v9}, LE/Y;->f(LE/Y;Z)V

    .line 145
    .line 146
    .line 147
    throw v0
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv/k;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LE/Y$b;->z(Lv/k;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lv/k;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LE/Y$b;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LE/Y$b;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LE/Y$b;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
