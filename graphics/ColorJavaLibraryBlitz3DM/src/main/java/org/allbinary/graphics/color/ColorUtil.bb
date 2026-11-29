; jpackage org.allbinary.graphics.color
; jclass ColorUtil extends Object
Global ColorUtil__sinit% = 0
Global ColorUtil__sv_instance% = 0
Function ColorUtil__sget_instance%()
    ColorUtil__clinit()
    Return ColorUtil__sv_instance
    Return 0
End Function
Function ColorUtil__sset_instance%(v%)
    ColorUtil__clinit()
    ColorUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ColorUtil__clinit%()
    If (ColorUtil__sinit <> 0) Then
        Return 0
    EndIf
    ColorUtil__sinit = 1
    Object__clinit()
    ColorUtil__sv_instance = ColorUtil__new_0()
    Return 0
    Return 0
End Function
Function ColorUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ColorUtil__initFields(this)
    Return 0
End Function
Function ColorUtil__new_0%()
    Local this%
    ColorUtil__clinit()
    this = jnew(jcid_ColorUtil, jsize_ColorUtil)
    ColorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorUtil__s_getInstance_0%()
    ColorUtil__clinit()
    Return ColorUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ColorUtil__m_isGreyishOrWhiteLike_1__pO%(this%, p_color%)
    Local l_color%, jt_0%, jt_1%
    l_color = p_color
    jt_0 = (jr_iabs((jm_getRed_0(l_color) - jm_getGreen_0(l_color))) > 20)
    If Not jt_0 Then
        jt_0 = (jr_iabs((jm_getRed_0(l_color) - jm_getBlue_0(l_color))) > 20)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jr_iabs((jm_getGreen_0(l_color) - jm_getBlue_0(l_color))) > 20)
    EndIf
    If jt_1 Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function ColorUtil__m_isDark_1__pO%(this%, p_color%)
    Local l_color%, jt_0%, jt_1%
    l_color = p_color
    jt_0 = (jm_getRed_0(l_color) < 119)
    If jt_0 Then
        jt_0 = (jm_getRed_0(l_color) < 119)
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (jm_getRed_0(l_color) < 119)
    EndIf
    If jt_1 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function

