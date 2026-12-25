.class public final Lp3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/h;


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
.method public a()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public bridge synthetic b()Lh3/j$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp3/d;->c()Lm3/m$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()Lm3/m$a;
    .locals 1

    .line 1
    invoke-static {}, Lo3/b;->d()Lm3/m$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public type()Lib/d;
    .locals 1

    .line 1
    const-class v0, Le3/C;

    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v0

    return-object v0
.end method
