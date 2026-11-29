; jpackage org.allbinary.game.displayable.canvas
; jclass NullAllBinaryGameCanvas extends Object implements AllBinaryGameCanvasInterface
Global NullAllBinaryGameCanvas__sinit% = 0
Global NullAllBinaryGameCanvas__sv_NULL_ALLBINARY_GAME_CANVAS% = 0
Function NullAllBinaryGameCanvas__sget_NULL_ALLBINARY_GAME_CANVAS%()
    NullAllBinaryGameCanvas__clinit()
    Return NullAllBinaryGameCanvas__sv_NULL_ALLBINARY_GAME_CANVAS
    Return 0
End Function
Function NullAllBinaryGameCanvas__sset_NULL_ALLBINARY_GAME_CANVAS%(v%)
    NullAllBinaryGameCanvas__clinit()
    NullAllBinaryGameCanvas__sv_NULL_ALLBINARY_GAME_CANVAS = v
    Return v
    Return 0
End Function
Function NullAllBinaryGameCanvas__clinit%()
    If (NullAllBinaryGameCanvas__sinit <> 0) Then
        Return 0
    EndIf
    NullAllBinaryGameCanvas__sinit = 1
    Object__clinit()
    NullAllBinaryGameCanvas__sv_NULL_ALLBINARY_GAME_CANVAS = NullAllBinaryGameCanvas__new_0()
    Return 0
    Return 0
End Function
Function NullAllBinaryGameCanvas__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullAllBinaryGameCanvas__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullAllBinaryGameCanvas__initFields(this)
    Return 0
End Function
Function NullAllBinaryGameCanvas__new_0%()
    Local this%
    NullAllBinaryGameCanvas__clinit()
    this = jnew(jcid_NullAllBinaryGameCanvas, jsize_NullAllBinaryGameCanvas)
    NullAllBinaryGameCanvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullAllBinaryGameCanvas__m_getLayerManager_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullAllBinaryGameCanvas__m_addCommand_1__pO%(this%, p_cmd%)
    Local l_cmd%
    l_cmd = p_cmd
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullAllBinaryGameCanvas__m_getHeight_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullAllBinaryGameCanvas__m_getWidth_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullAllBinaryGameCanvas__m_removeCommand_1__pO%(this%, p_cmd%)
    Local l_cmd%
    l_cmd = p_cmd
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullAllBinaryGameCanvas__m_setCommandListener_1__pO%(this%, p_l%)
    Local l_l%
    l_l = p_l
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

