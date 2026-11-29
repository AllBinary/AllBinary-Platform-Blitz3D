; jpackage org.allbinary.image.opengles
; jclass OpenGLESImageProcessor extends Object
Global OpenGLESImageProcessor__sinit% = 0
Global OpenGLESImageProcessor__sv_instance% = 0
Function OpenGLESImageProcessor__sget_instance%()
    OpenGLESImageProcessor__clinit()
    Return OpenGLESImageProcessor__sv_instance
    Return 0
End Function
Function OpenGLESImageProcessor__sset_instance%(v%)
    OpenGLESImageProcessor__clinit()
    OpenGLESImageProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLESImageProcessor__clinit%()
    If (OpenGLESImageProcessor__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESImageProcessor__sinit = 1
    Object__clinit()
    OpenGLESImageProcessor__sv_instance = OpenGLESImageProcessor__new_0()
    Return 0
    Return 0
End Function
Function OpenGLESImageProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESImageProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESImageProcessor__initFields(this)
    Return 0
End Function
Function OpenGLESImageProcessor__new_0%()
    Local this%
    OpenGLESImageProcessor__clinit()
    this = jnew(jcid_OpenGLESImageProcessor, jsize_OpenGLESImageProcessor)
    OpenGLESImageProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESImageProcessor__s_getInstance_0%()
    OpenGLESImageProcessor__clinit()
    Return OpenGLESImageProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLESImageProcessor__m_translate_3__pODD%(this%, p_gl%, p_translateX%, p_translateY%)
    Local l_gl%, l_translateX%, l_translateY%
    l_gl = p_gl
    l_translateX = p_translateX
    l_translateY = p_translateY
    jm_glTranslatef_3__hDDI(l_gl, l_translateX, l_translateY, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImageProcessor__m_rotate_2__pOD%(this%, p_gl%, p_angle%)
    Local l_gl%, l_angle%
    l_gl = p_gl
    l_angle = p_angle
    jm_glRotatef_4__hDIII(l_gl, jd((0.0 - jf(l_angle))), 0, 0, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImageProcessor__m_scale_3__pODD%(this%, p_gl%, p_scaleX%, p_scaleY%)
    Local l_gl%, l_scaleX%, l_scaleY%
    l_gl = p_gl
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    jm_glScalef_3__hDDI(l_gl, l_scaleX, l_scaleY, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImageProcessor__m_colorMask_5__pODDDD%(this%, p_gl%, p_red%, p_green%, p_blue%, p_alpha%)
    Local l_gl%, l_red%, l_green%, l_blue%, l_alpha%
    l_gl = p_gl
    l_red = p_red
    l_green = p_green
    l_blue = p_blue
    l_alpha = p_alpha
    Return 0
    Return 0
End Function

