.class public final synthetic LN1/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LN1/y$a;

.field public final synthetic r:I

.field public final synthetic s:J

.field public final synthetic t:J


# direct methods
.method public synthetic constructor <init>(LN1/y$a;IJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/w;->q:LN1/y$a;

    iput p2, p0, LN1/w;->r:I

    iput-wide p3, p0, LN1/w;->s:J

    iput-wide p5, p0, LN1/w;->t:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LN1/w;->q:LN1/y$a;

    iget v1, p0, LN1/w;->r:I

    iget-wide v2, p0, LN1/w;->s:J

    iget-wide v4, p0, LN1/w;->t:J

    invoke-static/range {v0 .. v5}, LN1/y$a;->b(LN1/y$a;IJJ)V

    return-void
.end method
