; jpackage org.allbinary.game.configuration.feature
; jclass GameFeatureCanvas extends Canvas
Global GameFeatureCanvas__sinit% = 0
Function GameFeatureCanvas__clinit%()
    If (GameFeatureCanvas__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureCanvas__sinit = 1
    Canvas__clinit()
    Return 0
    Return 0
End Function
Function GameFeatureCanvas__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameFeatureCanvas__init_0%(this%)
    Canvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureCanvas__initFields(this)
    Return 0
    Return 0
End Function
Function GameFeatureCanvas__new_0%()
    Local this%
    GameFeatureCanvas__clinit()
    this = jnew(jcid_GameFeatureCanvas, jsize_GameFeatureCanvas)
    GameFeatureCanvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

