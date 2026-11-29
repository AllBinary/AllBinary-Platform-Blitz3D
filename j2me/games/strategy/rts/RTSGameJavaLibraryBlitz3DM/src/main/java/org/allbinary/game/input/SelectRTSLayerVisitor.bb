; jpackage org.allbinary.game.input
; jclass SelectRTSLayerVisitor extends Visitor
Global SelectRTSLayerVisitor__sinit% = 0
Function SelectRTSLayerVisitor__clinit%()
    If (SelectRTSLayerVisitor__sinit <> 0) Then
        Return 0
    EndIf
    SelectRTSLayerVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function SelectRTSLayerVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectRTSLayerVisitor__init_0%(this%)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectRTSLayerVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function SelectRTSLayerVisitor__new_0%()
    Local this%
    SelectRTSLayerVisitor__clinit()
    this = jnew(jcid_SelectRTSLayerVisitor, jsize_SelectRTSLayerVisitor)
    SelectRTSLayerVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

