; jpackage org.allbinary.image.opengles
; jclass OpenGLESImageDraw extends Object
Global OpenGLESImageDraw__sinit% = 0
Global OpenGLESImageDraw__sv_instance% = 0
Function OpenGLESImageDraw__sget_instance%()
    OpenGLESImageDraw__clinit()
    Return OpenGLESImageDraw__sv_instance
    Return 0
End Function
Function OpenGLESImageDraw__sset_instance%(v%)
    OpenGLESImageDraw__clinit()
    OpenGLESImageDraw__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLESImageDraw__clinit%()
    If (OpenGLESImageDraw__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESImageDraw__sinit = 1
    Object__clinit()
    OpenGLESImageDraw__sv_instance = OpenGLESImageDraw__new_0()
    Return 0
    Return 0
End Function
Function OpenGLESImageDraw__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESImageDraw__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESImageDraw__initFields(this)
    Return 0
End Function
Function OpenGLESImageDraw__new_0%()
    Local this%
    OpenGLESImageDraw__clinit()
    this = jnew(jcid_OpenGLESImageDraw, jsize_OpenGLESImageDraw)
    OpenGLESImageDraw__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESImageDraw__s_getInstance_0%()
    OpenGLESImageDraw__clinit()
    Return OpenGLESImageDraw__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLESImageDraw__m_drawRegion_9__pOIDDDDIII%(this%, p_gl%, p_viewHeight%, p_x_src%, p_y_src%, p_width%, p_height%, p_x%, p_y%, p_z%)
    Local l_gl%, l_viewHeight%, l_x_src%, l_y_src%, l_width%, l_height%, l_x%, l_y%, l_z%
    l_gl = p_gl
    l_viewHeight = p_viewHeight
    l_x_src = p_x_src
    l_y_src = p_y_src
    l_width = p_width
    l_height = p_height
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Return 0
    Return 0
End Function
Function OpenGLESImageDraw__m_draw_4__pOIII%(this%, p_gl%, p_x%, p_y%, p_z%)
    Local l_gl%, l_x%, l_y%, l_z%
    l_gl = p_gl
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Return 0
    Return 0
End Function

