.class public abstract Lk8/q;
.super Ljava/lang/Object;
.source "SourceFile"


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
.method public final a()Lk8/q;
    .locals 1

    .line 1
    new-instance v0, Lk8/q$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lk8/q$a;-><init>(Lk8/q;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public abstract b(Ls8/a;)Ljava/lang/Object;
.end method

.method public final c(Ljava/lang/Object;)Lk8/f;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Ln8/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ln8/f;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lk8/q;->d(Ls8/c;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ln8/f;->Q0()Lk8/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-object p1

    .line 14
    :catch_0
    move-exception p1

    .line 15
    new-instance v0, Lk8/g;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lk8/g;-><init>(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public abstract d(Ls8/c;Ljava/lang/Object;)V
.end method
