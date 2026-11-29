; jpackage org.allbinary.image
; jclass PreResourceImageUtil extends Object
Global PreResourceImageUtil__sinit% = 0
Global PreResourceImageUtil__sv_instance% = 0
Function PreResourceImageUtil__sget_instance%()
    PreResourceImageUtil__clinit()
    Return PreResourceImageUtil__sv_instance
    Return 0
End Function
Function PreResourceImageUtil__sset_instance%(v%)
    PreResourceImageUtil__clinit()
    PreResourceImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PreResourceImageUtil__clinit%()
    If (PreResourceImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    PreResourceImageUtil__sinit = 1
    Object__clinit()
    PreResourceImageUtil__sv_instance = PreResourceImageUtil__new_0()
    Return 0
    Return 0
End Function
Function PreResourceImageUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PreResourceImageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PreResourceImageUtil__initFields(this)
    Return 0
End Function
Function PreResourceImageUtil__new_0%()
    Local this%
    PreResourceImageUtil__clinit()
    this = jnew(jcid_PreResourceImageUtil, jsize_PreResourceImageUtil)
    PreResourceImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreResourceImageUtil__s_getInstance_0%()
    PreResourceImageUtil__clinit()
    Return PreResourceImageUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PreResourceImageUtil__m_encapsulate_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Return l_image
    Return 0
    Return 0
End Function
Function PreResourceImageUtil__m_updateGL_2__pOO%(this%, p_gl%, p_image%)
    Local l_gl%, l_image%
    l_gl = p_gl
    l_image = p_image
    Return 0
    Return 0
End Function
Function PreResourceImageUtil__m_update_2__pOO%(this%, p_graphics%, p_image%)
    Local l_graphics%, l_image%
    l_graphics = p_graphics
    l_image = p_image
    Return 0
    Return 0
End Function

