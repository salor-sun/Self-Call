.class public final synthetic LM1/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LM1/b$a;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/L;->a:LM1/b$a;

    iput-wide p2, p0, LM1/L;->b:J

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM1/L;->a:LM1/b$a;

    iget-wide v1, p0, LM1/L;->b:J

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, p1}, LM1/x0;->G0(LM1/b$a;JLM1/b;)V

    return-void
.end method
