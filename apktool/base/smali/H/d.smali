.class public abstract LH/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/d$a;,
        LH/d$b;,
        LH/d$c;,
        LH/d$d;,
        LH/d$e;,
        LH/d$f;,
        LH/d$g;,
        LH/d$h;,
        LH/d$i;,
        LH/d$j;,
        LH/d$k;,
        LH/d$l;,
        LH/d$m;,
        LH/d$n;,
        LH/d$o;,
        LH/d$p;,
        LH/d$q;,
        LH/d$r;,
        LH/d$s;,
        LH/d$t;,
        LH/d$u;,
        LH/d$v;,
        LH/d$w;,
        LH/d$x;,
        LH/d$y;,
        LH/d$z;,
        LH/d$A;,
        LH/d$B;,
        LH/d$C;,
        LH/d$D;,
        LH/d$E;,
        LH/d$F;,
        LH/d$G;,
        LH/d$H;,
        LH/d$I;,
        LH/d$J;
    }
.end annotation


# instance fields
.field private final a:I

.field private final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method private constructor <init>(II)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LH/d;->a:I

    iput p2, p0, LH/d;->b:I

    return-void
.end method

.method public synthetic constructor <init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p4, p3, 0x1

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move p2, v0

    :cond_1
    const/4 p3, 0x0

    .line 3
    invoke-direct {p0, p1, p2, p3}, LH/d;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LH/d;-><init>(II)V

    return-void
.end method


# virtual methods
.method protected abstract a(LH/e;LG/d;LG/D1;LG/p1;LH/f;)V
.end method

.method public final b(LH/e;LG/d;LG/D1;LG/p1;LH/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p3}, LH/d;->c(LH/e;LG/D1;)LG/b;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    :try_start_0
    invoke-virtual/range {p0 .. p5}, LH/d;->a(LH/e;LG/d;LG/D1;LG/p1;LH/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    move-object p1, v0

    .line 11
    invoke-static {p1, p5, p3, v1}, LH/h;->b(Ljava/lang/Throwable;LH/f;LG/D1;LG/b;)Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    throw p1
.end method

.method protected c(LH/e;LG/D1;)LG/b;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, LH/d;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lib/d;->A()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, ""

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public final f()I
    .locals 1

    .line 1
    iget v0, p0, LH/d;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH/d;->e()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
