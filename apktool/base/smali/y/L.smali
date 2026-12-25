.class public final Ly/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/s;
.implements Ly/G;


# instance fields
.field private final a:Ly/b$d;

.field private final b:LT/d$c;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ly/b$d;LT/d$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly/L;->a:Ly/b$d;

    .line 5
    .line 6
    iput-object p2, p0, Ly/L;->b:LT/d$c;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic h([Landroidx/compose/ui/layout/m;Ly/L;II[ILandroidx/compose/ui/layout/m$a;)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Ly/L;->j([Landroidx/compose/ui/layout/m;Ly/L;II[ILandroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private final i(Landroidx/compose/ui/layout/m;Ly/I;II)I
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Ly/I;->a()Ly/v;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p2, 0x0

    .line 9
    :goto_0
    if-eqz p2, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/layout/m;->t0()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sub-int/2addr p3, v0

    .line 16
    sget-object v0, LK0/t;->q:LK0/t;

    .line 17
    .line 18
    invoke-virtual {p2, p3, v0, p1, p4}, Ly/v;->a(ILK0/t;Landroidx/compose/ui/layout/m;I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    iget-object p2, p0, Ly/L;->b:LT/d$c;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/layout/m;->t0()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    sub-int/2addr p3, p1

    .line 30
    const/4 p1, 0x0

    .line 31
    invoke-interface {p2, p1, p3}, LT/d$c;->a(II)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1
.end method

.method private static final j([Landroidx/compose/ui/layout/m;Ly/L;II[ILandroidx/compose/ui/layout/m$a;)LMa/D;
    .locals 13

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v1, v0, :cond_0

    .line 5
    .line 6
    aget-object v4, p0, v1

    .line 7
    .line 8
    add-int/lit8 v10, v2, 0x1

    .line 9
    .line 10
    invoke-static {v4}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v4}, Ly/F;->c(Landroidx/compose/ui/layout/m;)Ly/I;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    move v11, p2

    .line 18
    move/from16 v12, p3

    .line 19
    .line 20
    invoke-direct {p1, v4, v3, p2, v12}, Ly/L;->i(Landroidx/compose/ui/layout/m;Ly/I;II)I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    aget v5, p4, v2

    .line 25
    .line 26
    const/4 v8, 0x4

    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    move-object/from16 v3, p5

    .line 30
    .line 31
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/m$a;->L(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    move v2, v10

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 39
    .line 40
    return-object p0
.end method


# virtual methods
.method public b(IIIIZ)J
    .locals 0

    .line 1
    invoke-static {p5, p1, p2, p3, p4}, Ly/J;->a(ZIIII)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public c(I[I[ILandroidx/compose/ui/layout/j;)V
    .locals 6

    .line 1
    iget-object v0, p0, Ly/L;->a:Ly/b$d;

    .line 2
    .line 3
    invoke-interface {p4}, Lm0/h;->getLayoutDirection()LK0/t;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    move v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v5, p3

    .line 10
    move-object v1, p4

    .line 11
    invoke-interface/range {v0 .. v5}, Ly/b$d;->c(LK0/d;I[ILK0/t;[I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;
    .locals 15

    .line 1
    invoke-static/range {p3 .. p4}, LK0/b;->n(J)I

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    invoke-static/range {p3 .. p4}, LK0/b;->m(J)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-static/range {p3 .. p4}, LK0/b;->l(J)I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    invoke-static/range {p3 .. p4}, LK0/b;->k(J)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    iget-object v0, p0, Ly/L;->a:Ly/b$d;

    .line 18
    .line 19
    invoke-interface {v0}, Ly/b$d;->a()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    move-object/from16 v6, p1

    .line 24
    .line 25
    invoke-interface {v6, v0}, LK0/d;->i0(F)I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    new-array v8, v0, [Landroidx/compose/ui/layout/m;

    .line 34
    .line 35
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v10

    .line 39
    const/16 v13, 0xc00

    .line 40
    .line 41
    const/4 v14, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v12, 0x0

    .line 45
    move-object v0, p0

    .line 46
    move-object/from16 v7, p2

    .line 47
    .line 48
    invoke-static/range {v0 .. v14}, Ly/H;->b(Ly/G;IIIIILandroidx/compose/ui/layout/j;Ljava/util/List;[Landroidx/compose/ui/layout/m;II[IIILjava/lang/Object;)Lm0/t;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    return-object v1
.end method

.method public e([Landroidx/compose/ui/layout/m;Landroidx/compose/ui/layout/j;I[III[IIII)Lm0/t;
    .locals 7

    .line 1
    new-instance v0, Ly/K;

    .line 2
    .line 3
    move-object v2, p0

    .line 4
    move-object v1, p1

    .line 5
    move v4, p3

    .line 6
    move-object v5, p4

    .line 7
    move v3, p6

    .line 8
    invoke-direct/range {v0 .. v5}, Ly/K;-><init>([Landroidx/compose/ui/layout/m;Ly/L;II[I)V

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    move v1, p5

    .line 15
    move v2, p6

    .line 16
    move-object v4, v0

    .line 17
    move-object v0, p2

    .line 18
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/j;->k0(Landroidx/compose/ui/layout/j;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lm0/t;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Ly/L;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Ly/L;

    .line 12
    .line 13
    iget-object v1, p0, Ly/L;->a:Ly/b$d;

    .line 14
    .line 15
    iget-object v3, p1, Ly/L;->a:Ly/b$d;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Ly/L;->b:LT/d$c;

    .line 25
    .line 26
    iget-object p1, p1, Ly/L;->b:LT/d$c;

    .line 27
    .line 28
    invoke-static {v1, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    return v0
.end method

.method public f(Landroidx/compose/ui/layout/m;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/layout/m;->C0()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public g(Landroidx/compose/ui/layout/m;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/layout/m;->t0()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Ly/L;->a:Ly/b$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Ly/L;->b:LT/d$c;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "RowMeasurePolicy(horizontalArrangement="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Ly/L;->a:Ly/b$d;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", verticalAlignment="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Ly/L;->b:LT/d$c;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x29

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
