; jpackage org.allbinary.game.layer.behavior
; jclass GameLayerBehavior extends Object
Global GameLayerBehavior__sinit% = 0
Function GameLayerBehavior__clinit%()
    If (GameLayerBehavior__sinit <> 0) Then
        Return 0
    EndIf
    GameLayerBehavior__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameLayerBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameLayerBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameLayerBehavior__initFields(this)
    Return 0
End Function
Function GameLayerBehavior__new_0%()
    Local this%
    GameLayerBehavior__clinit()
    this = jnew(jcid_GameLayerBehavior, jsize_GameLayerBehavior)
    GameLayerBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

