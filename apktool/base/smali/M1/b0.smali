.class public final synthetic LM1/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:LD1/v;

.field public final synthetic c:LL1/c;


# direct methods
.method public synthetic constructor <init>(LM1/b$a;LD1/v;LL1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/b0;->a:LM1/b$a;

    iput-object p2, p0, LM1/b0;->b:LD1/v;

    iput-object p3, p0, LM1/b0;->c:LL1/c;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM1/b0;->a:LM1/b$a;

    iget-object v1, p0, LM1/b0;->b:LD1/v;

    iget-object v2, p0, LM1/b0;->c:LL1/c;

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, p1}, LM1/x0;->u1(LM1/b$a;LD1/v;LL1/c;LM1/b;)V

    return-void
.end method
