.class public final synthetic Lf2/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf2/I$a;

.field public final synthetic r:J

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Lf2/I$a;JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/E;->q:Lf2/I$a;

    iput-wide p2, p0, Lf2/E;->r:J

    iput p4, p0, Lf2/E;->s:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lf2/E;->q:Lf2/I$a;

    iget-wide v1, p0, Lf2/E;->r:J

    iget v3, p0, Lf2/E;->s:I

    invoke-static {v0, v1, v2, v3}, Lf2/I$a;->g(Lf2/I$a;JI)V

    return-void
.end method
