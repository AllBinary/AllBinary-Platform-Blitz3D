; jpackage org.platform.opengl
; jclass OpenGLGLUUtils extends Object
Global OpenGLGLUUtils__sinit% = 0
Global OpenGLGLUUtils__sv_instance% = 0
Function OpenGLGLUUtils__sget_instance%()
    OpenGLGLUUtils__clinit()
    Return OpenGLGLUUtils__sv_instance
    Return 0
End Function
Function OpenGLGLUUtils__sset_instance%(v%)
    OpenGLGLUUtils__clinit()
    OpenGLGLUUtils__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLGLUUtils__clinit%()
    If (OpenGLGLUUtils__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLGLUUtils__sinit = 1
    Object__clinit()
    OpenGLGLUUtils__sv_instance = OpenGLGLUUtils__new_0()
    Return 0
    Return 0
End Function
Function OpenGLGLUUtils__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLGLUUtils__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLGLUUtils__initFields(this)
    Return 0
End Function
Function OpenGLGLUUtils__new_0%()
    Local this%
    OpenGLGLUUtils__clinit()
    this = jnew(jcid_OpenGLGLUUtils, jsize_OpenGLGLUUtils)
    OpenGLGLUUtils__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLGLUUtils__s_getInstance_0%()
    OpenGLGLUUtils__clinit()
    Return OpenGLGLUUtils__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLGLUUtils__m_makeByteBuffer_2__pOZ%(this%, p_bmp%, p_flip%)
    Local l_bmp%, l_flip%
    l_bmp = p_bmp
    l_flip = p_flip
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLGLUUtils__m_texImage2D_8__pOSIIZOIZ__xGL10_String_int_int_boolean_OpenGLESImage_int_boolean%(this%, p_gl%, p_glVersion%, p_target%, p_level%, p_generateMipMap%, p_openGLESImage%, p_border%, p_flip%)
    Local l_gl%, l_glVersion%, l_target%, l_level%, l_generateMipMap%, l_openGLESImage%, l_border%
    Local l_flip%
    l_gl = p_gl
    l_glVersion = p_glVersion
    l_target = p_target
    l_level = p_level
    l_generateMipMap = p_generateMipMap
    l_openGLESImage = p_openGLESImage
    l_border = p_border
    l_flip = p_flip
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLGLUUtils__m_texImage2D_8__pOSIIZOIZ__xGL10_String_int_int_boolean_OpenGLBitmap_int_boolean%(this%, p_gl%, p_glVersion%, p_target%, p_level%, p_generateMipMap%, p_bitmap%, p_border%, p_flip%)
    Local l_gl%, l_glVersion%, l_target%, l_level%, l_generateMipMap%, l_bitmap%, l_border%
    Local l_flip%
    l_gl = p_gl
    l_glVersion = p_glVersion
    l_target = p_target
    l_level = p_level
    l_generateMipMap = p_generateMipMap
    l_bitmap = p_bitmap
    l_border = p_border
    l_flip = p_flip
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

