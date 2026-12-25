.class public final synthetic LM1/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:I

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LM1/b$a;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/o;->a:LM1/b$a;

    iput p2, p0, LM1/o;->b:I

    iput-boolean p3, p0, LM1/o;->c:Z

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM1/o;->a:LM1/b$a;

    iget v1, p0, LM1/o;->b:I

    iget-boolean v2, p0, LM1/o;->c:Z

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, p1}, LM1/x0;->I1(LM1/b$a;IZLM1/b;)V

    return-void
.end method
