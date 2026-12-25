.class public final LZ1/f;
.super LZ1/p0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ1/f$b;,
        LZ1/f$d;,
        LZ1/f$c;
    }
.end annotation


# instance fields
.field private final C:J

.field private final D:J

.field private final E:Z

.field private final F:Z

.field private final G:Z

.field private final H:Z

.field private final I:Ljava/util/ArrayList;

.field private final J:LD1/V$d;

.field private K:LZ1/f$c;

.field private L:LZ1/f$d;

.field private M:J

.field private N:J


# direct methods
.method private constructor <init>(LZ1/f$b;)V
    .locals 2

    .line 2
    invoke-static {p1}, LZ1/f$b;->a(LZ1/f$b;)LZ1/D;

    move-result-object v0

    invoke-direct {p0, v0}, LZ1/p0;-><init>(LZ1/D;)V

    .line 3
    invoke-static {p1}, LZ1/f$b;->b(LZ1/f$b;)J

    move-result-wide v0

    iput-wide v0, p0, LZ1/f;->C:J

    .line 4
    invoke-static {p1}, LZ1/f$b;->c(LZ1/f$b;)J

    move-result-wide v0

    iput-wide v0, p0, LZ1/f;->D:J

    .line 5
    invoke-static {p1}, LZ1/f$b;->d(LZ1/f$b;)Z

    move-result v0

    iput-boolean v0, p0, LZ1/f;->E:Z

    .line 6
    invoke-static {p1}, LZ1/f$b;->e(LZ1/f$b;)Z

    move-result v0

    iput-boolean v0, p0, LZ1/f;->F:Z

    .line 7
    invoke-static {p1}, LZ1/f$b;->f(LZ1/f$b;)Z

    move-result v0

    iput-boolean v0, p0, LZ1/f;->G:Z

    .line 8
    invoke-static {p1}, LZ1/f$b;->g(LZ1/f$b;)Z

    move-result p1

    iput-boolean p1, p0, LZ1/f;->H:Z

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 10
    new-instance p1, LD1/V$d;

    invoke-direct {p1}, LD1/V$d;-><init>()V

    iput-object p1, p0, LZ1/f;->J:LD1/V$d;

    return-void
.end method

