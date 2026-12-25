.class public final synthetic LM1/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:I

.field public final synthetic c:J

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(LM1/b$a;IJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/m0;->a:LM1/b$a;

    iput p2, p0, LM1/m0;->b:I

    iput-wide p3, p0, LM1/m0;->c:J

    iput-wide p5, p0, LM1/m0;->d:J

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, LM1/m0;->a:LM1/b$a;

    iget v1, p0, LM1/m0;->b:I

    iget-wide v2, p0, LM1/m0;->c:J

    iget-wide v4, p0, LM1/m0;->d:J

    move-object v6, p1

    check-cast v6, LM1/b;

    invoke-static/range {v0 .. v6}, LM1/x0;->P0(LM1/b$a;IJJLM1/b;)V

    return-void
.end method
