.class public final Lo0/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/i;
.implements Lo0/o0;
.implements Lm0/m;
.implements Lv0/n;
.implements Lo0/g;
.implements Lo0/n0$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/I$d;,
        Lo0/I$e;,
        Lo0/I$f;,
        Lo0/I$g;,
        Lo0/I$h;
    }
.end annotation


# static fields
.field public static final g0:Lo0/I$d;

.field public static final h0:I

.field private static final i0:Lo0/I$f;

.field private static final j0:Lab/a;

.field private static final k0:Landroidx/compose/ui/platform/d1;

.field private static final l0:Ljava/util/Comparator;


# instance fields
.field private final A:Lo0/Z;

.field private B:LI/c;

.field private C:Z

.field private D:Lo0/I;

.field private E:Lo0/n0;

.field private F:I

.field private G:Z

.field private H:Z

.field private I:Lv0/l;

.field private J:Z

.field private final K:LI/c;

.field private L:Z

.field private M:Lm0/s;

.field private N:LK0/d;

.field private O:LK0/t;

.field private P:Landroidx/compose/ui/platform/d1;

.field private Q:LG/I;

.field private R:Lo0/I$g;

.field private S:Lo0/I$g;

.field private T:Z

.field private final U:Lo0/b0;

.field private final V:Lo0/N;

.field private W:Landroidx/compose/ui/layout/h;

.field private X:Lo0/d0;

.field private Y:Z

.field private Z:Landroidx/compose/ui/e;

.field private a0:Landroidx/compose/ui/e;

.field private b0:Lkotlin/jvm/functions/Function1;

.field private c0:Lkotlin/jvm/functions/Function1;

.field private d0:Z

.field private e0:I

.field private f0:Z

.field private final q:Z

.field private r:I

.field private s:J

.field private t:J

.field private u:J

.field private v:Z

.field private w:I

.field private x:Z

.field private y:Lo0/I;

