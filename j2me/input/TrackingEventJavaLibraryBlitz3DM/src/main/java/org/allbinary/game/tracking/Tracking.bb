; jpackage org.allbinary.game.tracking
; jclass Tracking extends Object
Global Tracking__sinit% = 0
Function Tracking__clinit%()
    If (Tracking__sinit <> 0) Then
        Return 0
    EndIf
    Tracking__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Tracking__initFields%(this%)
    Return 0
    Return 0
End Function
Function Tracking__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Tracking__initFields(this)
    Return 0
    Return 0
End Function
Function Tracking__new_0%()
    Local this%
    Tracking__clinit()
    this = jnew(jcid_Tracking, jsize_Tracking)
    Tracking__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Tracking__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

