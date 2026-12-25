.class public final synthetic Lp6/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp6/d$b;


# instance fields
.field public final synthetic a:Lp6/s;


# direct methods
.method public synthetic constructor <init>(Lp6/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp6/r;->a:Lp6/s;

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp6/r;->a:Lp6/s;

    invoke-static {v0, p1, p2}, Lp6/s;->y(Lp6/s;ILjava/lang/String;)Z

    move-result p1

    return p1
.end method
