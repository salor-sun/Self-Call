.class final Lo7/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic q:Lz7/l;

.field final synthetic r:Lo7/N;


# direct methods
.method constructor <init>(Lo7/N;Lz7/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo7/L;->r:Lo7/N;

    .line 2
    .line 3
    iput-object p2, p0, Lo7/L;->q:Lz7/l;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo7/L;->r:Lo7/N;

    .line 2
    .line 3
    iget-object v1, p0, Lo7/L;->q:Lz7/l;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lo7/N;->q2(Lo7/N;Lz7/l;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
