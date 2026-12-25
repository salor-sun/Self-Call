.class public final synthetic LM1/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:I

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LM1/b$a;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/T;->a:LM1/b$a;

    iput p2, p0, LM1/T;->b:I

    iput-wide p3, p0, LM1/T;->c:J

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LM1/T;->a:LM1/b$a;

    iget v1, p0, LM1/T;->b:I

    iget-wide v2, p0, LM1/T;->c:J

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, v3, p1}, LM1/x0;->C0(LM1/b$a;IJLM1/b;)V

    return-void
.end method
