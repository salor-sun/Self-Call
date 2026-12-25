.class final LO8/g$e;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/g;-><init>(LM8/P0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:LO8/g;


# direct methods
.method constructor <init>(LO8/g;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/g$e;->w:LO8/g;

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

.method public static synthetic A(LO8/d;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, LO8/g$e;->D(LO8/d;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final D(LO8/d;)LMa/D;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LO8/d;->e(Z)V

    .line 3
    .line 4
    .line 5
    sget-object p0, LMa/D;->a:LMa/D;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final E(LO8/d;)LMa/D;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO8/d;->e(Z)V

    .line 3
    .line 4
    .line 5
    sget-object p0, LMa/D;->a:LMa/D;

    .line 6
    .line 7
    return-object p0
.end method

.method public static synthetic z(LO8/d;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, LO8/g$e;->E(LO8/d;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(LM8/M;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LO8/g$e;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LO8/g$e;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LO8/g$e;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, LO8/g$e;

    .line 2
    .line 3
    iget-object v1, p0, LO8/g$e;->w:LO8/g;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LO8/g$e;-><init>(LO8/g;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LO8/g$e;->v:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LO8/g$e;->v:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM8/M;

    .line 4
    .line 5
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, LO8/g$e;->u:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    const-string v4, "OpenIapStore"

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-ne v2, v3, :cond_0

    .line 17
    .line 18
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_2

    .line 24
    .line 25
    :catch_0
    move-exception p1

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
    iget-object p1, p0, LO8/g$e;->w:LO8/g;

    .line 39
    .line 40
    new-instance v2, LO8/l;

    .line 41
    .line 42
    invoke-direct {v2}, LO8/l;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-static {p1, v2}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    :try_start_1
    sget-object p1, LM8/V;->a:LM8/V;

    .line 49
    .line 50
    const-string v2, "OpenIapStore.initConnection: Calling module.initConnection..."

    .line 51
    .line 52
    invoke-virtual {p1, v2, v4}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LO8/g$e;->w:LO8/g;

    .line 56
    .line 57
    invoke-static {p1}, LO8/g;->d(LO8/g;)LM8/P0;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-interface {p1}, LM8/P0;->b()Lkotlin/jvm/functions/Function2;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {v0}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iput-object v2, p0, LO8/g$e;->v:Ljava/lang/Object;

    .line 70
    .line 71
    iput v3, p0, LO8/g$e;->u:I

    .line 72
    .line 73
    invoke-interface {p1, v0, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-ne p1, v1, :cond_2

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    sget-object v0, LM8/V;->a:LM8/V;

    .line 87
    .line 88
    new-instance v1, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v2, "OpenIapStore.initConnection: module.initConnection returned: "

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0, v1, v4}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, LO8/g$e;->w:LO8/g;

    .line 109
    .line 110
    invoke-static {v0}, LO8/g;->i(LO8/g;)LAc/t;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-static {p1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-interface {v0, v1}, LAc/t;->setValue(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, LO8/g$e;->w:LO8/g;

    .line 122
    .line 123
    new-instance v1, LO8/m;

    .line 124
    .line 125
    invoke-direct {v1}, LO8/m;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-static {v0, v1}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 129
    .line 130
    .line 131
    invoke-static {p1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    return-object p1

    .line 136
    :goto_1
    :try_start_2
    sget-object v0, LM8/V;->a:LM8/V;

    .line 137
    .line 138
    const-string v1, "OpenIapStore.initConnection: Exception"

    .line 139
    .line 140
    invoke-virtual {v0, v1, p1, v4}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, LO8/g$e;->w:LO8/g;

    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-static {v0, v1}, LO8/g;->m(LO8/g;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 153
    :goto_2
    iget-object v0, p0, LO8/g$e;->w:LO8/g;

    .line 154
    .line 155
    new-instance v1, LO8/m;

    .line 156
    .line 157
    invoke-direct {v1}, LO8/m;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-static {v0, v1}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 161
    .line 162
    .line 163
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM8/M;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO8/g$e;->C(LM8/M;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