.field private z:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo0/I$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo0/I$d;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo0/I;->g0:Lo0/I$d;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lo0/I;->h0:I

    .line 12
    .line 13
    new-instance v0, Lo0/I$c;

    .line 14
    .line 15
    invoke-direct {v0}, Lo0/I$c;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lo0/I;->i0:Lo0/I$f;

    .line 19
    .line 20
    sget-object v0, Lo0/I$a;->r:Lo0/I$a;

    .line 21
    .line 22
    sput-object v0, Lo0/I;->j0:Lab/a;

    .line 23
    .line 24
    new-instance v0, Lo0/I$b;

    .line 25
    .line 26
    invoke-direct {v0}, Lo0/I$b;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lo0/I;->k0:Landroidx/compose/ui/platform/d1;

    .line 30
    .line 31
    new-instance v0, Lo0/H;

    .line 32
    .line 33
    invoke-direct {v0}, Lo0/H;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lo0/I;->l0:Ljava/util/Comparator;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p1, p0, Lo0/I;->q:Z

    .line 3
    iput p2, p0, Lo0/I;->r:I

    .line 4
    sget-object p1, LK0/n;->b:LK0/n$a;

    invoke-virtual {p1}, LK0/n$a;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lo0/I;->s:J

    .line 5
    sget-object p2, LK0/r;->b:LK0/r$a;

    invoke-virtual {p2}, LK0/r$a;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lo0/I;->t:J

    .line 6
    invoke-virtual {p1}, LK0/n$a;->a()J

    move-result-wide p1

    iput-wide p1, p0, Lo0/I;->u:J

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lo0/I;->v:Z

    .line 8
    new-instance p2, Lo0/Z;

    .line 9
    new-instance v0, LI/c;

    const/16 v1, 0x10

    new-array v2, v1, [Lo0/I;

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 10
    new-instance v2, Lo0/I$i;

    invoke-direct {v2, p0}, Lo0/I$i;-><init>(Lo0/I;)V

    invoke-direct {p2, v0, v2}, Lo0/Z;-><init>(LI/c;Lab/a;)V

    iput-object p2, p0, Lo0/I;->A:Lo0/Z;

    .line 11
    new-instance p2, LI/c;

    new-array v0, v1, [Lo0/I;

    invoke-direct {p2, v0, v3}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 12
    iput-object p2, p0, Lo0/I;->K:LI/c;

    .line 13
    iput-boolean p1, p0, Lo0/I;->L:Z

    .line 14
    sget-object p2, Lo0/I;->i0:Lo0/I$f;

    iput-object p2, p0, Lo0/I;->M:Lm0/s;

    .line 15
    invoke-static {}, Lo0/M;->a()LK0/d;

    move-result-object p2

    iput-object p2, p0, Lo0/I;->N:LK0/d;

    .line 16
    sget-object p2, LK0/t;->q:LK0/t;

    iput-object p2, p0, Lo0/I;->O:LK0/t;

    .line 17
    sget-object p2, Lo0/I;->k0:Landroidx/compose/ui/platform/d1;

    iput-object p2, p0, Lo0/I;->P:Landroidx/compose/ui/platform/d1;

    .line 18
    sget-object p2, LG/I;->a:LG/I$a;

    invoke-virtual {p2}, LG/I$a;->a()LG/I;

    move-result-object p2

    iput-object p2, p0, Lo0/I;->Q:LG/I;

    .line 19
    sget-object p2, Lo0/I$g;->s:Lo0/I$g;

    iput-object p2, p0, Lo0/I;->R:Lo0/I$g;

    .line 20
    iput-object p2, p0, Lo0/I;->S:Lo0/I$g;

    .line 21
    new-instance p2, Lo0/b0;

    invoke-direct {p2, p0}, Lo0/b0;-><init>(Lo0/I;)V

    iput-object p2, p0, Lo0/I;->U:Lo0/b0;

    .line 22
    new-instance p2, Lo0/N;

    invoke-direct {p2, p0}, Lo0/N;-><init>(Lo0/I;)V

    iput-object p2, p0, Lo0/I;->V:Lo0/N;

    .line 23
    iput-boolean p1, p0, Lo0/I;->Y:Z

    .line 24
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    iput-object p1, p0, Lo0/I;->Z:Landroidx/compose/ui/e;

    return-void
.end method

.method public synthetic constructor <init>(ZIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    .line 25
    invoke-static {}, Lv0/r;->a()I

    move-result p2

    .line 26
    :cond_1
    invoke-direct {p0, p1, p2}, Lo0/I;-><init>(ZI)V

    return-void
.end method

.method private final A0()LS/f;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/I;->P()LG/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, LS/j;->c()LG/D;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, LG/I;->a(LG/D;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LS/f;

    .line 14
    .line 15
    return-object v0
.end method

.method private final B()V
    .locals 6

    .line 1
    iget-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 2
    .line 3
    iput-object v0, p0, Lo0/I;->S:Lo0/I$g;

    .line 4
    .line 5
    sget-object v0, Lo0/I$g;->s:Lo0/I$g;

    .line 6
    .line 7
    iput-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 8
    .line 9
    invoke-virtual {p0}, Lo0/I;->F0()LI/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, v0, LI/c;->q:[Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {v0}, LI/c;->o()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-ge v2, v0, :cond_1

    .line 21
    .line 22
    aget-object v3, v1, v2

    .line 23
    .line 24
    check-cast v3, Lo0/I;

    .line 25
    .line 26
    iget-object v4, v3, Lo0/I;->R:Lo0/I$g;

    .line 27
    .line 28
    sget-object v5, Lo0/I$g;->r:Lo0/I$g;

    .line 29
    .line 30
    if-ne v4, v5, :cond_0

    .line 31
    .line 32
    invoke-direct {v3}, Lo0/I;->B()V

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-void
.end method

.method private final D(I)Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    if-ge v2, p1, :cond_0

    .line 9
    .line 10
    const-string v3, "  "

    .line 11
    .line 12
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string v2, "|-"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lo0/I;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/16 v2, 0xa

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lo0/I;->F0()LI/c;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v3, v2, LI/c;->q:[Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {v2}, LI/c;->o()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    move v4, v1

    .line 46
    :goto_1
    if-ge v4, v2, :cond_1

    .line 47
    .line 48
    aget-object v5, v3, v4

    .line 49
    .line 50
    check-cast v5, Lo0/I;

    .line 51
    .line 52
    add-int/lit8 v6, p1, 0x1

    .line 53
    .line 54
    invoke-direct {v5, v6}, Lo0/I;->D(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    add-int/lit8 v4, v4, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-nez p1, :cond_2

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    add-int/lit8 p1, p1, -0x1

    .line 75
    .line 76
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    const-string v0, "substring(...)"

    .line 81
    .line 82
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-object p1

    .line 86
    :cond_2
    return-object v0
.end method

.method private final D0()F
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/W;->y1()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method static synthetic E(Lo0/I;IILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Lo0/I;->D(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final F1(Lo0/I;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/I;->y:Lo0/I;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iput-object p1, p0, Lo0/I;->y:Lo0/I;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lo0/I;->V:Lo0/N;

    .line 14
    .line 15
    invoke-virtual {p1}, Lo0/N;->a()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lo0/d0;->s2()Lo0/d0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1}, Lo0/d0;->b2()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Lo0/d0;->s2()Lo0/d0;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object p1, p0, Lo0/I;->V:Lo0/N;

    .line 47
    .line 48
    invoke-virtual {p1}, Lo0/N;->I()V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p0}, Lo0/I;->N0()V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public static synthetic H0(Lo0/I;JLo0/w;IZILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    sget-object p4, Li0/L;->a:Li0/L$a;

    .line 6
    .line 7
    invoke-virtual {p4}, Li0/L$a;->e()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    :cond_0
    move v4, p4

    .line 12
    and-int/lit8 p4, p6, 0x8

    .line 13
    .line 14
    if-eqz p4, :cond_1

    .line 15
    .line 16
    const/4 p5, 0x1

    .line 17
    :cond_1
    move-object v0, p0

    .line 18
    move-wide v1, p1

    .line 19
    move-object v3, p3

    .line 20
    move v5, p5

    .line 21
    invoke-virtual/range {v0 .. v5}, Lo0/I;->G0(JLo0/w;IZ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private final I(Lo0/I;)Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Cannot insert "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, " because it already has a parent or an owner. This tree: "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x1

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static {p0, v1, v2, v3}, Lo0/I;->E(Lo0/I;IILjava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v4, " Other tree: "

    .line 30
    .line 31
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object p1, p1, Lo0/I;->D:Lo0/I;

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-static {p1, v1, v2, v3}, Lo0/I;->E(Lo0/I;IILjava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public static synthetic J0(Lo0/I;JLo0/w;IZILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    sget-object p4, Li0/L;->a:Li0/L$a;

    .line 6
    .line 7
    invoke-virtual {p4}, Li0/L$a;->d()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    :cond_0
    move v4, p4

    .line 12
    and-int/lit8 p4, p6, 0x8

    .line 13
    .line 14
    if-eqz p4, :cond_1

    .line 15
    .line 16
    const/4 p5, 0x1

    .line 17
    :cond_1
    move-object v0, p0

    .line 18
    move-wide v1, p1

    .line 19
    move-object v3, p3

    .line 20
    move v5, p5

    .line 21
    invoke-virtual/range {v0 .. v5}, Lo0/I;->I0(JLo0/w;IZ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private final S0()V
    .locals 1

    .line 1
    iget v0, p0, Lo0/I;->z:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lo0/I;->C:Z

    .line 7
    .line 8
    :cond_0
    iget-boolean v0, p0, Lo0/I;->q:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lo0/I;->D:Lo0/I;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-direct {v0}, Lo0/I;->S0()V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public static synthetic X0(Lo0/I;LK0/b;ILjava/lang/Object;)Z
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lo0/I;->V:Lo0/N;

    .line 6
    .line 7
    invoke-virtual {p1}, Lo0/N;->k()LK0/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lo0/I;->W0(LK0/b;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private final e1(Lo0/I;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 10
    .line 11
    invoke-virtual {v0}, Lo0/N;->c()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lo0/N;->L(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lo0/I;->E:Lo0/n0;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Lo0/I;->F()V

    .line 25
    .line 26
    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    iput-object v0, p1, Lo0/I;->D:Lo0/I;

    .line 29
    .line 30
    iget v1, p1, Lo0/I;->e0:I

    .line 31
    .line 32
    if-lez v1, :cond_2

    .line 33
    .line 34
    iget v1, p0, Lo0/I;->e0:I

    .line 35
    .line 36
    add-int/lit8 v1, v1, -0x1

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lo0/I;->C1(I)V

    .line 39
    .line 40
    .line 41
    :cond_2
    invoke-virtual {p1}, Lo0/I;->s0()Lo0/d0;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1, v0}, Lo0/d0;->a3(Lo0/d0;)V

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p1, Lo0/I;->q:Z

    .line 49
    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    iget v1, p0, Lo0/I;->z:I

    .line 53
    .line 54
    add-int/lit8 v1, v1, -0x1

    .line 55
    .line 56
    iput v1, p0, Lo0/I;->z:I

    .line 57
    .line 58
    iget-object p1, p1, Lo0/I;->A:Lo0/Z;

    .line 59
    .line 60
    invoke-virtual {p1}, Lo0/Z;->c()LI/c;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget-object v1, p1, LI/c;->q:[Ljava/lang/Object;

    .line 65
    .line 66
    invoke-virtual {p1}, LI/c;->o()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    const/4 v2, 0x0

    .line 71
    :goto_0
    if-ge v2, p1, :cond_3

    .line 72
    .line 73
    aget-object v3, v1, v2

    .line 74
    .line 75
    check-cast v3, Lo0/I;

    .line 76
    .line 77
    invoke-virtual {v3}, Lo0/I;->s0()Lo0/d0;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v3, v0}, Lo0/d0;->a3(Lo0/d0;)V

    .line 82
    .line 83
    .line 84
    add-int/lit8 v2, v2, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    invoke-direct {p0}, Lo0/I;->S0()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lo0/I;->h1()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method private final f1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->N0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lo0/I;->L0()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lo0/I;->M0()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private final j1()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lo0/I;->C:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lo0/I;->C:Z

    .line 7
    .line 8
    iget-object v1, p0, Lo0/I;->B:LI/c;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LI/c;

    .line 13
    .line 14
    const/16 v2, 0x10

    .line 15
    .line 16
    new-array v2, v2, [Lo0/I;

    .line 17
    .line 18
    invoke-direct {v1, v2, v0}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lo0/I;->B:LI/c;

    .line 22
    .line 23
    :cond_0
    invoke-virtual {v1}, LI/c;->l()V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lo0/I;->A:Lo0/Z;

    .line 27
    .line 28
    invoke-virtual {v2}, Lo0/Z;->c()LI/c;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget-object v3, v2, LI/c;->q:[Ljava/lang/Object;

    .line 33
    .line 34
    invoke-virtual {v2}, LI/c;->o()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    :goto_0
    if-ge v0, v2, :cond_2

    .line 39
    .line 40
    aget-object v4, v3, v0

    .line 41
    .line 42
    check-cast v4, Lo0/I;

    .line 43
    .line 44
    iget-boolean v5, v4, Lo0/I;->q:Z

    .line 45
    .line 46
    if-eqz v5, :cond_1

    .line 47
    .line 48
    invoke-virtual {v4}, Lo0/I;->F0()LI/c;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v1}, LI/c;->o()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    invoke-virtual {v1, v5, v4}, LI/c;->e(ILI/c;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    invoke-virtual {v1, v4}, LI/c;->b(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 67
    .line 68
    invoke-virtual {v0}, Lo0/N;->C()V

    .line 69
    .line 70
    .line 71
    :cond_3
    return-void
.end method

.method public static synthetic l1(Lo0/I;LK0/b;ILjava/lang/Object;)Z
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lo0/I;->V:Lo0/N;

    .line 6
    .line 7
    invoke-virtual {p1}, Lo0/N;->j()LK0/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lo0/I;->k1(LK0/b;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static synthetic p(Lo0/I;Lo0/I;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lo0/I;->q(Lo0/I;Lo0/I;)I

    move-result p0

    return p0
.end method

.method private static final q(Lo0/I;Lo0/I;)I
    .locals 2

    .line 1
    invoke-direct {p0}, Lo0/I;->D0()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p1}, Lo0/I;->D0()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    cmpg-float v0, v0, v1

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lo0/I;->x0()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-virtual {p1}, Lo0/I;->x0()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-static {p0, p1}, Lbb/n;->h(II)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_0
    invoke-direct {p0}, Lo0/I;->D0()F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-direct {p1}, Lo0/I;->D0()F

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-static {p0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method public static synthetic q1(Lo0/I;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lo0/I;->p1(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic r()Lab/a;
    .locals 1

    .line 1
    sget-object v0, Lo0/I;->j0:Lab/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic s()Ljava/util/Comparator;
    .locals 1

    .line 1
    sget-object v0, Lo0/I;->l0:Ljava/util/Comparator;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic s1(Lo0/I;ZZZILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move p2, v0

    .line 12
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 13
    .line 14
    if-eqz p4, :cond_2

    .line 15
    .line 16
    move p3, v0

    .line 17
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lo0/I;->r1(ZZZ)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static final synthetic t(Lo0/I;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/I;->G:Z

    .line 2
    .line 3
    return-void
.end method

.method private final u(Landroidx/compose/ui/e;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {v0, v2}, Lo0/b0;->p(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v2, p0, Lo0/I;->U:Lo0/b0;

    .line 14
    .line 15
    const/16 v3, 0x400

    .line 16
    .line 17
    invoke-static {v3}, Lo0/f0;->a(I)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {v2, v4}, Lo0/b0;->p(I)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    iput-object p1, p0, Lo0/I;->Z:Landroidx/compose/ui/e;

    .line 26
    .line 27
    iget-object v4, p0, Lo0/I;->U:Lo0/b0;

    .line 28
    .line 29
    invoke-virtual {v4, p1}, Lo0/b0;->E(Landroidx/compose/ui/e;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lo0/I;->U:Lo0/b0;

    .line 33
    .line 34
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p1, v1}, Lo0/b0;->p(I)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    iget-object v1, p0, Lo0/I;->U:Lo0/b0;

    .line 43
    .line 44
    invoke-static {v3}, Lo0/f0;->a(I)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-virtual {v1, v3}, Lo0/b0;->p(I)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    iget-object v3, p0, Lo0/I;->V:Lo0/N;

    .line 53
    .line 54
    invoke-virtual {v3}, Lo0/N;->Z()V

    .line 55
    .line 56
    .line 57
    iget-object v3, p0, Lo0/I;->y:Lo0/I;

    .line 58
    .line 59
    if-nez v3, :cond_0

    .line 60
    .line 61
    iget-object v3, p0, Lo0/I;->U:Lo0/b0;

    .line 62
    .line 63
    const/16 v4, 0x200

    .line 64
    .line 65
    invoke-static {v4}, Lo0/f0;->a(I)I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    invoke-virtual {v3, v4}, Lo0/b0;->p(I)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_0

    .line 74
    .line 75
    invoke-direct {p0, p0}, Lo0/I;->F1(Lo0/I;)V

    .line 76
    .line 77
    .line 78
    :cond_0
    if-ne v0, p1, :cond_2

    .line 79
    .line 80
    if-eq v2, v1, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    return-void

    .line 84
    :cond_2
    :goto_0
    invoke-static {p0}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {v0}, Lo0/n0;->getRectManager()Lw0/b;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0, p0, v1, p1}, Lw0/b;->p(Lo0/I;ZZ)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public static synthetic u1(Lo0/I;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lo0/I;->t1(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic w1(Lo0/I;ZZZILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move p2, v0

    .line 12
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 13
    .line 14
    if-eqz p4, :cond_2

    .line 15
    .line 16
    move p3, v0

    .line 17
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lo0/I;->v1(ZZZ)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private final y1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/b0;->x()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final z()Lv0/l;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo0/I;->J:Z

    .line 3
    .line 4
    new-instance v0, Lbb/D;

    .line 5
    .line 6
    invoke-direct {v0}, Lbb/D;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lv0/l;

    .line 10
    .line 11
    invoke-direct {v1}, Lv0/l;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-static {p0}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Lo0/n0;->getSnapshotObserver()Lo0/p0;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lo0/I$j;

    .line 25
    .line 26
    invoke-direct {v2, p0, v0}, Lo0/I$j;-><init>(Lo0/I;Lbb/D;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p0, v2}, Lo0/p0;->i(Lo0/I;Lab/a;)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    iput-boolean v1, p0, Lo0/I;->J:Z

    .line 34
    .line 35
    iget-object v0, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lv0/l;

    .line 38
    .line 39
    return-object v0
.end method


# virtual methods
.method public final A()V
    .locals 6

    .line 1
    iget-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 2
    .line 3
    iput-object v0, p0, Lo0/I;->S:Lo0/I$g;

    .line 4
    .line 5
    sget-object v0, Lo0/I$g;->s:Lo0/I$g;

    .line 6
    .line 7
    iput-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 8
    .line 9
    invoke-virtual {p0}, Lo0/I;->F0()LI/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, v0, LI/c;->q:[Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {v0}, LI/c;->o()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-ge v2, v0, :cond_1

    .line 21
    .line 22
    aget-object v3, v1, v2

    .line 23
    .line 24
    check-cast v3, Lo0/I;

    .line 25
    .line 26
    iget-object v4, v3, Lo0/I;->R:Lo0/I$g;

    .line 27
    .line 28
    sget-object v5, Lo0/I$g;->s:Lo0/I$g;

    .line 29
    .line 30
    if-eq v4, v5, :cond_0

    .line 31
    .line 32
    invoke-virtual {v3}, Lo0/I;->A()V

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-void
.end method

.method public final A1(Ljava/lang/Throwable;)Ljava/lang/Void;
    .locals 1

    .line 1
    invoke-direct {p0}, Lo0/I;->A0()LS/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1, p0}, LS/f;->a(Ljava/lang/Throwable;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    throw p1
.end method

.method public B0()Landroidx/compose/ui/platform/d1;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->P:Landroidx/compose/ui/platform/d1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final B1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/I;->T:Z

    .line 2
    .line 3
    return-void
.end method

.method public C(LK0/t;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->O:LK0/t;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lo0/I;->O:LK0/t;

    .line 6
    .line 7
    invoke-direct {p0}, Lo0/I;->f1()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lo0/I;->U:Lo0/b0;

    .line 11
    .line 12
    invoke-virtual {p1}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Lo0/j;->X()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public C0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->A()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final C1(I)V
    .locals 2

    .line 1
    iget v0, p0, Lo0/I;->e0:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_2

    .line 4
    .line 5
    if-lez p1, :cond_0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget v1, v0, Lo0/I;->e0:I

    .line 16
    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lo0/I;->C1(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    if-nez p1, :cond_1

    .line 23
    .line 24
    iget v0, p0, Lo0/I;->e0:I

    .line 25
    .line 26
    if-lez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget v1, v0, Lo0/I;->e0:I

    .line 35
    .line 36
    add-int/lit8 v1, v1, -0x1

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lo0/I;->C1(I)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iput p1, p0, Lo0/I;->e0:I

    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final D1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/I;->Y:Z

    .line 2
    .line 3
    return-void
.end method

.method public final E0()LI/c;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lo0/I;->L:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lo0/I;->K:LI/c;

    .line 6
    .line 7
    invoke-virtual {v0}, LI/c;->l()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lo0/I;->K:LI/c;

    .line 11
    .line 12
    invoke-virtual {p0}, Lo0/I;->F0()LI/c;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0}, LI/c;->o()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {v0, v2, v1}, LI/c;->e(ILI/c;)Z

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lo0/I;->K:LI/c;

    .line 24
    .line 25
    sget-object v1, Lo0/I;->l0:Ljava/util/Comparator;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, LI/c;->A(Ljava/util/Comparator;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lo0/I;->L:Z

    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lo0/I;->K:LI/c;

    .line 34
    .line 35
    return-object v0
.end method

.method public final E1(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lo0/I;->t:J

    .line 2
    .line 3
    return-void
.end method

.method public final F()V
    .locals 8

    .line 1
    iget-object v0, p0, Lo0/I;->E:Lo0/n0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v4, "Cannot detach node that is already detached!  Tree: "

    .line 14
    .line 15
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-static {v4, v3, v1, v2}, Lo0/I;->E(Lo0/I;IILjava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 36
    .line 37
    .line 38
    new-instance v0, LMa/g;

    .line 39
    .line 40
    invoke-direct {v0}, LMa/g;-><init>()V

    .line 41
    .line 42
    .line 43
    throw v0

    .line 44
    :cond_1
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    invoke-virtual {v4}, Lo0/I;->L0()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4}, Lo0/I;->N0()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    sget-object v5, Lo0/I$g;->s:Lo0/I$g;

    .line 61
    .line 62
    invoke-virtual {v4, v5}, Lo0/W;->S1(Lo0/I$g;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    invoke-virtual {v4, v5}, Lo0/U;->Q1(Lo0/I$g;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object v4, p0, Lo0/I;->V:Lo0/N;

    .line 75
    .line 76
    invoke-virtual {v4}, Lo0/N;->K()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v5}, Lo0/d0;->s2()Lo0/d0;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    :goto_0
    invoke-static {v4, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-nez v6, :cond_3

    .line 96
    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    invoke-virtual {v4}, Lo0/d0;->J2()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v4}, Lo0/d0;->s2()Lo0/d0;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    goto :goto_0

    .line 107
    :cond_3
    iget-object v4, p0, Lo0/I;->c0:Lkotlin/jvm/functions/Function1;

    .line 108
    .line 109
    if-eqz v4, :cond_4

    .line 110
    .line 111
    invoke-interface {v4, v0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    :cond_4
    sget-boolean v4, LT/f;->c:Z

    .line 115
    .line 116
    const/16 v5, 0x8

    .line 117
    .line 118
    if-nez v4, :cond_5

    .line 119
    .line 120
    iget-object v4, p0, Lo0/I;->U:Lo0/b0;

    .line 121
    .line 122
    invoke-static {v5}, Lo0/f0;->a(I)I

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    invoke-virtual {v4, v6}, Lo0/b0;->p(I)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-eqz v4, :cond_5

    .line 131
    .line 132
    invoke-virtual {p0}, Lo0/I;->R0()V

    .line 133
    .line 134
    .line 135
    :cond_5
    iget-object v4, p0, Lo0/I;->U:Lo0/b0;

    .line 136
    .line 137
    invoke-virtual {v4}, Lo0/b0;->z()V

    .line 138
    .line 139
    .line 140
    invoke-static {p0, v1}, Lo0/I;->t(Lo0/I;Z)V

    .line 141
    .line 142
    .line 143
    iget-object v1, p0, Lo0/I;->A:Lo0/Z;

    .line 144
    .line 145
    invoke-virtual {v1}, Lo0/Z;->c()LI/c;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iget-object v4, v1, LI/c;->q:[Ljava/lang/Object;

    .line 150
    .line 151
    invoke-virtual {v1}, LI/c;->o()I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    move v6, v3

    .line 156
    :goto_1
    if-ge v6, v1, :cond_6

    .line 157
    .line 158
    aget-object v7, v4, v6

    .line 159
    .line 160
    check-cast v7, Lo0/I;

    .line 161
    .line 162
    invoke-virtual {v7}, Lo0/I;->F()V

    .line 163
    .line 164
    .line 165
    add-int/lit8 v6, v6, 0x1

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_6
    sget-object v1, LMa/D;->a:LMa/D;

    .line 169
    .line 170
    invoke-static {p0, v3}, Lo0/I;->t(Lo0/I;Z)V

    .line 171
    .line 172
    .line 173
    iget-object v1, p0, Lo0/I;->U:Lo0/b0;

    .line 174
    .line 175
    invoke-virtual {v1}, Lo0/b0;->t()V

    .line 176
    .line 177
    .line 178
    invoke-interface {v0, p0}, Lo0/n0;->m(Lo0/I;)V

    .line 179
    .line 180
    .line 181
    iput-object v2, p0, Lo0/I;->E:Lo0/n0;

    .line 182
    .line 183
    sget-object v1, LK0/n;->b:LK0/n$a;

    .line 184
    .line 185
    invoke-virtual {v1}, LK0/n$a;->a()J

    .line 186
    .line 187
    .line 188
    move-result-wide v6

    .line 189
    iput-wide v6, p0, Lo0/I;->s:J

    .line 190
    .line 191
    invoke-direct {p0, v2}, Lo0/I;->F1(Lo0/I;)V

    .line 192
    .line 193
    .line 194
    iput v3, p0, Lo0/I;->F:I

    .line 195
    .line 196
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-virtual {v1}, Lo0/W;->J1()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    if-eqz v1, :cond_7

    .line 208
    .line 209
    invoke-virtual {v1}, Lo0/U;->F1()V

    .line 210
    .line 211
    .line 212
    :cond_7
    sget-boolean v1, LT/f;->c:Z

    .line 213
    .line 214
    if-eqz v1, :cond_8

    .line 215
    .line 216
    iget-object v1, p0, Lo0/I;->U:Lo0/b0;

    .line 217
    .line 218
    invoke-static {v5}, Lo0/f0;->a(I)I

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    invoke-virtual {v1, v4}, Lo0/b0;->p(I)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-eqz v1, :cond_8

    .line 227
    .line 228
    iget-object v1, p0, Lo0/I;->I:Lv0/l;

    .line 229
    .line 230
    iput-object v2, p0, Lo0/I;->I:Lv0/l;

    .line 231
    .line 232
    iput-boolean v3, p0, Lo0/I;->H:Z

    .line 233
    .line 234
    invoke-interface {v0}, Lo0/n0;->getSemanticsOwner()Lv0/v;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v2, p0, v1}, Lv0/v;->e(Lv0/n;Lv0/l;)V

    .line 239
    .line 240
    .line 241
    invoke-interface {v0}, Lo0/n0;->D()V

    .line 242
    .line 243
    .line 244
    :cond_8
    return-void
.end method

.method public final F0()LI/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->N1()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lo0/I;->z:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lo0/I;->A:Lo0/Z;

    .line 9
    .line 10
    invoke-virtual {v0}, Lo0/Z;->c()LI/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    iget-object v0, p0, Lo0/I;->B:LI/c;

    .line 16
    .line 17
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final G()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lo0/I;->d0()Lo0/I$e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lo0/I$e;->u:Lo0/I$e;

    .line 6
    .line 7
    if-ne v0, v1, :cond_a

    .line 8
    .line 9
    invoke-virtual {p0}, Lo0/I;->c0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_a

    .line 14
    .line 15
    invoke-virtual {p0}, Lo0/I;->k0()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_a

    .line 20
    .line 21
    invoke-virtual {p0}, Lo0/I;->x()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, Lo0/I;->o()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    goto/16 :goto_5

    .line 36
    .line 37
    :cond_1
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 38
    .line 39
    const/16 v1, 0x100

    .line 40
    .line 41
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-static {v0}, Lo0/b0;->c(Lo0/b0;)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    and-int/2addr v3, v2

    .line 50
    if-eqz v3, :cond_a

    .line 51
    .line 52
    invoke-virtual {v0}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :goto_0
    if-eqz v0, :cond_a

    .line 57
    .line 58
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->o1()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    and-int/2addr v3, v2

    .line 63
    if-eqz v3, :cond_9

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    move-object v4, v0

    .line 67
    move-object v5, v3

    .line 68
    :goto_1
    if-eqz v4, :cond_9

    .line 69
    .line 70
    instance-of v6, v4, Lo0/v;

    .line 71
    .line 72
    if-eqz v6, :cond_2

    .line 73
    .line 74
    check-cast v4, Lo0/v;

    .line 75
    .line 76
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-static {v4, v6}, Lo0/k;->i(Lo0/j;I)Lo0/d0;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-interface {v4, v6}, Lo0/v;->K(Lm0/i;)V

    .line 85
    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_2
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->o1()I

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    and-int/2addr v6, v2

    .line 93
    if-eqz v6, :cond_8

    .line 94
    .line 95
    instance-of v6, v4, Lo0/m;

    .line 96
    .line 97
    if-eqz v6, :cond_8

    .line 98
    .line 99
    move-object v6, v4

    .line 100
    check-cast v6, Lo0/m;

    .line 101
    .line 102
    invoke-virtual {v6}, Lo0/m;->N1()Landroidx/compose/ui/e$c;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    const/4 v7, 0x0

    .line 107
    move v8, v7

    .line 108
    :goto_2
    const/4 v9, 0x1

    .line 109
    if-eqz v6, :cond_7

    .line 110
    .line 111
    invoke-virtual {v6}, Landroidx/compose/ui/e$c;->o1()I

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    and-int/2addr v10, v2

    .line 116
    if-eqz v10, :cond_6

    .line 117
    .line 118
    add-int/lit8 v8, v8, 0x1

    .line 119
    .line 120
    if-ne v8, v9, :cond_3

    .line 121
    .line 122
    move-object v4, v6

    .line 123
    goto :goto_3

    .line 124
    :cond_3
    if-nez v5, :cond_4

    .line 125
    .line 126
    new-instance v5, LI/c;

    .line 127
    .line 128
    const/16 v9, 0x10

    .line 129
    .line 130
    new-array v9, v9, [Landroidx/compose/ui/e$c;

    .line 131
    .line 132
    invoke-direct {v5, v9, v7}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v4, :cond_5

    .line 136
    .line 137
    invoke-virtual {v5, v4}, LI/c;->b(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-object v4, v3

    .line 141
    :cond_5
    invoke-virtual {v5, v6}, LI/c;->b(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    :cond_6
    :goto_3
    invoke-virtual {v6}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    goto :goto_2

    .line 149
    :cond_7
    if-ne v8, v9, :cond_8

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_8
    :goto_4
    invoke-static {v5}, Lo0/k;->b(LI/c;)Landroidx/compose/ui/e$c;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    goto :goto_1

    .line 157
    :cond_9
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->j1()I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    and-int/2addr v3, v2

    .line 162
    if-eqz v3, :cond_a

    .line 163
    .line 164
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    goto :goto_0

    .line 169
    :cond_a
    :goto_5
    return-void
.end method

.method public final G0(JLo0/w;IZ)V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    move-wide v1, p1

    .line 9
    invoke-static/range {v0 .. v5}, Lo0/d0;->e2(Lo0/d0;JZILjava/lang/Object;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v8

    .line 13
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    sget-object p1, Lo0/d0;->e0:Lo0/d0$e;

    .line 18
    .line 19
    invoke-virtual {p1}, Lo0/d0$e;->a()Lo0/d0$f;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    move-object/from16 v10, p3

    .line 24
    .line 25
    move/from16 v11, p4

    .line 26
    .line 27
    move/from16 v12, p5

    .line 28
    .line 29
    invoke-virtual/range {v6 .. v12}, Lo0/d0;->A2(Lo0/d0$f;JLo0/w;IZ)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final G1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/I;->d0:Z

    .line 2
    .line 3
    return-void
.end method

.method public final H(La0/S;Ld0/c;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lo0/d0;->Y1(La0/S;Ld0/c;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    invoke-virtual {p0, p1}, Lo0/I;->A1(Ljava/lang/Throwable;)Ljava/lang/Void;

    .line 13
    .line 14
    .line 15
    new-instance p1, LMa/g;

    .line 16
    .line 17
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public final H1(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lo0/I;->s:J

    .line 2
    .line 3
    return-void
.end method

.method public final I0(JLo0/w;IZ)V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    move-wide v1, p1

    .line 9
    invoke-static/range {v0 .. v5}, Lo0/d0;->e2(Lo0/d0;JZILjava/lang/Object;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v8

    .line 13
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    sget-object p1, Lo0/d0;->e0:Lo0/d0$e;

    .line 18
    .line 19
    invoke-virtual {p1}, Lo0/d0$e;->b()Lo0/d0$f;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    sget-object p1, Li0/L;->a:Li0/L$a;

    .line 24
    .line 25
    invoke-virtual {p1}, Li0/L$a;->d()I

    .line 26
    .line 27
    .line 28
    move-result v11

    .line 29
    move-object/from16 v10, p3

    .line 30
    .line 31
    move/from16 v12, p5

    .line 32
    .line 33
    invoke-virtual/range {v6 .. v12}, Lo0/d0;->A2(Lo0/d0$f;JLo0/w;IZ)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final I1(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lo0/I;->u:J

    .line 2
    .line 3
    return-void
.end method

.method public final J()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->b()Lo0/b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Lo0/b;->y()Lo0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lo0/a;->k()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lo0/N;->o()Lo0/b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {v0}, Lo0/b;->y()Lo0/a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Lo0/a;->k()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-ne v0, v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    return v0

    .line 39
    :cond_1
    :goto_0
    return v2
.end method

.method public final J1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/I;->v:Z

    .line 2
    .line 3
    return-void
.end method

.method public final K()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->a0:Landroidx/compose/ui/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final K0(ILo0/I;)V
    .locals 2

    .line 1
    iget-object v0, p2, Lo0/I;->D:Lo0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p2, Lo0/I;->E:Lo0/n0;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    :goto_0
    move v0, v1

    .line 14
    :goto_1
    if-nez v0, :cond_2

    .line 15
    .line 16
    invoke-direct {p0, p2}, Lo0/I;->I(Lo0/I;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_2
    iput-object p0, p2, Lo0/I;->D:Lo0/I;

    .line 24
    .line 25
    iget-object v0, p0, Lo0/I;->A:Lo0/Z;

    .line 26
    .line 27
    invoke-virtual {v0, p1, p2}, Lo0/Z;->a(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lo0/I;->h1()V

    .line 31
    .line 32
    .line 33
    iget-boolean p1, p2, Lo0/I;->q:Z

    .line 34
    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    iget p1, p0, Lo0/I;->z:I

    .line 38
    .line 39
    add-int/2addr p1, v1

    .line 40
    iput p1, p0, Lo0/I;->z:I

    .line 41
    .line 42
    :cond_3
    invoke-direct {p0}, Lo0/I;->S0()V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lo0/I;->E:Lo0/n0;

    .line 46
    .line 47
    if-eqz p1, :cond_4

    .line 48
    .line 49
    invoke-virtual {p2, p1}, Lo0/I;->y(Lo0/n0;)V

    .line 50
    .line 51
    .line 52
    :cond_4
    iget-object p1, p2, Lo0/I;->V:Lo0/N;

    .line 53
    .line 54
    invoke-virtual {p1}, Lo0/N;->c()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-lez p1, :cond_5

    .line 59
    .line 60
    iget-object p1, p0, Lo0/I;->V:Lo0/N;

    .line 61
    .line 62
    invoke-virtual {p1}, Lo0/N;->c()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    add-int/2addr v0, v1

    .line 67
    invoke-virtual {p1, v0}, Lo0/N;->L(I)V

    .line 68
    .line 69
    .line 70
    :cond_5
    iget p1, p2, Lo0/I;->e0:I

    .line 71
    .line 72
    if-lez p1, :cond_6

    .line 73
    .line 74
    iget p1, p0, Lo0/I;->e0:I

    .line 75
    .line 76
    add-int/2addr p1, v1

    .line 77
    invoke-virtual {p0, p1}, Lo0/I;->C1(I)V

    .line 78
    .line 79
    .line 80
    :cond_6
    return-void
.end method

.method public K1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo0/I;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public final L()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/I;->T:Z

    .line 2
    .line 3
    return v0
.end method

.method public final L0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->X()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lo0/d0;->C2()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lo0/I;->L0()V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public final L1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/I;->H:Z

    .line 2
    .line 3
    return-void
.end method

.method public final M()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lo0/U;->k1()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public final M0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    :goto_0
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    .line 12
    .line 13
    invoke-static {v0, v2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v0, Lo0/E;

    .line 17
    .line 18
    invoke-virtual {v0}, Lo0/d0;->l2()Lo0/m0;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-interface {v2}, Lo0/m0;->invalidate()V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {v0}, Lo0/d0;->s2()Lo0/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lo0/d0;->l2()Lo0/m0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-interface {v0}, Lo0/m0;->invalidate()V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public final M1(Landroidx/compose/ui/layout/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/I;->W:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    return-void
.end method

.method public final N()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/W;->m1()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final N0()V
    .locals 13

    .line 1
    iget-boolean v0, p0, Lo0/I;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lo0/I;->N0()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    iget-object v0, p0, Lo0/I;->y:Lo0/I;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    const/4 v5, 0x7

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v1, p0

    .line 25
    invoke-static/range {v1 .. v6}, Lo0/I;->s1(Lo0/I;ZZZILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    const/4 v11, 0x7

    .line 30
    const/4 v12, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v10, 0x0

    .line 34
    move-object v7, p0

    .line 35
    invoke-static/range {v7 .. v12}, Lo0/I;->w1(Lo0/I;ZZZILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final N1()V
    .locals 1

    .line 1
    iget v0, p0, Lo0/I;->z:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lo0/I;->j1()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final O()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->F0()LI/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI/c;->k()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final O0()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lo0/I;->s:J

    .line 2
    .line 3
    sget-object v2, LK0/n;->b:LK0/n$a;

    .line 4
    .line 5
    invoke-virtual {v2}, LK0/n$a;->a()J

    .line 6
    .line 7
    .line 8
    move-result-wide v3

    .line 9
    invoke-static {v0, v1, v3, v4}, LK0/n;->f(JJ)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {v2}, LK0/n$a;->a()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Lo0/I;->s:J

    .line 21
    .line 22
    invoke-virtual {p0}, Lo0/I;->F0()LI/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, v0, LI/c;->q:[Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {v0}, LI/c;->o()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v2, 0x0

    .line 33
    :goto_0
    if-ge v2, v0, :cond_1

    .line 34
    .line 35
    aget-object v3, v1, v2

    .line 36
    .line 37
    check-cast v3, Lo0/I;

    .line 38
    .line 39
    invoke-virtual {v3}, Lo0/I;->O0()V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    :goto_1
    return-void
.end method

.method public P()LG/I;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->Q:LG/I;

    .line 2
    .line 3
    return-object v0
.end method

.method public final P0()V
    .locals 1

    .line 1
    iget v0, p0, Lo0/I;->e0:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lo0/I;->c0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lo0/I;->k0()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-boolean v0, p0, Lo0/I;->d0:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p0}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0, p0}, Lo0/n0;->q(Lo0/I;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public Q()LK0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->N:LK0/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Q0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->B()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final R()I
    .locals 1

    .line 1
    iget v0, p0, Lo0/I;->F:I

    .line 2
    .line 3
    return v0
.end method

.method public final R0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lo0/I;->J:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget-boolean v0, LT/f;->c:Z

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lo0/I;->I:Lv0/l;

    .line 12
    .line 13
    invoke-static {p0}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lo0/n0;->D()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 22
    .line 23
    invoke-virtual {v0}, Lo0/b0;->r()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {p0}, Lo0/I;->K()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    iget-object v0, p0, Lo0/I;->I:Lv0/l;

    .line 37
    .line 38
    invoke-direct {p0}, Lo0/I;->z()Lv0/l;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, p0, Lo0/I;->I:Lv0/l;

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    iput-boolean v1, p0, Lo0/I;->H:Z

    .line 46
    .line 47
    invoke-static {p0}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v1}, Lo0/n0;->getSemanticsOwner()Lv0/v;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2, p0, v0}, Lv0/v;->e(Lv0/n;Lv0/l;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v1}, Lo0/n0;->D()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    :goto_0
    const/4 v0, 0x1

    .line 63
    iput-boolean v0, p0, Lo0/I;->H:Z

    .line 64
    .line 65
    return-void
.end method

.method public final S()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->A:Lo0/Z;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/Z;->c()LI/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LI/c;->k()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final T()I
    .locals 1

    .line 1
    iget v0, p0, Lo0/I;->e0:I

    .line 2
    .line 3
    return v0
.end method

.method public final T0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/W;->B1()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final U()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/d0;->k2()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, LK0/b;->j(J)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-static {v0, v1}, LK0/b;->i(J)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public final U0()Ljava/lang/Boolean;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lo0/U;->o()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return-object v0
.end method

.method public V()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->i()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final V0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/I;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public final W()Lo0/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/b0;->l()Lo0/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final W0(LK0/b;)Z
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lo0/I;->y:Lo0/I;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LK0/b;->q()J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    invoke-virtual {v0, v1, v2}, Lo0/U;->J1(J)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public final X()Lo0/d0;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lo0/I;->Y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lo0/d0;->t2()Lo0/d0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    iput-object v2, p0, Lo0/I;->X:Lo0/d0;

    .line 19
    .line 20
    :goto_0
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_3

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lo0/d0;->l2()Lo0/m0;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    move-object v3, v2

    .line 34
    :goto_1
    if-eqz v3, :cond_1

    .line 35
    .line 36
    iput-object v0, p0, Lo0/I;->X:Lo0/d0;

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_1
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0}, Lo0/d0;->t2()Lo0/d0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object v0, v2

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    :goto_2
    iget-object v0, p0, Lo0/I;->X:Lo0/d0;

    .line 49
    .line 50
    if-eqz v0, :cond_5

    .line 51
    .line 52
    invoke-virtual {v0}, Lo0/d0;->l2()Lo0/m0;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_4

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_4
    const-string v0, "layer was not set"

    .line 60
    .line 61
    invoke-static {v0}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 62
    .line 63
    .line 64
    new-instance v0, LMa/g;

    .line 65
    .line 66
    invoke-direct {v0}, LMa/g;-><init>()V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_5
    :goto_3
    return-object v0
.end method

.method public Y()Landroid/view/View;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final Y0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 2
    .line 3
    sget-object v1, Lo0/I$g;->s:Lo0/I$g;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lo0/I;->B()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lo0/U;->K1()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final Z()Lo0/I$g;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Z0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->D()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->E:Lo0/n0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final a0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lo0/I;->t:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final a1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->E()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LK0/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->N:LK0/d;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lo0/I;->N:LK0/d;

    .line 10
    .line 11
    invoke-direct {p0}, Lo0/I;->f1()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lo0/I;->U:Lo0/b0;

    .line 15
    .line 16
    invoke-virtual {p1}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-interface {p1}, Lo0/j;->a()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public final b0()Lo0/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->F()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lo0/I;->W:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/layout/h;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lo0/d0;->s2()Lo0/d0;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :goto_0
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lo0/d0;->N2()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Lo0/d0;->s2()Lo0/d0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public final c0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->m()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final c1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->G()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()Lv0/l;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/I;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Lo0/I;->x()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0, v1}, Lo0/b0;->p(I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-boolean v0, LT/f;->c:Z

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lo0/I;->I:Lv0/l;

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    invoke-direct {p0}, Lo0/I;->z()Lv0/l;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lo0/I;->I:Lv0/l;

    .line 41
    .line 42
    :cond_1
    iget-object v0, p0, Lo0/I;->I:Lv0/l;

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 46
    return-object v0
.end method

.method public final d0()Lo0/I$e;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->n()Lo0/I$e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d1(III)V
    .locals 4

    .line 1
    if-ne p1, p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    if-ge v0, p3, :cond_3

    .line 6
    .line 7
    if-le p1, p2, :cond_1

    .line 8
    .line 9
    add-int v1, p1, v0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_1
    move v1, p1

    .line 13
    :goto_1
    if-le p1, p2, :cond_2

    .line 14
    .line 15
    add-int v2, p2, v0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_2
    add-int v2, p2, p3

    .line 19
    .line 20
    add-int/lit8 v2, v2, -0x2

    .line 21
    .line 22
    :goto_2
    iget-object v3, p0, Lo0/I;->A:Lo0/Z;

    .line 23
    .line 24
    invoke-virtual {v3, v1}, Lo0/Z;->d(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lo0/I;

    .line 29
    .line 30
    iget-object v3, p0, Lo0/I;->A:Lo0/Z;

    .line 31
    .line 32
    invoke-virtual {v3, v2, v1}, Lo0/Z;->a(ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    invoke-virtual {p0}, Lo0/I;->h1()V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0}, Lo0/I;->S0()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lo0/I;->N0()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public e(Lm0/s;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->M:Lm0/s;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lo0/I;->M:Lm0/s;

    .line 10
    .line 11
    invoke-virtual {p0}, Lo0/I;->N0()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final e0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->r()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo0/I;->w:I

    .line 2
    .line 3
    return-void
.end method

.method public final f0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g()Lv0/n;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final g0()Lo0/U;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->u()Lo0/U;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lo0/I;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "onReuse is only expected on attached node"

    .line 8
    .line 9
    invoke-static {v0}, Ll0/a;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lo0/I;->W:Landroidx/compose/ui/layout/h;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/layout/h;->H()V

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lo0/I;->J:Z

    .line 21
    .line 22
    invoke-virtual {p0}, Lo0/I;->x()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iput-boolean v0, p0, Lo0/I;->f0:Z

    .line 29
    .line 30
    sget-boolean v0, LT/f;->c:Z

    .line 31
    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lo0/I;->R0()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-direct {p0}, Lo0/I;->y1()V

    .line 39
    .line 40
    .line 41
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lo0/I;->w()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-static {}, Lv0/r;->a()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-virtual {p0, v1}, Lo0/I;->K1(I)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lo0/I;->E:Lo0/n0;

    .line 53
    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    invoke-interface {v1, p0, v0}, Lo0/n0;->t(Lo0/I;I)V

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-object v1, p0, Lo0/I;->U:Lo0/b0;

    .line 60
    .line 61
    invoke-virtual {v1}, Lo0/b0;->s()V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Lo0/I;->U:Lo0/b0;

    .line 65
    .line 66
    invoke-virtual {v1}, Lo0/b0;->y()V

    .line 67
    .line 68
    .line 69
    sget-boolean v1, LT/f;->c:Z

    .line 70
    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    iget-object v1, p0, Lo0/I;->U:Lo0/b0;

    .line 74
    .line 75
    const/16 v2, 0x8

    .line 76
    .line 77
    invoke-static {v2}, Lo0/f0;->a(I)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {v1, v2}, Lo0/b0;->p(I)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_5

    .line 86
    .line 87
    invoke-virtual {p0}, Lo0/I;->R0()V

    .line 88
    .line 89
    .line 90
    :cond_5
    invoke-virtual {p0, p0}, Lo0/I;->x1(Lo0/I;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lo0/I;->E:Lo0/n0;

    .line 94
    .line 95
    if-eqz v1, :cond_6

    .line 96
    .line 97
    invoke-interface {v1, p0, v0}, Lo0/n0;->f(Lo0/I;I)V

    .line 98
    .line 99
    .line 100
    :cond_6
    return-void
.end method

.method public getLayoutDirection()LK0/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->O:LK0/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->W:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/layout/h;->h()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lo0/I;->f0:Z

    .line 10
    .line 11
    invoke-direct {p0}, Lo0/I;->y1()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lo0/I;->a()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    sget-boolean v0, LT/f;->c:Z

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lo0/I;->R0()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    iput-object v0, p0, Lo0/I;->I:Lv0/l;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Lo0/I;->H:Z

    .line 33
    .line 34
    :cond_2
    :goto_0
    iget-object v0, p0, Lo0/I;->E:Lo0/n0;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-interface {v0, p0}, Lo0/n0;->u(Lo0/I;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
.end method

.method public final h0()Lo0/I;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->y:Lo0/I;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h1()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/I;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lo0/I;->h1()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lo0/I;->L:Z

    .line 17
    .line 18
    return-void
.end method

.method public i(Landroidx/compose/ui/platform/d1;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lo0/I;->P:Landroidx/compose/ui/platform/d1;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_8

    .line 8
    .line 9
    iput-object p1, p0, Lo0/I;->P:Landroidx/compose/ui/platform/d1;

    .line 10
    .line 11
    iget-object p1, p0, Lo0/I;->U:Lo0/b0;

    .line 12
    .line 13
    const/16 v0, 0x10

    .line 14
    .line 15
    invoke-static {v0}, Lo0/f0;->a(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {p1}, Lo0/b0;->c(Lo0/b0;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    and-int/2addr v2, v1

    .line 24
    if-eqz v2, :cond_8

    .line 25
    .line 26
    invoke-virtual {p1}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    if-eqz p1, :cond_8

    .line 31
    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->o1()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    and-int/2addr v2, v1

    .line 37
    if-eqz v2, :cond_7

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    move-object v3, p1

    .line 41
    move-object v4, v2

    .line 42
    :goto_1
    if-eqz v3, :cond_7

    .line 43
    .line 44
    instance-of v5, v3, Lo0/t0;

    .line 45
    .line 46
    if-eqz v5, :cond_0

    .line 47
    .line 48
    check-cast v3, Lo0/t0;

    .line 49
    .line 50
    invoke-interface {v3}, Lo0/t0;->a1()V

    .line 51
    .line 52
    .line 53
    goto :goto_4

    .line 54
    :cond_0
    invoke-virtual {v3}, Landroidx/compose/ui/e$c;->o1()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    and-int/2addr v5, v1

    .line 59
    if-eqz v5, :cond_6

    .line 60
    .line 61
    instance-of v5, v3, Lo0/m;

    .line 62
    .line 63
    if-eqz v5, :cond_6

    .line 64
    .line 65
    move-object v5, v3

    .line 66
    check-cast v5, Lo0/m;

    .line 67
    .line 68
    invoke-virtual {v5}, Lo0/m;->N1()Landroidx/compose/ui/e$c;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    const/4 v6, 0x0

    .line 73
    move v7, v6

    .line 74
    :goto_2
    const/4 v8, 0x1

    .line 75
    if-eqz v5, :cond_5

    .line 76
    .line 77
    invoke-virtual {v5}, Landroidx/compose/ui/e$c;->o1()I

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    and-int/2addr v9, v1

    .line 82
    if-eqz v9, :cond_4

    .line 83
    .line 84
    add-int/lit8 v7, v7, 0x1

    .line 85
    .line 86
    if-ne v7, v8, :cond_1

    .line 87
    .line 88
    move-object v3, v5

    .line 89
    goto :goto_3

    .line 90
    :cond_1
    if-nez v4, :cond_2

    .line 91
    .line 92
    new-instance v4, LI/c;

    .line 93
    .line 94
    new-array v8, v0, [Landroidx/compose/ui/e$c;

    .line 95
    .line 96
    invoke-direct {v4, v8, v6}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    :cond_2
    if-eqz v3, :cond_3

    .line 100
    .line 101
    invoke-virtual {v4, v3}, LI/c;->b(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-object v3, v2

    .line 105
    :cond_3
    invoke-virtual {v4, v5}, LI/c;->b(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_3
    invoke-virtual {v5}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    goto :goto_2

    .line 113
    :cond_5
    if-ne v7, v8, :cond_6

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_6
    :goto_4
    invoke-static {v4}, Lo0/k;->b(LI/c;)Landroidx/compose/ui/e$c;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    goto :goto_1

    .line 121
    :cond_7
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->j1()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    and-int/2addr v2, v1

    .line 126
    if-eqz v2, :cond_8

    .line 127
    .line 128
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    goto :goto_0

    .line 133
    :cond_8
    return-void
.end method

.method public final i0()Lo0/K;
    .locals 1

    .line 1
    invoke-static {p0}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lo0/n0;->getSharedDrawScope()Lo0/K;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final i1(II)V
    .locals 8

    .line 1
    iget-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 2
    .line 3
    sget-object v1, Lo0/I$g;->s:Lo0/I$g;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lo0/I;->B()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-virtual {v0}, Lo0/I;->W()Lo0/d0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Lo0/S;->s1()Landroidx/compose/ui/layout/m$a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    move-object v1, v0

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    :goto_1
    invoke-static {p0}, Lo0/M;->b(Lo0/I;)Lo0/n0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, Lo0/n0;->getPlacementScope()Landroidx/compose/ui/layout/m$a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :goto_2
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const/4 v6, 0x4

    .line 45
    const/4 v7, 0x0

    .line 46
    const/4 v5, 0x0

    .line 47
    move v3, p1

    .line 48
    move v4, p2

    .line 49
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/m$a;->S(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public j()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x80

    .line 6
    .line 7
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v1}, Lo0/g0;->i(I)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {v0}, Lo0/d0;->r2()Landroidx/compose/ui/e$c;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v3}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    goto/16 :goto_6

    .line 29
    .line 30
    :cond_1
    :goto_0
    invoke-static {v0, v2}, Lo0/d0;->O1(Lo0/d0;Z)Landroidx/compose/ui/e$c;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_1
    if-eqz v0, :cond_a

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->j1()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    and-int/2addr v2, v1

    .line 41
    if-eqz v2, :cond_a

    .line 42
    .line 43
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->o1()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    and-int/2addr v2, v1

    .line 48
    if-eqz v2, :cond_9

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    move-object v4, v0

    .line 52
    move-object v5, v2

    .line 53
    :goto_2
    if-eqz v4, :cond_9

    .line 54
    .line 55
    instance-of v6, v4, Lo0/C;

    .line 56
    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    check-cast v4, Lo0/C;

    .line 60
    .line 61
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-interface {v4, v6}, Lo0/C;->N0(Lm0/i;)V

    .line 66
    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_2
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->o1()I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    and-int/2addr v6, v1

    .line 74
    if-eqz v6, :cond_8

    .line 75
    .line 76
    instance-of v6, v4, Lo0/m;

    .line 77
    .line 78
    if-eqz v6, :cond_8

    .line 79
    .line 80
    move-object v6, v4

    .line 81
    check-cast v6, Lo0/m;

    .line 82
    .line 83
    invoke-virtual {v6}, Lo0/m;->N1()Landroidx/compose/ui/e$c;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    const/4 v7, 0x0

    .line 88
    move v8, v7

    .line 89
    :goto_3
    const/4 v9, 0x1

    .line 90
    if-eqz v6, :cond_7

    .line 91
    .line 92
    invoke-virtual {v6}, Landroidx/compose/ui/e$c;->o1()I

    .line 93
    .line 94
    .line 95
    move-result v10

    .line 96
    and-int/2addr v10, v1

    .line 97
    if-eqz v10, :cond_6

    .line 98
    .line 99
    add-int/lit8 v8, v8, 0x1

    .line 100
    .line 101
    if-ne v8, v9, :cond_3

    .line 102
    .line 103
    move-object v4, v6

    .line 104
    goto :goto_4

    .line 105
    :cond_3
    if-nez v5, :cond_4

    .line 106
    .line 107
    new-instance v5, LI/c;

    .line 108
    .line 109
    const/16 v9, 0x10

    .line 110
    .line 111
    new-array v9, v9, [Landroidx/compose/ui/e$c;

    .line 112
    .line 113
    invoke-direct {v5, v9, v7}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 114
    .line 115
    .line 116
    :cond_4
    if-eqz v4, :cond_5

    .line 117
    .line 118
    invoke-virtual {v5, v4}, LI/c;->b(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-object v4, v2

    .line 122
    :cond_5
    invoke-virtual {v5, v6}, LI/c;->b(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    :cond_6
    :goto_4
    invoke-virtual {v6}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    goto :goto_3

    .line 130
    :cond_7
    if-ne v8, v9, :cond_8

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_8
    :goto_5
    invoke-static {v5}, Lo0/k;->b(LI/c;)Landroidx/compose/ui/e$c;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    goto :goto_2

    .line 138
    :cond_9
    if-eq v0, v3, :cond_a

    .line 139
    .line 140
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    goto :goto_1

    .line 145
    :cond_a
    :goto_6
    return-void
.end method

.method public final j0()Lo0/W;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->v()Lo0/W;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k(LG/I;)V
    .locals 9

    .line 1
    iput-object p1, p0, Lo0/I;->Q:LG/I;

    .line 2
    .line 3
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, LG/I;->a(LG/D;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LK0/d;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lo0/I;->b(LK0/d;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p1, v0}, LG/I;->a(LG/D;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, LK0/t;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lo0/I;->C(LK0/t;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Landroidx/compose/ui/platform/q0;->m()LG/W0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {p1, v0}, LG/I;->a(LG/D;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroidx/compose/ui/platform/d1;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lo0/I;->i(Landroidx/compose/ui/platform/d1;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lo0/I;->U:Lo0/b0;

    .line 43
    .line 44
    const v0, 0x8000

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, Lo0/f0;->a(I)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-static {p1}, Lo0/b0;->c(Lo0/b0;)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    and-int/2addr v1, v0

    .line 56
    if-eqz v1, :cond_9

    .line 57
    .line 58
    invoke-virtual {p1}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    :goto_0
    if-eqz p1, :cond_9

    .line 63
    .line 64
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->o1()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    and-int/2addr v1, v0

    .line 69
    if-eqz v1, :cond_8

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    move-object v2, p1

    .line 73
    move-object v3, v1

    .line 74
    :goto_1
    if-eqz v2, :cond_8

    .line 75
    .line 76
    instance-of v4, v2, Lo0/h;

    .line 77
    .line 78
    const/4 v5, 0x1

    .line 79
    if-eqz v4, :cond_1

    .line 80
    .line 81
    check-cast v2, Lo0/h;

    .line 82
    .line 83
    invoke-interface {v2}, Lo0/j;->e0()Landroidx/compose/ui/e$c;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v2}, Landroidx/compose/ui/e$c;->t1()Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-eqz v4, :cond_0

    .line 92
    .line 93
    invoke-static {v2}, Lo0/g0;->e(Landroidx/compose/ui/e$c;)V

    .line 94
    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_0
    invoke-virtual {v2, v5}, Landroidx/compose/ui/e$c;->K1(Z)V

    .line 98
    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/e$c;->o1()I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    and-int/2addr v4, v0

    .line 106
    if-eqz v4, :cond_7

    .line 107
    .line 108
    instance-of v4, v2, Lo0/m;

    .line 109
    .line 110
    if-eqz v4, :cond_7

    .line 111
    .line 112
    move-object v4, v2

    .line 113
    check-cast v4, Lo0/m;

    .line 114
    .line 115
    invoke-virtual {v4}, Lo0/m;->N1()Landroidx/compose/ui/e$c;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    const/4 v6, 0x0

    .line 120
    move v7, v6

    .line 121
    :goto_2
    if-eqz v4, :cond_6

    .line 122
    .line 123
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->o1()I

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    and-int/2addr v8, v0

    .line 128
    if-eqz v8, :cond_5

    .line 129
    .line 130
    add-int/lit8 v7, v7, 0x1

    .line 131
    .line 132
    if-ne v7, v5, :cond_2

    .line 133
    .line 134
    move-object v2, v4

    .line 135
    goto :goto_3

    .line 136
    :cond_2
    if-nez v3, :cond_3

    .line 137
    .line 138
    new-instance v3, LI/c;

    .line 139
    .line 140
    const/16 v8, 0x10

    .line 141
    .line 142
    new-array v8, v8, [Landroidx/compose/ui/e$c;

    .line 143
    .line 144
    invoke-direct {v3, v8, v6}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 145
    .line 146
    .line 147
    :cond_3
    if-eqz v2, :cond_4

    .line 148
    .line 149
    invoke-virtual {v3, v2}, LI/c;->b(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-object v2, v1

    .line 153
    :cond_4
    invoke-virtual {v3, v4}, LI/c;->b(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    :cond_5
    :goto_3
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    goto :goto_2

    .line 161
    :cond_6
    if-ne v7, v5, :cond_7

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_7
    :goto_4
    invoke-static {v3}, Lo0/k;->b(LI/c;)Landroidx/compose/ui/e$c;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    goto :goto_1

    .line 169
    :cond_8
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->j1()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    and-int/2addr v1, v0

    .line 174
    if-eqz v1, :cond_9

    .line 175
    .line 176
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    goto :goto_0

    .line 181
    :cond_9
    return-void
.end method

.method public final k0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/N;->w()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final k1(LK0/b;)Z
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 4
    .line 5
    sget-object v1, Lo0/I$g;->s:Lo0/I$g;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lo0/I;->A()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, LK0/b;->q()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Lo0/W;->O1(J)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public l(Landroidx/compose/ui/e;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lo0/I;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lo0/I;->o0()Landroidx/compose/ui/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    if-nez v0, :cond_2

    .line 18
    .line 19
    const-string v0, "Modifiers are not supported on virtual LayoutNodes"

    .line 20
    .line 21
    invoke-static {v0}, Ll0/a;->a(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_2
    invoke-virtual {p0}, Lo0/I;->x()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    const-string v0, "modifier is updated when deactivated"

    .line 31
    .line 32
    invoke-static {v0}, Ll0/a;->a(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_3
    invoke-virtual {p0}, Lo0/I;->a()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_5

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lo0/I;->u(Landroidx/compose/ui/e;)V

    .line 42
    .line 43
    .line 44
    iget-boolean p1, p0, Lo0/I;->H:Z

    .line 45
    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    invoke-virtual {p0}, Lo0/I;->R0()V

    .line 49
    .line 50
    .line 51
    :cond_4
    return-void

    .line 52
    :cond_5
    iput-object p1, p0, Lo0/I;->a0:Landroidx/compose/ui/e;

    .line 53
    .line 54
    return-void
.end method

.method public l0()Lm0/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->M:Lm0/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->O()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final m0()Lo0/I$g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/W;->u1()Lo0/I$g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final m1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/I;->A:Lo0/Z;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/Z;->c()LI/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LI/c;->o()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    :goto_0
    const/4 v1, -0x1

    .line 14
    if-ge v1, v0, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lo0/I;->A:Lo0/Z;

    .line 17
    .line 18
    invoke-virtual {v1}, Lo0/Z;->c()LI/c;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, LI/c;->q:[Ljava/lang/Object;

    .line 23
    .line 24
    aget-object v1, v1, v0

    .line 25
    .line 26
    check-cast v1, Lo0/I;

    .line 27
    .line 28
    invoke-direct {p0, v1}, Lo0/I;->e1(Lo0/I;)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lo0/I;->A:Lo0/Z;

    .line 35
    .line 36
    invoke-virtual {v0}, Lo0/Z;->b()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public n()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/d0;->F2()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final n0()Lo0/I$g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lo0/U;->t1()Lo0/I$g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object v0

    .line 15
    :cond_1
    :goto_0
    sget-object v0, Lo0/I$g;->s:Lo0/I$g;

    .line 16
    .line 17
    return-object v0
.end method

.method public final n1(II)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ltz p2, :cond_0

    .line 3
    .line 4
    move v1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-nez v1, :cond_1

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "count ("

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, ") must be greater than 0"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Ll0/a;->a(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    add-int/2addr p2, p1

    .line 35
    sub-int/2addr p2, v0

    .line 36
    if-gt p1, p2, :cond_2

    .line 37
    .line 38
    :goto_1
    iget-object v0, p0, Lo0/I;->A:Lo0/Z;

    .line 39
    .line 40
    invoke-virtual {v0}, Lo0/Z;->c()LI/c;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v0, v0, LI/c;->q:[Ljava/lang/Object;

    .line 45
    .line 46
    aget-object v0, v0, p2

    .line 47
    .line 48
    check-cast v0, Lo0/I;

    .line 49
    .line 50
    invoke-direct {p0, v0}, Lo0/I;->e1(Lo0/I;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lo0/I;->A:Lo0/Z;

    .line 54
    .line 55
    invoke-virtual {v0, p2}, Lo0/Z;->d(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lo0/I;

    .line 60
    .line 61
    if-eq p2, p1, :cond_2

    .line 62
    .line 63
    add-int/lit8 p2, p2, -0x1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    return-void
.end method

.method public o()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/W;->o()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public o0()Landroidx/compose/ui/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->Z:Landroidx/compose/ui/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/I;->R:Lo0/I$g;

    .line 2
    .line 3
    sget-object v1, Lo0/I$g;->s:Lo0/I$g;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lo0/I;->B()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lo0/W;->P1()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final p0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/I;->d0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final p1(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo0/I;->v:Z

    .line 3
    .line 4
    iget-boolean v1, p0, Lo0/I;->q:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lo0/I;->E:Lo0/n0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v1, p0, v0, p1}, Lo0/n0;->h(Lo0/I;ZZ)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final q0()Lo0/b0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lo0/I;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final r1(ZZZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lo0/I;->y:Lo0/I;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 10
    .line 11
    const-string v0, "Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope"

    .line 12
    .line 13
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    iput-boolean v1, p0, Lo0/I;->v:Z

    .line 17
    .line 18
    iget-object v0, p0, Lo0/I;->E:Lo0/n0;

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_2
    iget-boolean v2, p0, Lo0/I;->G:Z

    .line 24
    .line 25
    if-nez v2, :cond_3

    .line 26
    .line 27
    iget-boolean v2, p0, Lo0/I;->q:Z

    .line 28
    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    invoke-interface {v0, p0, v1, p1, p2}, Lo0/n0;->i(Lo0/I;ZZZ)V

    .line 32
    .line 33
    .line 34
    if-eqz p3, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-static {p2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, p1}, Lo0/U;->x1(Z)V

    .line 44
    .line 45
    .line 46
    :cond_3
    :goto_1
    return-void
.end method

.method public final s0()Lo0/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/b0;->n()Lo0/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final t0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lo0/I;->u:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final t1(Z)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo0/I;->v:Z

    .line 3
    .line 4
    iget-boolean v0, p0, Lo0/I;->q:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lo0/I;->E:Lo0/n0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v5, 0x2

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v2, p0

    .line 16
    move v4, p1

    .line 17
    invoke-static/range {v1 .. v6}, Lo0/n0;->d(Lo0/n0;Lo0/I;ZZILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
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
    const/4 v1, 0x0

    .line 7
    invoke-static {p0, v1}, Landroidx/compose/ui/platform/M0;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, " children: "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lo0/I;->O()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, " measurePolicy: "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lo0/I;->l0()Lm0/s;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, " deactivated: "

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lo0/I;->x()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    return-object v0
.end method

.method public final u0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/I;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public v()Lm0/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->W()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final v0()Lo0/n0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->E:Lo0/n0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v1(ZZZ)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo0/I;->v:Z

    .line 3
    .line 4
    iget-boolean v0, p0, Lo0/I;->G:Z

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-boolean v0, p0, Lo0/I;->q:Z

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lo0/I;->E:Lo0/n0;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v6, 0x2

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    move-object v2, p0

    .line 21
    move v4, p1

    .line 22
    move v5, p2

    .line 23
    invoke-static/range {v1 .. v7}, Lo0/n0;->r(Lo0/n0;Lo0/I;ZZZILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    if-eqz p3, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, v4}, Lo0/W;->z1(Z)V

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method public w()I
    .locals 1

    .line 1
    iget v0, p0, Lo0/I;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public final w0()Lo0/I;
    .locals 3

    .line 1
    iget-object v0, p0, Lo0/I;->D:Lo0/I;

    .line 2
    .line 3
    :goto_0
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lo0/I;->q:Z

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, Lo0/I;->D:Lo0/I;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-object v0
.end method

.method public x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/I;->f0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final x0()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/W;->w1()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final x1(Lo0/I;)V
    .locals 14

    .line 1
    invoke-virtual {p1}, Lo0/I;->d0()Lo0/I$e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lo0/I$h;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_4

    .line 15
    .line 16
    invoke-virtual {p1}, Lo0/I;->f0()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v6, 0x6

    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v3, 0x1

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    move-object v2, p1

    .line 28
    invoke-static/range {v2 .. v7}, Lo0/I;->s1(Lo0/I;ZZZILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    move-object v2, p1

    .line 33
    invoke-virtual {v2}, Lo0/I;->e0()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Lo0/I;->p1(Z)V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-virtual {v2}, Lo0/I;->k0()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    const/4 v12, 0x6

    .line 49
    const/4 v13, 0x0

    .line 50
    const/4 v9, 0x1

    .line 51
    const/4 v10, 0x0

    .line 52
    const/4 v11, 0x0

    .line 53
    move-object v8, v2

    .line 54
    invoke-static/range {v8 .. v13}, Lo0/I;->w1(Lo0/I;ZZZILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    invoke-virtual {v2}, Lo0/I;->c0()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    invoke-virtual {v2, v1}, Lo0/I;->t1(Z)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void

    .line 68
    :cond_4
    move-object v2, p1

    .line 69
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    new-instance v0, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string v1, "Unexpected state "

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Lo0/I;->d0()Lo0/I$e;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p1
.end method

.method public final y(Lo0/n0;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lo0/I;->E:Lo0/n0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    const/4 v3, 0x0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v4, "Cannot attach "

    .line 19
    .line 20
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v4, " as it already is attached.  Tree: "

    .line 27
    .line 28
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-static {p0, v1, v2, v3}, Lo0/I;->E(Lo0/I;IILjava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object v0, p0, Lo0/I;->D:Lo0/I;

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, v0, Lo0/I;->E:Lo0/n0;

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    move-object v0, v3

    .line 55
    :goto_1
    invoke-static {v0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move v0, v1

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    :goto_2
    move v0, v2

    .line 65
    :goto_3
    if-nez v0, :cond_7

    .line 66
    .line 67
    new-instance v0, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v4, "Attaching to a different owner("

    .line 73
    .line 74
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v4, ") than the parent\'s owner("

    .line 81
    .line 82
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    if-eqz v4, :cond_5

    .line 90
    .line 91
    iget-object v4, v4, Lo0/I;->E:Lo0/n0;

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_5
    move-object v4, v3

    .line 95
    :goto_4
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v4, "). This tree: "

    .line 99
    .line 100
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-static {p0, v1, v2, v3}, Lo0/I;->E(Lo0/I;IILjava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v4, " Parent tree: "

    .line 111
    .line 112
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget-object v4, p0, Lo0/I;->D:Lo0/I;

    .line 116
    .line 117
    if-eqz v4, :cond_6

    .line 118
    .line 119
    invoke-static {v4, v1, v2, v3}, Lo0/I;->E(Lo0/I;IILjava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    goto :goto_5

    .line 124
    :cond_6
    move-object v4, v3

    .line 125
    :goto_5
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_7
    invoke-virtual {p0}, Lo0/I;->w0()Lo0/I;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-nez v0, :cond_8

    .line 140
    .line 141
    invoke-virtual {p0}, Lo0/I;->j0()Lo0/W;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-virtual {v4, v2}, Lo0/W;->T1(Z)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Lo0/I;->g0()Lo0/U;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    if-eqz v4, :cond_8

    .line 153
    .line 154
    invoke-virtual {v4}, Lo0/U;->D1()V

    .line 155
    .line 156
    .line 157
    :cond_8
    invoke-virtual {p0}, Lo0/I;->s0()Lo0/d0;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    if-eqz v0, :cond_9

    .line 162
    .line 163
    invoke-virtual {v0}, Lo0/I;->W()Lo0/d0;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    goto :goto_6

    .line 168
    :cond_9
    move-object v5, v3

    .line 169
    :goto_6
    invoke-virtual {v4, v5}, Lo0/d0;->a3(Lo0/d0;)V

    .line 170
    .line 171
    .line 172
    iput-object p1, p0, Lo0/I;->E:Lo0/n0;

    .line 173
    .line 174
    if-eqz v0, :cond_a

    .line 175
    .line 176
    iget v4, v0, Lo0/I;->F:I

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_a
    const/4 v4, -0x1

    .line 180
    :goto_7
    add-int/2addr v4, v2

    .line 181
    iput v4, p0, Lo0/I;->F:I

    .line 182
    .line 183
    iget-object v2, p0, Lo0/I;->a0:Landroidx/compose/ui/e;

    .line 184
    .line 185
    if-eqz v2, :cond_b

    .line 186
    .line 187
    invoke-direct {p0, v2}, Lo0/I;->u(Landroidx/compose/ui/e;)V

    .line 188
    .line 189
    .line 190
    :cond_b
    iput-object v3, p0, Lo0/I;->a0:Landroidx/compose/ui/e;

    .line 191
    .line 192
    sget-boolean v2, LT/f;->c:Z

    .line 193
    .line 194
    const/16 v3, 0x8

    .line 195
    .line 196
    if-nez v2, :cond_c

    .line 197
    .line 198
    iget-object v2, p0, Lo0/I;->U:Lo0/b0;

    .line 199
    .line 200
    invoke-static {v3}, Lo0/f0;->a(I)I

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    invoke-virtual {v2, v4}, Lo0/b0;->p(I)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_c

    .line 209
    .line 210
    invoke-virtual {p0}, Lo0/I;->R0()V

    .line 211
    .line 212
    .line 213
    :cond_c
    invoke-interface {p1, p0}, Lo0/n0;->x(Lo0/I;)V

    .line 214
    .line 215
    .line 216
    iget-boolean v2, p0, Lo0/I;->x:Z

    .line 217
    .line 218
    if-eqz v2, :cond_d

    .line 219
    .line 220
    invoke-direct {p0, p0}, Lo0/I;->F1(Lo0/I;)V

    .line 221
    .line 222
    .line 223
    goto :goto_8

    .line 224
    :cond_d
    iget-object v2, p0, Lo0/I;->D:Lo0/I;

    .line 225
    .line 226
    if-eqz v2, :cond_e

    .line 227
    .line 228
    iget-object v2, v2, Lo0/I;->y:Lo0/I;

    .line 229
    .line 230
    if-nez v2, :cond_f

    .line 231
    .line 232
    :cond_e
    iget-object v2, p0, Lo0/I;->y:Lo0/I;

    .line 233
    .line 234
    :cond_f
    invoke-direct {p0, v2}, Lo0/I;->F1(Lo0/I;)V

    .line 235
    .line 236
    .line 237
    iget-object v2, p0, Lo0/I;->y:Lo0/I;

    .line 238
    .line 239
    if-nez v2, :cond_10

    .line 240
    .line 241
    iget-object v2, p0, Lo0/I;->U:Lo0/b0;

    .line 242
    .line 243
    const/16 v4, 0x200

    .line 244
    .line 245
    invoke-static {v4}, Lo0/f0;->a(I)I

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    invoke-virtual {v2, v4}, Lo0/b0;->p(I)Z

    .line 250
    .line 251
    .line 252
    move-result v2

    .line 253
    if-eqz v2, :cond_10

    .line 254
    .line 255
    invoke-direct {p0, p0}, Lo0/I;->F1(Lo0/I;)V

    .line 256
    .line 257
    .line 258
    :cond_10
    :goto_8
    invoke-virtual {p0}, Lo0/I;->x()Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-nez v2, :cond_11

    .line 263
    .line 264
    iget-object v2, p0, Lo0/I;->U:Lo0/b0;

    .line 265
    .line 266
    invoke-virtual {v2}, Lo0/b0;->s()V

    .line 267
    .line 268
    .line 269
    :cond_11
    iget-object v2, p0, Lo0/I;->A:Lo0/Z;

    .line 270
    .line 271
    invoke-virtual {v2}, Lo0/Z;->c()LI/c;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    iget-object v4, v2, LI/c;->q:[Ljava/lang/Object;

    .line 276
    .line 277
    invoke-virtual {v2}, LI/c;->o()I

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    :goto_9
    if-ge v1, v2, :cond_12

    .line 282
    .line 283
    aget-object v5, v4, v1

    .line 284
    .line 285
    check-cast v5, Lo0/I;

    .line 286
    .line 287
    invoke-virtual {v5, p1}, Lo0/I;->y(Lo0/n0;)V

    .line 288
    .line 289
    .line 290
    add-int/lit8 v1, v1, 0x1

    .line 291
    .line 292
    goto :goto_9

    .line 293
    :cond_12
    invoke-virtual {p0}, Lo0/I;->x()Z

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    if-nez v1, :cond_13

    .line 298
    .line 299
    iget-object v1, p0, Lo0/I;->U:Lo0/b0;

    .line 300
    .line 301
    invoke-virtual {v1}, Lo0/b0;->y()V

    .line 302
    .line 303
    .line 304
    :cond_13
    invoke-virtual {p0}, Lo0/I;->N0()V

    .line 305
    .line 306
    .line 307
    if-eqz v0, :cond_14

    .line 308
    .line 309
    invoke-virtual {v0}, Lo0/I;->N0()V

    .line 310
    .line 311
    .line 312
    :cond_14
    iget-object v0, p0, Lo0/I;->b0:Lkotlin/jvm/functions/Function1;

    .line 313
    .line 314
    if-eqz v0, :cond_15

    .line 315
    .line 316
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    :cond_15
    iget-object v0, p0, Lo0/I;->V:Lo0/N;

    .line 320
    .line 321
    invoke-virtual {v0}, Lo0/N;->Z()V

    .line 322
    .line 323
    .line 324
    sget-boolean v0, LT/f;->c:Z

    .line 325
    .line 326
    if-eqz v0, :cond_16

    .line 327
    .line 328
    invoke-virtual {p0}, Lo0/I;->x()Z

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    if-nez v0, :cond_16

    .line 333
    .line 334
    iget-object v0, p0, Lo0/I;->U:Lo0/b0;

    .line 335
    .line 336
    invoke-static {v3}, Lo0/f0;->a(I)I

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    invoke-virtual {v0, v1}, Lo0/b0;->p(I)Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_16

    .line 345
    .line 346
    invoke-virtual {p0}, Lo0/I;->R0()V

    .line 347
    .line 348
    .line 349
    :cond_16
    invoke-interface {p1, p0}, Lo0/n0;->n(Lo0/I;)V

    .line 350
    .line 351
    .line 352
    return-void
.end method

.method public y0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/I;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final z0()Landroidx/compose/ui/layout/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/I;->W:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final z1()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lo0/I;->F0()LI/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, LI/c;->q:[Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v0}, LI/c;->o()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v0, :cond_1

    .line 13
    .line 14
    aget-object v3, v1, v2

    .line 15
    .line 16
    check-cast v3, Lo0/I;

    .line 17
    .line 18
    iget-object v4, v3, Lo0/I;->S:Lo0/I$g;

    .line 19
    .line 20
    iput-object v4, v3, Lo0/I;->R:Lo0/I$g;

    .line 21
    .line 22
    sget-object v5, Lo0/I$g;->s:Lo0/I$g;

    .line 23
    .line 24
    if-eq v4, v5, :cond_0

    .line 25
    .line 26
    invoke-virtual {v3}, Lo0/I;->z1()V

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method
