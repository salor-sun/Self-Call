.class public abstract Lb0/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lq/F;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    sget-object v0, Lb0/k;->a:Lb0/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb0/k;->p()Lb0/F;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lb0/c;->b()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0}, Lb0/k;->p()Lb0/F;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Lb0/c;->b()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    sget-object v3, Lb0/r;->a:Lb0/r$a;

    .line 20
    .line 21
    invoke-virtual {v3}, Lb0/r$a;->b()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    shl-int/lit8 v2, v2, 0x6

    .line 26
    .line 27
    or-int/2addr v1, v2

    .line 28
    shl-int/lit8 v2, v4, 0xc

    .line 29
    .line 30
    or-int v4, v1, v2

    .line 31
    .line 32
    sget-object v1, Lb0/l;->g:Lb0/l$a;

    .line 33
    .line 34
    invoke-virtual {v0}, Lb0/k;->p()Lb0/F;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Lb0/l$a;->c(Lb0/c;)Lb0/l;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v0}, Lb0/k;->p()Lb0/F;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Lb0/c;->b()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-virtual {v0}, Lb0/k;->o()Lb0/c;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2}, Lb0/c;->b()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-virtual {v3}, Lb0/r$a;->b()I

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    shl-int/lit8 v2, v2, 0x6

    .line 63
    .line 64
    or-int/2addr v1, v2

    .line 65
    shl-int/lit8 v2, v6, 0xc

    .line 66
    .line 67
    or-int v6, v1, v2

    .line 68
    .line 69
    new-instance v7, Lb0/l;

    .line 70
    .line 71
    invoke-virtual {v0}, Lb0/k;->p()Lb0/F;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0}, Lb0/k;->o()Lb0/c;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v3}, Lb0/r$a;->b()I

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    const/4 v9, 0x0

    .line 84
    invoke-direct {v7, v1, v2, v8, v9}, Lb0/l;-><init>(Lb0/c;Lb0/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Lb0/k;->o()Lb0/c;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v1}, Lb0/c;->b()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-virtual {v0}, Lb0/k;->p()Lb0/F;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v2}, Lb0/c;->b()I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    invoke-virtual {v3}, Lb0/r$a;->b()I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    shl-int/lit8 v2, v2, 0x6

    .line 108
    .line 109
    or-int/2addr v1, v2

    .line 110
    shl-int/lit8 v2, v8, 0xc

    .line 111
    .line 112
    or-int v8, v1, v2

    .line 113
    .line 114
    move-object v1, v9

    .line 115
    new-instance v9, Lb0/l;

    .line 116
    .line 117
    invoke-virtual {v0}, Lb0/k;->o()Lb0/c;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v0}, Lb0/k;->p()Lb0/F;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v3}, Lb0/r$a;->b()I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    invoke-direct {v9, v2, v0, v3, v1}, Lb0/l;-><init>(Lb0/c;Lb0/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 130
    .line 131
    .line 132
    invoke-static/range {v4 .. v9}, Lq/o;->d(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Lq/F;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    sput-object v0, Lb0/m;->a:Lq/F;

    .line 137
    .line 138
    return-void
.end method

.method public static final a()Lq/F;
    .locals 1

    .line 1
    sget-object v0, Lb0/m;->a:Lq/F;

    .line 2
    .line 3
    return-object v0
.end method
