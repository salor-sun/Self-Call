.class Lg1/C$b;
.super Lg1/C$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg1/C;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# direct methods
.method constructor <init>(Lg1/C;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lg1/C$a;-><init>(Lg1/C;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addExtraDataToAccessibilityNodeInfo(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lg1/C$a;->a:Lg1/C;

    .line 2
    .line 3
    invoke-static {p2}, Lg1/B;->m1(Landroid/view/accessibility/AccessibilityNodeInfo;)Lg1/B;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2, p3, p4}, Lg1/C;->a(ILg1/B;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
