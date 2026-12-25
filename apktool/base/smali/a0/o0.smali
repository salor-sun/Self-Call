.class public interface abstract La0/o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La0/o0$a;,
        La0/o0$b;
    }
.end annotation


# static fields
.field public static final a:La0/o0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, La0/o0$a;->a:La0/o0$a;

    .line 2
    .line 3
    sput-object v0, La0/o0;->a:La0/o0$a;

    .line 4
    .line 5
    return-void
.end method

.method public static synthetic b(La0/o0;LZ/g;La0/o0$b;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p2, La0/o0$b;->q:La0/o0$b;

    .line 8
    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, La0/o0;->d(LZ/g;La0/o0$b;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: addRect"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic c(La0/o0;LZ/i;La0/o0$b;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p2, La0/o0$b;->q:La0/o0$b;

    .line 8
    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, La0/o0;->g(LZ/i;La0/o0$b;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: addRoundRect"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic f(La0/o0;La0/o0;JILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    sget-object p2, LZ/e;->b:LZ/e$a;

    .line 8
    .line 9
    invoke-virtual {p2}, LZ/e$a;->c()J

    .line 10
    .line 11
    .line 12
    move-result-wide p2

    .line 13
    :cond_0
    invoke-interface {p0, p1, p2, p3}, La0/o0;->i(La0/o0;J)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 18
    .line 19
    const-string p1, "Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method


# virtual methods
.method public abstract a()Z
.end method

.method public abstract d(LZ/g;La0/o0$b;)V
.end method

.method public abstract e(J)V
.end method

.method public abstract g(LZ/i;La0/o0$b;)V
.end method

.method public abstract getBounds()LZ/g;
.end method

.method public abstract h(La0/o0;La0/o0;I)Z
.end method

.method public abstract i(La0/o0;J)V
.end method

.method public abstract isEmpty()Z
.end method

.method public abstract r()V
.end method

.method public abstract reset()V
.end method
