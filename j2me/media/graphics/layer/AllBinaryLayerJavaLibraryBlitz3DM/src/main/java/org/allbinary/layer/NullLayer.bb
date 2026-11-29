; jpackage org.allbinary.layer
; jclass NullLayer extends Layer
Global NullLayer__sinit% = 0
Global NullLayer__sv_instance% = 0
Function NullLayer__sget_instance%()
    NullLayer__clinit()
    Return NullLayer__sv_instance
    Return 0
End Function
Function NullLayer__sset_instance%(v%)
    NullLayer__clinit()
    NullLayer__sv_instance = v
    Return v
    Return 0
End Function
Function NullLayer__clinit%()
    If (NullLayer__sinit <> 0) Then
        Return 0
    EndIf
    NullLayer__sinit = 1
    Layer__clinit()
    NullLayer__sv_instance = NullLayer__new_0()
    Return 0
    Return 0
End Function
Function NullLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullLayer__s_getInstance_0%()
    NullLayer__clinit()
    Return NullLayer__sget_instance()
    Return 0
    Return 0
End Function
Function NullLayer__init_0%(this%)
    Layer__init_2(this, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullLayer__initFields(this)
    Return 0
    Return 0
End Function
Function NullLayer__new_0%()
    Local this%
    NullLayer__clinit()
    this = jnew(jcid_NullLayer, jsize_NullLayer)
    NullLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

