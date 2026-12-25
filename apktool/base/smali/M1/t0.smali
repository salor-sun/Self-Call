.class public final synthetic LM1/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:LN1/z$a;


# direct methods
.method public synthetic constructor <init>(LM1/b$a;LN1/z$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/t0;->a:LM1/b$a;

    iput-object p2, p0, LM1/t0;->b:LN1/z$a;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM1/t0;->a:LM1/b$a;

    iget-object v1, p0, LM1/t0;->b:LN1/z$a;

    check-cast p1, LM1/b;

    invoke-static {v0, v1, p1}, LM1/x0;->O0(LM1/b$a;LN1/z$a;LM1/b;)V

    return-void
.end method
