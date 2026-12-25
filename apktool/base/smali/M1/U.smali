.class public final synthetic LM1/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:J

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LM1/b$a;JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/U;->a:LM1/b$a;

    iput-wide p2, p0, LM1/U;->b:J

    iput p4, p0, LM1/U;->c:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LM1/U;->a:LM1/b$a;

    iget-wide v1, p0, LM1/U;->b:J

    iget v3, p0, LM1/U;->c:I

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, v3, p1}, LM1/x0;->z1(LM1/b$a;JILM1/b;)V

    return-void
.end method
