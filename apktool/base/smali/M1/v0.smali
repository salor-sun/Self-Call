.class public final synthetic LM1/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:LD1/A;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LM1/b$a;LD1/A;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/v0;->a:LM1/b$a;

    iput-object p2, p0, LM1/v0;->b:LD1/A;

    iput p3, p0, LM1/v0;->c:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM1/v0;->a:LM1/b$a;

    iget-object v1, p0, LM1/v0;->b:LD1/A;

    iget v2, p0, LM1/v0;->c:I

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, p1}, LM1/x0;->L1(LM1/b$a;LD1/A;ILM1/b;)V

    return-void
.end method
