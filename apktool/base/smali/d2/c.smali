.class public final synthetic Ld2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Ld2/d$a$a$a;

.field public final synthetic r:I

.field public final synthetic s:J

.field public final synthetic t:J


# direct methods
.method public synthetic constructor <init>(Ld2/d$a$a$a;IJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld2/c;->q:Ld2/d$a$a$a;

    iput p2, p0, Ld2/c;->r:I

    iput-wide p3, p0, Ld2/c;->s:J

    iput-wide p5, p0, Ld2/c;->t:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Ld2/c;->q:Ld2/d$a$a$a;

    iget v1, p0, Ld2/c;->r:I

    iget-wide v2, p0, Ld2/c;->s:J

    iget-wide v4, p0, Ld2/c;->t:J

    invoke-static/range {v0 .. v5}, Ld2/d$a$a;->a(Ld2/d$a$a$a;IJJ)V

    return-void
.end method
