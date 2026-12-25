.class public LA7/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:LA7/p;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LA7/p;

    .line 5
    .line 6
    invoke-direct {v0}, LA7/p;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LA7/g;->a:LA7/p;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()LA7/f;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/g;->a:LA7/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/g;->a:LA7/p;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LA7/p;->i(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Ljava/lang/Exception;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LA7/g;->a:LA7/p;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LA7/p;->j(Ljava/lang/Exception;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LA7/g;->a:LA7/p;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LA7/p;->k(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
