.class public final synthetic LR2/I2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/N1;

.field public final synthetic r:LR2/S2$a;


# direct methods
.method public synthetic constructor <init>(LR2/N1;LR2/S2$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/I2;->q:LR2/N1;

    iput-object p2, p0, LR2/I2;->r:LR2/S2$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/I2;->q:LR2/N1;

    iget-object v1, p0, LR2/I2;->r:LR2/S2$a;

    invoke-static {v0, v1}, LR2/S2;->x(LR2/N1;LR2/S2$a;)V

    return-void
.end method
