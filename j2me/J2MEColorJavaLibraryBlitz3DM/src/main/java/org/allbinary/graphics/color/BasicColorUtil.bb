; jpackage org.allbinary.graphics.color
; jclass BasicColorUtil extends Object
; jfield BasicColorUtil ZERO_ARRAY ALPHA isAlpha ffOpaque
Global BasicColorUtil__sinit% = 0
Global BasicColorUtil__sv_instance% = 0
Function BasicColorUtil__sget_instance%()
    BasicColorUtil__clinit()
    Return BasicColorUtil__sv_instance
    Return 0
End Function
Function BasicColorUtil__sset_instance%(v%)
    BasicColorUtil__clinit()
    BasicColorUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BasicColorUtil__clinit%()
    If (BasicColorUtil__sinit <> 0) Then
        Return 0
    EndIf
    BasicColorUtil__sinit = 1
    Object__clinit()
    BasicColorUtil__sv_instance = BasicColorUtil__new_0()
    Return 0
    Return 0
End Function
Function BasicColorUtil__initFields%(this%)
    BasicColorUtil__uset_ZERO_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorUtil__uset_ALPHA(this, $FF000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorUtil__uset_isAlpha(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorUtil__uset_ffOpaque(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicColorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicColorUtil__initFields(this)
    Return 0
End Function
Function BasicColorUtil__new_0%()
    Local this%
    BasicColorUtil__clinit()
    this = jnew(jcid_BasicColorUtil, jsize_BasicColorUtil)
    BasicColorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicColorUtil__s_getInstance_0%()
    BasicColorUtil__clinit()
    Return BasicColorUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BasicColorUtil__m_getRGB_3__pIII%(this%, p_red%, p_green%, p_blue%)
    Local l_red%, l_green%, l_blue%, l_value%
    l_red = p_red
    l_green = p_green
    l_blue = p_blue
    l_value = 0
    If (BasicColorUtil__uget_isAlpha(this) <> 0) Then
        If (BasicColorUtil__uget_ffOpaque(this) <> 0) Then
            l_value = BasicColorUtil__uget_ALPHA(this)
        EndIf
    EndIf
    l_value = (((jishl(l_red, 16)) Or l_value))
    l_value = (((jishl(l_green, 8)) Or l_value))
    l_value = ((l_blue Or l_value))
    Return l_value
    Return 0
    Return 0
End Function
Function BasicColorUtil__m_getARGB_4__pIIII%(this%, p_alphaValue%, p_r%, p_g%, p_b%)
    Local l_alphaValue%, l_r%, l_g%, l_b%
    l_alphaValue = p_alphaValue
    l_r = p_r
    l_g = p_g
    l_b = p_b
    Return (((((((jishl(l_alphaValue, 24)) And BasicColorUtil__uget_ALPHA(this)))) + ((((jishl(l_r, 16)) And 16711680)))) + ((((jishl(l_g, 8)) And 65280)))) + (((l_b And 255))))
    Return 0
    Return 0
End Function
Function BasicColorUtil__m_get_2__pII%(this%, p_alphaValue%, p_color%)
    Local l_alphaValue%, l_color%
    l_alphaValue = p_alphaValue
    l_color = p_color
    Return (((((jishl(l_alphaValue, 24)) And BasicColorUtil__uget_ALPHA(this)))) + l_color)
    Return 0
    Return 0
End Function
Function BasicColorUtil__m_invert_1__pI%(this%, p_color%)
    Local l_color%
    l_color = p_color
    Return ((((16777215 - l_color)) Or BasicColorUtil__uget_ALPHA(this)))
    Return 0
    Return 0
End Function

