.class final LF/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Z

.field private final b:LG/c2;

.field private final c:Ls/b;

.field private final d:Ljava/util/List;

.field private e:Lw/h;


# direct methods
.method public constructor <init>(ZLG/c2;)V
    .locals 1

    .line 1
    const-string v0, "rippleAlpha"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-boolean p1, p0, LF/p;->a:Z

    .line 10
    .line 11
    iput-object p2, p0, LF/p;->b:LG/c2;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    const/4 p2, 0x0

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {v0, v0, p1, p2}, Ls/c;->b(FFILjava/lang/Object;)Ls/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, LF/p;->c:Ls/b;

    .line 21
    .line 22
    new-instance p1, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LF/p;->d:Ljava/util/List;

    .line 28
    .line 29
    return-void
.end method

.method public static final synthetic a(LF/p;)Ls/b;
    .locals 0

    .line 1
    iget-object p0, p0, LF/p;->c:Ls/b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b(Lc0/f;FJ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "$receiver"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static/range {p2 .. p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-boolean v2, v0, LF/p;->a:Z

    .line 17
    .line 18
    invoke-interface {v1}, Lc0/f;->B()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    invoke-static {v1, v2, v3, v4}, LF/h;->a(LK0/d;ZJ)F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    :goto_0
    move v4, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-interface/range {p1 .. p2}, LK0/d;->S0(F)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v2, v0, LF/p;->c:Ls/b;

    .line 34
    .line 35
    invoke-virtual {v2}, Ls/b;->m()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    const/4 v2, 0x0

    .line 46
    cmpl-float v2, v7, v2

    .line 47
    .line 48
    if-lez v2, :cond_2

    .line 49
    .line 50
    const/16 v11, 0xe

    .line 51
    .line 52
    const/4 v12, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    const/4 v9, 0x0

    .line 55
    const/4 v10, 0x0

    .line 56
    move-wide/from16 v5, p3

    .line 57
    .line 58
    invoke-static/range {v5 .. v12}, La0/Z;->k(JFFFFILjava/lang/Object;)J

    .line 59
    .line 60
    .line 61
    move-result-wide v2

    .line 62
    iget-boolean v5, v0, LF/p;->a:Z

    .line 63
    .line 64
    if-eqz v5, :cond_1

    .line 65
    .line 66
    invoke-interface {v1}, Lc0/f;->B()J

    .line 67
    .line 68
    .line 69
    move-result-wide v5

    .line 70
    invoke-static {v5, v6}, LZ/k;->i(J)F

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    invoke-interface {v1}, Lc0/f;->B()J

    .line 75
    .line 76
    .line 77
    move-result-wide v5

    .line 78
    invoke-static {v5, v6}, LZ/k;->g(J)F

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    sget-object v5, La0/Y;->a:La0/Y$a;

    .line 83
    .line 84
    invoke-virtual {v5}, La0/Y$a;->b()I

    .line 85
    .line 86
    .line 87
    move-result v12

    .line 88
    invoke-interface {v1}, Lc0/f;->T0()Lc0/d;

    .line 89
    .line 90
    .line 91
    move-result-object v13

    .line 92
    invoke-interface {v13}, Lc0/d;->B()J

    .line 93
    .line 94
    .line 95
    move-result-wide v14

    .line 96
    invoke-interface {v13}, Lc0/d;->F()La0/S;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-interface {v5}, La0/S;->l()V

    .line 101
    .line 102
    .line 103
    invoke-interface {v13}, Lc0/d;->D()Lc0/h;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    const/4 v8, 0x0

    .line 108
    const/4 v9, 0x0

    .line 109
    invoke-interface/range {v7 .. v12}, Lc0/h;->b(FFFFI)V

    .line 110
    .line 111
    .line 112
    const/16 v11, 0x7c

    .line 113
    .line 114
    const/4 v12, 0x0

    .line 115
    const-wide/16 v5, 0x0

    .line 116
    .line 117
    const/4 v7, 0x0

    .line 118
    const/4 v8, 0x0

    .line 119
    const/4 v9, 0x0

    .line 120
    const/4 v10, 0x0

    .line 121
    invoke-static/range {v1 .. v12}, Lc0/f$b;->a(Lc0/f;JFJFLc0/g;La0/a0;IILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-interface {v13}, Lc0/d;->F()La0/S;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-interface {v1}, La0/S;->g()V

    .line 129
    .line 130
    .line 131
    invoke-interface {v13, v14, v15}, Lc0/d;->G(J)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_1
    const/16 v11, 0x7c

    .line 136
    .line 137
    const/4 v12, 0x0

    .line 138
    const-wide/16 v5, 0x0

    .line 139
    .line 140
    const/4 v7, 0x0

    .line 141
    const/4 v8, 0x0

    .line 142
    const/4 v9, 0x0

    .line 143
    const/4 v10, 0x0

    .line 144
    move-object/from16 v1, p1

    .line 145
    .line 146
    invoke-static/range {v1 .. v12}, Lc0/f$b;->a(Lc0/f;JFJFLc0/g;La0/a0;IILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_2
    return-void
.end method

.method public final c(Lw/h;Lxc/N;)V
    .locals 8

    .line 1
    const-string v1, "interaction"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "scope"

    .line 7
    .line 8
    invoke-static {p2, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v1, p1, Lw/b;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v3, p0, LF/p;->d:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    instance-of v3, p1, Lw/c;

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    iget-object v3, p0, LF/p;->d:Ljava/util/List;

    .line 26
    .line 27
    move-object v0, p1

    .line 28
    check-cast v0, Lw/c;

    .line 29
    .line 30
    invoke-virtual {v0}, Lw/c;->a()Lw/b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v3, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    instance-of v3, p1, Lw/a;

    .line 39
    .line 40
    if-eqz v3, :cond_4

    .line 41
    .line 42
    iget-object v3, p0, LF/p;->d:Ljava/util/List;

    .line 43
    .line 44
    move-object v0, p1

    .line 45
    check-cast v0, Lw/a;

    .line 46
    .line 47
    invoke-virtual {v0}, Lw/a;->a()Lw/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-interface {v3, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    :goto_0
    iget-object v0, p0, LF/p;->d:Ljava/util/List;

    .line 55
    .line 56
    invoke-static {v0}, LNa/u;->x0(Ljava/util/List;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lw/h;

    .line 61
    .line 62
    iget-object v3, p0, LF/p;->e:Lw/h;

    .line 63
    .line 64
    invoke-static {v3, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-nez v3, :cond_4

    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    iget-object v1, p0, LF/p;->b:LG/c2;

    .line 76
    .line 77
    invoke-interface {v1}, LG/c2;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, LF/f;

    .line 82
    .line 83
    invoke-virtual {v1}, LF/f;->a()F

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    const/4 v1, 0x0

    .line 89
    :goto_1
    invoke-static {v0}, LF/m;->a(Lw/h;)Ls/i;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    new-instance v5, LF/p$a;

    .line 94
    .line 95
    invoke-direct {v5, p0, v1, v4, v3}, LF/p$a;-><init>(LF/p;FLs/i;LQa/e;)V

    .line 96
    .line 97
    .line 98
    const/4 v6, 0x3

    .line 99
    const/4 v7, 0x0

    .line 100
    const/4 v3, 0x0

    .line 101
    const/4 v4, 0x0

    .line 102
    move-object v2, p2

    .line 103
    invoke-static/range {v2 .. v7}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_3
    iget-object v1, p0, LF/p;->e:Lw/h;

    .line 108
    .line 109
    invoke-static {v1}, LF/m;->b(Lw/h;)Ls/i;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    new-instance v5, LF/p$b;

    .line 114
    .line 115
    invoke-direct {v5, p0, v1, v3}, LF/p$b;-><init>(LF/p;Ls/i;LQa/e;)V

    .line 116
    .line 117
    .line 118
    const/4 v6, 0x3

    .line 119
    const/4 v7, 0x0

    .line 120
    const/4 v3, 0x0

    .line 121
    const/4 v4, 0x0

    .line 122
    move-object v2, p2

    .line 123
    invoke-static/range {v2 .. v7}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 124
    .line 125
    .line 126
    :goto_2
    iput-object v0, p0, LF/p;->e:Lw/h;

    .line 127
    .line 128
    :cond_4
    return-void
.end method
