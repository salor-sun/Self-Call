.class LJ1/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHc/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ1/a;->u(LHc/e;)LHc/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:Lcom/google/common/util/concurrent/v;

.field final synthetic r:LJ1/a;


# direct methods
.method constructor <init>(LJ1/a;Lcom/google/common/util/concurrent/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ1/a$a;->r:LJ1/a;

    .line 2
    .line 3
    iput-object p2, p0, LJ1/a$a;->q:Lcom/google/common/util/concurrent/v;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public e(LHc/e;Ljava/io/IOException;)V
    .locals 0

    .line 1
    iget-object p1, p0, LJ1/a$a;->q:Lcom/google/common/util/concurrent/v;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/google/common/util/concurrent/v;->F(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LHc/e;LHc/D;)V
    .locals 0

    .line 1
    iget-object p1, p0, LJ1/a$a;->q:Lcom/google/common/util/concurrent/v;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/google/common/util/concurrent/v;->E(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
