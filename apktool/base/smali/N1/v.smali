.class public final synthetic LN1/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LN1/y$a;

.field public final synthetic r:J


# direct methods
.method public synthetic constructor <init>(LN1/y$a;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/v;->q:LN1/y$a;

    iput-wide p2, p0, LN1/v;->r:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LN1/v;->q:LN1/y$a;

    iget-wide v1, p0, LN1/v;->r:J

    invoke-static {v0, v1, v2}, LN1/y$a;->e(LN1/y$a;J)V

    return-void
.end method
