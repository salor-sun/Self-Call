.class public final synthetic LQ1/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LQ1/h$f;

.field public final synthetic r:LD1/v;


# direct methods
.method public synthetic constructor <init>(LQ1/h$f;LD1/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ1/i;->q:LQ1/h$f;

    iput-object p2, p0, LQ1/i;->r:LD1/v;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LQ1/i;->q:LQ1/h$f;

    iget-object v1, p0, LQ1/i;->r:LD1/v;

    invoke-static {v0, v1}, LQ1/h$f;->c(LQ1/h$f;LD1/v;)V

    return-void
.end method
