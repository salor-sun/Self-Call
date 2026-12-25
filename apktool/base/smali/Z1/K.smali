.class public final synthetic LZ1/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LG1/m;

.field public final synthetic r:LZ1/L;


# direct methods
.method public synthetic constructor <init>(LG1/m;LZ1/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/K;->q:LG1/m;

    iput-object p2, p0, LZ1/K;->r:LZ1/L;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/K;->q:LG1/m;

    iget-object v1, p0, LZ1/K;->r:LZ1/L;

    invoke-static {v0, v1}, LZ1/L$a;->a(LG1/m;LZ1/L;)V

    return-void
.end method
