.class public final synthetic LM1/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;


# direct methods
.method public synthetic constructor <init>(LM1/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/o0;->a:LM1/b$a;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM1/o0;->a:LM1/b$a;

    check-cast p1, LM1/b;

    invoke-static {v0, p1}, LM1/x0;->H1(LM1/b$a;LM1/b;)V

    return-void
.end method
