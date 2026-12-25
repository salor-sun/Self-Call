.class public final synthetic Lf2/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf2/I$a;

.field public final synthetic r:I

.field public final synthetic s:J


# direct methods
.method public synthetic constructor <init>(Lf2/I$a;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/D;->q:Lf2/I$a;

    iput p2, p0, Lf2/D;->r:I

    iput-wide p3, p0, Lf2/D;->s:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lf2/D;->q:Lf2/I$a;

    iget v1, p0, Lf2/D;->r:I

    iget-wide v2, p0, Lf2/D;->s:J

    invoke-static {v0, v1, v2, v3}, Lf2/I$a;->c(Lf2/I$a;IJ)V

    return-void
.end method
