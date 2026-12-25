.class public final synthetic LE2/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:Lb8/u$a;


# direct methods
.method public synthetic constructor <init>(Lb8/u$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LE2/q;->a:Lb8/u$a;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE2/q;->a:Lb8/u$a;

    check-cast p1, LE2/d;

    invoke-virtual {v0, p1}, Lb8/u$a;->h(Ljava/lang/Object;)Lb8/u$a;

    return-void
.end method
