.class public final LO2/G;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/util/List;

.field private final b:Ljava/lang/String;

.field private final c:[Lh2/O;

.field private final d:LH1/k;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO2/G;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LO2/G;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    new-array p1, p1, [Lh2/O;

    .line 13
    .line 14
    iput-object p1, p0, LO2/G;->c:[Lh2/O;

    .line 15
    .line 16
    new-instance p1, LH1/k;

    .line 17
    .line 18
    new-instance p2, LO2/F;

    .line 19
    .line 20
    invoke-direct {p2, p0}, LO2/F;-><init>(LO2/G;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p1, p2}, LH1/k;-><init>(LH1/k$b;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LO2/G;->d:LH1/k;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic a(LO2/G;JLG1/H;)V
    .locals 0

    .line 1
    iget-object p0, p0, LO2/G;->c:[Lh2/O;

    .line 2
    .line 3
    invoke-static {p1, p2, p3, p0}, Lh2/f;->a(JLG1/H;[Lh2/O;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, LO2/G;->d:LH1/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LH1/k;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(JLG1/H;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO2/G;->d:LH1/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LH1/k;->a(JLG1/H;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(Lh2/r;LO2/L$d;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, LO2/G;->c:[Lh2/O;

    .line 4
    .line 5
    array-length v2, v2

    .line 6
    if-ge v1, v2, :cond_3

    .line 7
    .line 8
    invoke-virtual {p2}, LO2/L$d;->a()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, LO2/L$d;->c()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x3

    .line 16
    invoke-interface {p1, v2, v3}, Lh2/r;->f(II)Lh2/O;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, LO2/G;->a:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, LD1/v;

    .line 27
    .line 28
    iget-object v4, v3, LD1/v;->o:Ljava/lang/String;

    .line 29
    .line 30
    const-string v5, "application/cea-608"

    .line 31
    .line 32
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-nez v5, :cond_1

    .line 37
    .line 38
    const-string v5, "application/cea-708"

    .line 39
    .line 40
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_0

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    move v5, v0

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    :goto_1
    const/4 v5, 0x1

    .line 50
    :goto_2
    new-instance v6, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v7, "Invalid closed caption MIME type provided: "

    .line 56
    .line 57
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-static {v5, v6}, LG1/a;->b(ZLjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v5, v3, LD1/v;->a:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz v5, :cond_2

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_2
    invoke-virtual {p2}, LO2/L$d;->b()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    :goto_3
    new-instance v6, LD1/v$b;

    .line 80
    .line 81
    invoke-direct {v6}, LD1/v$b;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6, v5}, LD1/v$b;->j0(Ljava/lang/String;)LD1/v$b;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    iget-object v6, p0, LO2/G;->b:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v5, v6}, LD1/v$b;->W(Ljava/lang/String;)LD1/v$b;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v5, v4}, LD1/v$b;->y0(Ljava/lang/String;)LD1/v$b;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    iget v5, v3, LD1/v;->e:I

    .line 99
    .line 100
    invoke-virtual {v4, v5}, LD1/v$b;->A0(I)LD1/v$b;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    iget-object v5, v3, LD1/v;->d:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v4, v5}, LD1/v$b;->n0(Ljava/lang/String;)LD1/v$b;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    iget v5, v3, LD1/v;->L:I

    .line 111
    .line 112
    invoke-virtual {v4, v5}, LD1/v$b;->Q(I)LD1/v$b;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    iget-object v3, v3, LD1/v;->r:Ljava/util/List;

    .line 117
    .line 118
    invoke-virtual {v4, v3}, LD1/v$b;->k0(Ljava/util/List;)LD1/v$b;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v3}, LD1/v$b;->P()LD1/v;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-interface {v2, v3}, Lh2/O;->e(LD1/v;)V

    .line 127
    .line 128
    .line 129
    iget-object v3, p0, LO2/G;->c:[Lh2/O;

    .line 130
    .line 131
    aput-object v2, v3, v1

    .line 132
    .line 133
    add-int/lit8 v1, v1, 0x1

    .line 134
    .line 135
    goto/16 :goto_0

    .line 136
    .line 137
    :cond_3
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, LO2/G;->d:LH1/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LH1/k;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LO2/G;->d:LH1/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LH1/k;->g(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
