; jpackage org.allbinary.image.opengles
; jclass OpenGLESImageTranslate extends Object
Global OpenGLESImageTranslate__sinit% = 0
Global OpenGLESImageTranslate__sv_instance% = 0
Function OpenGLESImageTranslate__sget_instance%()
    OpenGLESImageTranslate__clinit()
    Return OpenGLESImageTranslate__sv_instance
    Return 0
End Function
Function OpenGLESImageTranslate__sset_instance%(v%)
    OpenGLESImageTranslate__clinit()
    OpenGLESImageTranslate__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLESImageTranslate__clinit%()
    If (OpenGLESImageTranslate__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESImageTranslate__sinit = 1
    Object__clinit()
    OpenGLESImageTranslate__sv_instance = OpenGLESImageTranslate__new_0()
    Return 0
    Return 0
End Function
Function OpenGLESImageTranslate__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESImageTranslate__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESImageTranslate__initFields(this)
    Return 0
End Function
Function OpenGLESImageTranslate__new_0%()
    Local this%
    OpenGLESImageTranslate__clinit()
    this = jnew(jcid_OpenGLESImageTranslate, jsize_OpenGLESImageTranslate)
    OpenGLESImageTranslate__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESImageTranslate__s_getInstance_0%()
    OpenGLESImageTranslate__clinit()
    Return OpenGLESImageTranslate__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLESImageTranslate__m_translate_4__pOODD%(this%, p_gl%, p_openGLESImage%, p_x%, p_y%)
    Local l_gl%, l_openGLESImage%, l_x%, l_y%
    l_gl = p_gl
    l_openGLESImage = p_openGLESImage
    l_x = p_x
    l_y = p_y
    jm_translate_3__hODD__xGL10_float_float(jgetf_imageProcessor(l_openGLESImage), l_gl, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImageTranslate__m_translate2_2__pOO%(this%, p_gl%, p_openGLESImage%)
    Local l_gl%, l_openGLESImage%
    l_gl = p_gl
    l_openGLESImage = p_openGLESImage
    Return 0
    Return 0
End Function

