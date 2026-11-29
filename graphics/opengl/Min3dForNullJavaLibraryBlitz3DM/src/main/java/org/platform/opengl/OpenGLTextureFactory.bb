; jpackage org.platform.opengl
; jclass OpenGLTextureFactory extends PlatformTextureBaseFactory
; jfield OpenGLTextureFactory gluUtils
Global OpenGLTextureFactory__sinit% = 0
Global OpenGLTextureFactory__sv_instance% = 0
Function OpenGLTextureFactory__sget_instance%()
    OpenGLTextureFactory__clinit()
    Return OpenGLTextureFactory__sv_instance
    Return 0
End Function
Function OpenGLTextureFactory__sset_instance%(v%)
    OpenGLTextureFactory__clinit()
    OpenGLTextureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLTextureFactory__clinit%()
    If (OpenGLTextureFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLTextureFactory__sinit = 1
    PlatformTextureBaseFactory__clinit()
    OpenGLTextureFactory__sv_instance = OpenGLTextureFactory__new_0()
    Return 0
    Return 0
End Function
Function OpenGLTextureFactory__initFields%(this%)
    OpenGLTextureFactory__uset_gluUtils(this, OpenGLGLUUtils__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLTextureFactory__s_getInstance_0%()
    OpenGLTextureFactory__clinit()
    Return OpenGLTextureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLTextureFactory__init_0%(this%)
    PlatformTextureBaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLTextureFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OpenGLTextureFactory__new_0%()
    Local this%
    OpenGLTextureFactory__clinit()
    this = jnew(jcid_OpenGLTextureFactory, jsize_OpenGLTextureFactory)
    OpenGLTextureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLTextureFactory__m_load_6__pOIIOIZ%(this%, p_gl%, p_target%, p_level%, p_image%, p_border%, p_flip%)
    Local l_gl%, l_target%, l_level%, l_image%, l_border%, l_flip%
    l_gl = p_gl
    l_target = p_target
    l_level = p_level
    l_image = p_image
    l_border = p_border
    l_flip = p_flip
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

