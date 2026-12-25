.class public final synthetic Lf2/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf2/e$b;

.field public final synthetic r:LD1/i0;


# direct methods
.method public synthetic constructor <init>(Lf2/e$b;LD1/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/h;->q:Lf2/e$b;

    iput-object p2, p0, Lf2/h;->r:LD1/i0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/h;->q:Lf2/e$b;

    iget-object v1, p0, Lf2/h;->r:LD1/i0;

    invoke-static {v0, v1}, Lf2/e$b;->f(Lf2/e$b;LD1/i0;)V

    return-void
.end method
