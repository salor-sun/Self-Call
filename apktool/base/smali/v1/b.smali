.class public final synthetic Lv1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Ljava/lang/String;

.field public final synthetic r:Lv1/g;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lv1/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv1/b;->q:Ljava/lang/String;

    iput-object p2, p0, Lv1/b;->r:Lv1/g;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv1/b;->q:Ljava/lang/String;

    iget-object v1, p0, Lv1/b;->r:Lv1/g;

    invoke-static {v0, v1}, Lv1/c;->a(Ljava/lang/String;Lv1/g;)V

    return-void
.end method
