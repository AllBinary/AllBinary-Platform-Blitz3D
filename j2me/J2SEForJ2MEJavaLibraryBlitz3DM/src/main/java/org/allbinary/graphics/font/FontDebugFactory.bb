; jpackage org.allbinary.graphics.font
; jclass FontDebugFactory extends Object
Global FontDebugFactory__sinit% = 0
Global FontDebugFactory__sv_instance% = 0
Function FontDebugFactory__sget_instance%()
    FontDebugFactory__clinit()
    Return FontDebugFactory__sv_instance
    Return 0
End Function
Function FontDebugFactory__sset_instance%(v%)
    FontDebugFactory__clinit()
    FontDebugFactory__sv_instance = v
    Return v
    Return 0
End Function
Function FontDebugFactory__clinit%()
    If (FontDebugFactory__sinit <> 0) Then
        Return 0
    EndIf
    FontDebugFactory__sinit = 1
    Object__clinit()
    FontDebugFactory__sv_instance = FontDebugFactory__new_0()
    Return 0
    Return 0
End Function
Function FontDebugFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function FontDebugFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FontDebugFactory__initFields(this)
    Return 0
End Function
Function FontDebugFactory__new_0%()
    Local this%
    FontDebugFactory__clinit()
    this = jnew(jcid_FontDebugFactory, jsize_FontDebugFactory)
    FontDebugFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FontDebugFactory__s_getInstance_0%()
    FontDebugFactory__clinit()
    Return FontDebugFactory__sget_instance()
    Return 0
    Return 0
End Function
Function FontDebugFactory__m_setFont_2__pOO%(this%, p_font%, p_graphics%)
    Local l_font%, l_graphics%
    l_font = p_font
    l_graphics = p_graphics
    jm_setFont_1__hO__xFont(l_graphics, l_font)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

