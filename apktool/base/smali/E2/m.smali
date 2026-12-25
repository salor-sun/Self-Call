.class public final synthetic LE2/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LE2/n;


# direct methods
.method public synthetic constructor <init>(LE2/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LE2/m;->a:LE2/n;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE2/m;->a:LE2/n;

    check-cast p1, LE2/d;

    invoke-static {v0, p1}, LE2/n;->c(LE2/n;LE2/d;)V

    return-void
.end method
