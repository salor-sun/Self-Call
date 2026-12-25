.class public final LP4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private q:I

.field private final r:Ln4/a;


# direct methods
.method public constructor <init>(ILn4/a;)V
    .locals 1

    .line 1
    const-string v0, "bitmap"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, LP4/a;->q:I

    .line 10
    .line 11
    iput-object p2, p0, LP4/a;->r:Ln4/a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Ln4/a;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/a;->r:Ln4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, LP4/a;->q:I

    .line 2
    .line 3
    return v0
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, LP4/a;->r:Ln4/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ln4/a;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
