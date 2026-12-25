.class public final LT1/a;
.super LK1/h;
.source "SourceFile"

# interfaces
.implements LT1/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT1/a$b;,
        LT1/a$c;
    }
.end annotation


# instance fields
.field private final o:Landroid/content/Context;

.field private final p:I


# direct methods
.method private constructor <init>(Landroid/content/Context;LT1/a$b;I)V
    .locals 1

    const/4 p2, 0x1

    .line 2
    new-array v0, p2, [LK1/f;

    new-array p2, p2, [LT1/d;

    invoke-direct {p0, v0, p2}, LK1/h;-><init>([LK1/f;[LK1/g;)V

    .line 3
    iput-object p1, p0, LT1/a;->o:Landroid/content/Context;

    .line 4
    iput p3, p0, LT1/a;->p:I

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;LT1/a$b;ILT1/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LT1/a;-><init>(Landroid/content/Context;LT1/a$b;I)V

    return-void
.end method

.method static synthetic y(LT1/a;LK1/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LK1/h;->u(LK1/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method protected A(Ljava/lang/Throwable;)LT1/c;
    .locals 2

    .line 1
    new-instance v0, LT1/c;

    .line 2
    .line 3
    const-string v1, "Unexpected decode error"

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, LT1/c;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method protected B(LK1/f;LT1/d;Z)LT1/c;
    .locals 6

    .line 1
    iget-object p3, p1, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-static {p3}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->hasArray()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    move v0, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-static {v0}, LG1/a;->a(Z)V

    .line 27
    .line 28
    .line 29
    :try_start_0
    iget v0, p0, LT1/a;->p:I

    .line 30
    .line 31
    const/4 v2, -0x1

    .line 32
    if-eq v0, v2, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    iget-object v0, p0, LT1/a;->o:Landroid/content/Context;

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    invoke-static {v0}, LG1/Y;->Z(Landroid/content/Context;)Landroid/graphics/Point;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget v3, v0, Landroid/graphics/Point;->x:I

    .line 44
    .line 45
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 46
    .line 47
    iget-object v4, p1, LK1/f;->r:LD1/v;

    .line 48
    .line 49
    if-eqz v4, :cond_3

    .line 50
    .line 51
    iget v5, v4, LD1/v;->N:I

    .line 52
    .line 53
    if-eq v5, v2, :cond_2

    .line 54
    .line 55
    mul-int/2addr v3, v5

    .line 56
    :cond_2
    iget v4, v4, LD1/v;->O:I

    .line 57
    .line 58
    if-eq v4, v2, :cond_3

    .line 59
    .line 60
    mul-int/2addr v0, v4

    .line 61
    goto :goto_1

    .line 62
    :catch_0
    move-exception p1

    .line 63
    goto :goto_3

    .line 64
    :catch_1
    move-exception p1

    .line 65
    goto :goto_4

    .line 66
    :cond_3
    :goto_1
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    mul-int/lit8 v0, v0, 0x2

    .line 71
    .line 72
    sub-int/2addr v0, v1

    .line 73
    goto :goto_2

    .line 74
    :cond_4
    const/16 v0, 0x1000

    .line 75
    .line 76
    :goto_2
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->array()[B

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p3}, Ljava/nio/Buffer;->remaining()I

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    const/4 v2, 0x0

    .line 85
    invoke-static {v1, p3, v2, v0}, LI1/c;->a([BILandroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    iput-object p3, p2, LT1/d;->u:Landroid/graphics/Bitmap;
    :try_end_0
    .catch LD1/J; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 90
    .line 91
    iget-wide v0, p1, LK1/f;->v:J

    .line 92
    .line 93
    iput-wide v0, p2, LK1/g;->r:J

    .line 94
    .line 95
    return-object v2

    .line 96
    :goto_3
    new-instance p2, LT1/c;

    .line 97
    .line 98
    invoke-direct {p2, p1}, LT1/c;-><init>(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    return-object p2

    .line 102
    :goto_4
    new-instance p2, LT1/c;

    .line 103
    .line 104
    const-string p3, "Could not decode image data with BitmapFactory."

    .line 105
    .line 106
    invoke-direct {p2, p3, p1}, LT1/c;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    return-object p2
.end method

.method public bridge synthetic b()LT1/d;
    .locals 1

    .line 1
    invoke-super {p0}, LK1/h;->p()LK1/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LT1/d;

    .line 6
    .line 7
    return-object v0
.end method

.method protected j()LK1/f;
    .locals 2

    .line 1
    new-instance v0, LK1/f;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LK1/f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method protected bridge synthetic k()LK1/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, LT1/a;->z()LT1/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected bridge synthetic l(Ljava/lang/Throwable;)LK1/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LT1/a;->A(Ljava/lang/Throwable;)LT1/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected bridge synthetic m(LK1/f;LK1/g;Z)LK1/e;
    .locals 0

    .line 1
    check-cast p2, LT1/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LT1/a;->B(LK1/f;LT1/d;Z)LT1/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected z()LT1/d;
    .locals 1

    .line 1
    new-instance v0, LT1/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LT1/a$a;-><init>(LT1/a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
