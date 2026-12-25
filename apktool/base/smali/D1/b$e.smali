.class public final LD1/b$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LD1/b$e;->a:I

    .line 6
    .line 7
    iput v0, p0, LD1/b$e;->b:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    iput v1, p0, LD1/b$e;->c:I

    .line 11
    .line 12
    iput v1, p0, LD1/b$e;->d:I

    .line 13
    .line 14
    iput v0, p0, LD1/b$e;->e:I

    .line 15
    .line 16
    iput-boolean v0, p0, LD1/b$e;->f:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()LD1/b;
    .locals 8

    .line 1
    new-instance v0, LD1/b;

    .line 2
    .line 3
    iget v1, p0, LD1/b$e;->a:I

    .line 4
    .line 5
    iget v2, p0, LD1/b$e;->b:I

    .line 6
    .line 7
    iget v3, p0, LD1/b$e;->c:I

    .line 8
    .line 9
    iget v4, p0, LD1/b$e;->d:I

    .line 10
    .line 11
    iget v5, p0, LD1/b$e;->e:I

    .line 12
    .line 13
    iget-boolean v6, p0, LD1/b$e;->f:Z

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    invoke-direct/range {v0 .. v7}, LD1/b;-><init>(IIIIIZLD1/b$a;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public b(I)LD1/b$e;
    .locals 0

    .line 1
    iput p1, p0, LD1/b$e;->d:I

    .line 2
    .line 3
    return-object p0
.end method

.method public c(I)LD1/b$e;
    .locals 0

    .line 1
    iput p1, p0, LD1/b$e;->a:I

    .line 2
    .line 3
    return-object p0
.end method

.method public d(I)LD1/b$e;
    .locals 0

    .line 1
    iput p1, p0, LD1/b$e;->b:I

    .line 2
    .line 3
    return-object p0
.end method

.method public e(Z)LD1/b$e;
    .locals 0

    .line 1
    iput-boolean p1, p0, LD1/b$e;->f:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public f(I)LD1/b$e;
    .locals 0

    .line 1
    iput p1, p0, LD1/b$e;->e:I

    .line 2
    .line 3
    return-object p0
.end method

.method public g(I)LD1/b$e;
    .locals 0

    .line 1
    iput p1, p0, LD1/b$e;->c:I

    .line 2
    .line 3
    return-object p0
.end method
