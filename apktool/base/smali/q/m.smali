.class public abstract Lq/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lq/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq/E;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq/E;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq/m;->a:Lq/l;

    .line 8
    .line 9
    return-void
.end method

.method public static final varargs a([I)Lq/l;
    .locals 2

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lq/E;

    .line 7
    .line 8
    array-length v1, p0

    .line 9
    invoke-direct {v0, v1}, Lq/E;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iget v1, v0, Lq/l;->b:I

    .line 13
    .line 14
    invoke-virtual {v0, v1, p0}, Lq/E;->g(I[I)Z

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static final b(I)Lq/E;
    .locals 2

    .line 1
    new-instance v0, Lq/E;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lq/E;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lq/E;->f(I)Z

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
