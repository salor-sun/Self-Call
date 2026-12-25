.class public final LW8/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/c3$d;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LR2/c3;LR2/c3$g;)LR2/c3$e;
    .locals 3

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    new-instance p2, LR2/c3$e$a;

    .line 12
    .line 13
    invoke-direct {p2, p1}, LR2/c3$e$a;-><init>(LR2/c3;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LR2/c3$e;->j:LD1/N$b;

    .line 17
    .line 18
    invoke-virtual {p1}, LD1/N$b;->b()LD1/N$b$a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 v0, 0x5

    .line 23
    invoke-virtual {p1, v0}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/16 v0, 0xc

    .line 28
    .line 29
    invoke-virtual {p1, v0}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/16 v0, 0xb

    .line 34
    .line 35
    invoke-virtual {p1, v0}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 v0, 0x6

    .line 40
    invoke-virtual {p1, v0}, LD1/N$b$a;->g(I)LD1/N$b$a;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/16 v0, 0x8

    .line 45
    .line 46
    invoke-virtual {p1, v0}, LD1/N$b$a;->g(I)LD1/N$b$a;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const/4 v0, 0x7

    .line 51
    invoke-virtual {p1, v0}, LD1/N$b$a;->g(I)LD1/N$b$a;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/16 v0, 0x9

    .line 56
    .line 57
    invoke-virtual {p1, v0}, LD1/N$b$a;->g(I)LD1/N$b$a;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, LD1/N$b$a;->f()LD1/N$b;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p2, p1}, LR2/c3$e$a;->b(LD1/N$b;)LR2/c3$e$a;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    sget-object p2, LR2/c3$e;->h:LR2/P6;

    .line 70
    .line 71
    invoke-virtual {p2}, LR2/P6;->a()LR2/P6$b;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    new-instance v0, LR2/O6;

    .line 76
    .line 77
    const-string v1, "expo.modules.audio.action.SEEK_REWIND"

    .line 78
    .line 79
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-direct {v0, v1, v2}, LR2/O6;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v0}, LR2/P6$b;->a(LR2/O6;)LR2/P6$b;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    new-instance v0, LR2/O6;

    .line 89
    .line 90
    const-string v1, "expo.modules.audio.action.SEEK_FORWARD"

    .line 91
    .line 92
    invoke-direct {v0, v1, v2}, LR2/O6;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, v0}, LR2/P6$b;->a(LR2/O6;)LR2/P6$b;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p2}, LR2/P6$b;->e()LR2/P6;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p1, p2}, LR2/c3$e$a;->c(LR2/P6;)LR2/c3$e$a;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, LR2/c3$e$a;->a()LR2/c3$e;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const-string p2, "build(...)"

    .line 112
    .line 113
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 114
    .line 115
    .line 116
    return-object p1

    .line 117
    :catch_0
    invoke-static {}, LR2/c3$e;->b()LR2/c3$e;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const-string p2, "reject(...)"

    .line 122
    .line 123
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    return-object p1
.end method

.method public f(LR2/c3;LR2/c3$g;LR2/O6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/o;
    .locals 5

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "command"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "args"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p3, LR2/O6;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const v2, -0x79a87625

    .line 28
    .line 29
    .line 30
    const-wide/16 v3, 0x2710

    .line 31
    .line 32
    if-eq v1, v2, :cond_2

    .line 33
    .line 34
    const v2, 0x1844b6c5

    .line 35
    .line 36
    .line 37
    if-eq v1, v2, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const-string v1, "expo.modules.audio.action.SEEK_REWIND"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {p1}, LR2/c3;->j()LD1/N;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1}, LR2/c3;->j()LD1/N;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v1}, LD1/N;->H0()J

    .line 58
    .line 59
    .line 60
    move-result-wide v1

    .line 61
    sub-long/2addr v1, v3

    .line 62
    invoke-interface {v0, v1, v2}, LD1/N;->l(J)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const-string v1, "expo.modules.audio.action.SEEK_FORWARD"

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {p1}, LR2/c3;->j()LD1/N;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p1}, LR2/c3;->j()LD1/N;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v1}, LD1/N;->H0()J

    .line 83
    .line 84
    .line 85
    move-result-wide v1

    .line 86
    add-long/2addr v1, v3

    .line 87
    invoke-interface {v0, v1, v2}, LD1/N;->l(J)V

    .line 88
    .line 89
    .line 90
    :cond_3
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, LR2/c3$d;->f(LR2/c3;LR2/c3$g;LR2/O6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/o;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const-string p2, "onCustomCommand(...)"

    .line 95
    .line 96
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    return-object p1
.end method
