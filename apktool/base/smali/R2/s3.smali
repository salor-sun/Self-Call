.class public final synthetic LR2/s3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D3;

.field public final synthetic r:LR2/c3$g;

.field public final synthetic s:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(LR2/D3;LR2/c3$g;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/s3;->q:LR2/D3;

    iput-object p2, p0, LR2/s3;->r:LR2/c3$g;

    iput-object p3, p0, LR2/s3;->s:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/s3;->q:LR2/D3;

    iget-object v1, p0, LR2/s3;->r:LR2/c3$g;

    iget-object v2, p0, LR2/s3;->s:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2}, LR2/D3;->r(LR2/D3;LR2/c3$g;Ljava/lang/Runnable;)V

    return-void
.end method
