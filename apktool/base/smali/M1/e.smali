.class public final synthetic LM1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$b;


# instance fields
.field public final synthetic a:LM1/x0;

.field public final synthetic b:LD1/N;


# direct methods
.method public synthetic constructor <init>(LM1/x0;LD1/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/e;->a:LM1/x0;

    iput-object p2, p0, LM1/e;->b:LD1/N;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LD1/r;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM1/e;->a:LM1/x0;

    iget-object v1, p0, LM1/e;->b:LD1/N;

    check-cast p1, LM1/b;

    invoke-static {v0, v1, p1, p2}, LM1/x0;->Y0(LM1/x0;LD1/N;LM1/b;LD1/r;)V

    return-void
.end method