.method synthetic constructor <init>(LZ1/f$b;LZ1/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LZ1/f;-><init>(LZ1/f$b;)V

    return-void
.end method

.method private X(LD1/V;)V
    .locals 14

    .line 1
    iget-object v0, p0, LZ1/f;->J:LD1/V$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object v3, p1

    .line 5
    invoke-virtual {p1, v1, v0}, LD1/V;->r(ILD1/V$d;)LD1/V$d;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LZ1/f;->J:LD1/V$d;

    .line 9
    .line 10
    invoke-virtual {v0}, LD1/V$d;->f()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    iget-object v0, p0, LZ1/f;->K:LZ1/f$c;

    .line 15
    .line 16
    const-wide/high16 v6, -0x8000000000000000L

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-boolean v0, p0, LZ1/f;->F:Z

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-wide v8, p0, LZ1/f;->M:J

    .line 34
    .line 35
    sub-long/2addr v8, v4

    .line 36
    iget-wide v10, p0, LZ1/f;->D:J

    .line 37
    .line 38
    cmp-long v0, v10, v6

    .line 39
    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-wide v6, p0, LZ1/f;->N:J

    .line 44
    .line 45
    sub-long/2addr v6, v4

    .line 46
    :goto_0
    move-wide v4, v8

    .line 47
    goto :goto_4

    .line 48
    :cond_2
    :goto_1
    iget-wide v8, p0, LZ1/f;->C:J

    .line 49
    .line 50
    iget-wide v10, p0, LZ1/f;->D:J

    .line 51
    .line 52
    iget-boolean v0, p0, LZ1/f;->G:Z

    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget-object v0, p0, LZ1/f;->J:LD1/V$d;

    .line 57
    .line 58
    invoke-virtual {v0}, LD1/V$d;->d()J

    .line 59
    .line 60
    .line 61
    move-result-wide v12

    .line 62
    add-long/2addr v8, v12

    .line 63
    add-long/2addr v10, v12

    .line 64
    :cond_3
    add-long v12, v4, v8

    .line 65
    .line 66
    iput-wide v12, p0, LZ1/f;->M:J

    .line 67
    .line 68
    iget-wide v12, p0, LZ1/f;->D:J

    .line 69
    .line 70
    cmp-long v0, v12, v6

    .line 71
    .line 72
    if-nez v0, :cond_4

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    add-long v6, v4, v10

    .line 76
    .line 77
    :goto_2
    iput-wide v6, p0, LZ1/f;->N:J

    .line 78
    .line 79
    iget-object v0, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    move v2, v1

    .line 86
    :goto_3
    if-ge v2, v0, :cond_5

    .line 87
    .line 88
    iget-object v4, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    check-cast v4, LZ1/e;

    .line 95
    .line 96
    iget-wide v5, p0, LZ1/f;->M:J

    .line 97
    .line 98
    iget-wide v12, p0, LZ1/f;->N:J

    .line 99
    .line 100
    invoke-virtual {v4, v5, v6, v12, v13}, LZ1/e;->x(JJ)V

    .line 101
    .line 102
    .line 103
    add-int/lit8 v2, v2, 0x1

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_5
    move-wide v6, v10

    .line 107
    goto :goto_0

    .line 108
    :goto_4
    :try_start_0
    new-instance v2, LZ1/f$c;

    .line 109
    .line 110
    iget-boolean v8, p0, LZ1/f;->H:Z

    .line 111
    .line 112
    invoke-direct/range {v2 .. v8}, LZ1/f$c;-><init>(LD1/V;JJZ)V

    .line 113
    .line 114
    .line 115
    iput-object v2, p0, LZ1/f;->K:LZ1/f$c;
    :try_end_0
    .catch LZ1/f$d; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    .line 117
    invoke-virtual {p0, v2}, LZ1/a;->F(LD1/V;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :catch_0
    move-exception v0

    .line 122
    iput-object v0, p0, LZ1/f;->L:LZ1/f$d;

    .line 123
    .line 124
    :goto_5
    iget-object v0, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-ge v1, v0, :cond_6

    .line 131
    .line 132
    iget-object v0, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, LZ1/e;

    .line 139
    .line 140
    iget-object v2, p0, LZ1/f;->L:LZ1/f$d;

    .line 141
    .line 142
    invoke-virtual {v0, v2}, LZ1/e;->t(LZ1/f$d;)V

    .line 143
    .line 144
    .line 145
    add-int/lit8 v1, v1, 0x1

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_6
    return-void
.end method


# virtual methods
.method protected G()V
    .locals 1

    .line 1
    invoke-super {p0}, LZ1/h;->G()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LZ1/f;->L:LZ1/f$d;

    .line 6
    .line 7
    iput-object v0, p0, LZ1/f;->K:LZ1/f$c;

    .line 8
    .line 9
    return-void
.end method

.method protected T(LD1/V;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/f;->L:LZ1/f$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0, p1}, LZ1/f;->X(LD1/V;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public c(LD1/A;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, LZ1/p0;->f()LD1/A;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LD1/A;->f:LD1/A$d;

    .line 6
    .line 7
    iget-object v1, p1, LD1/A;->f:LD1/A$d;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LD1/A$d;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LZ1/p0;->A:LZ1/D;

    .line 16
    .line 17
    invoke-interface {v0, p1}, LZ1/D;->c(LD1/A;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public g(LZ1/C;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LZ1/p0;->A:LZ1/D;

    .line 11
    .line 12
    check-cast p1, LZ1/e;

    .line 13
    .line 14
    iget-object p1, p1, LZ1/e;->q:LZ1/C;

    .line 15
    .line 16
    invoke-interface {v0, p1}, LZ1/D;->g(LZ1/C;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-boolean p1, p0, LZ1/f;->F:Z

    .line 28
    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    iget-object p1, p0, LZ1/f;->K:LZ1/f$c;

    .line 32
    .line 33
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, LZ1/f$c;

    .line 38
    .line 39
    iget-object p1, p1, LZ1/w;->e:LD1/V;

    .line 40
    .line 41
    invoke-direct {p0, p1}, LZ1/f;->X(LD1/V;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public k()V
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/f;->L:LZ1/f$d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, LZ1/h;->k()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    throw v0
.end method

.method public u(LZ1/D$b;Ld2/b;J)LZ1/C;
    .locals 7

    .line 1
    new-instance v0, LZ1/e;

    .line 2
    .line 3
    iget-object v1, p0, LZ1/p0;->A:LZ1/D;

    .line 4
    .line 5
    invoke-interface {v1, p1, p2, p3, p4}, LZ1/D;->u(LZ1/D$b;Ld2/b;J)LZ1/C;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-boolean v2, p0, LZ1/f;->E:Z

    .line 10
    .line 11
    iget-wide v3, p0, LZ1/f;->M:J

    .line 12
    .line 13
    iget-wide v5, p0, LZ1/f;->N:J

    .line 14
    .line 15
    invoke-direct/range {v0 .. v6}, LZ1/e;-><init>(LZ1/C;ZJJ)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LZ1/f;->I:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-object v0
.end method
