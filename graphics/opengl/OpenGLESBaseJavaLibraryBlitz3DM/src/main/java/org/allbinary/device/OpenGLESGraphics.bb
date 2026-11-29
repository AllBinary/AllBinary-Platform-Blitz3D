; jpackage org.allbinary.device
; jclass OpenGLESGraphics extends Graphics implements OpenGLSurfaceChangedInterface GraphicsInterface
; jfield OpenGLESGraphics commonStrings gl
Global OpenGLESGraphics__sinit% = 0
Function OpenGLESGraphics__clinit%()
    If (OpenGLESGraphics__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESGraphics__sinit = 1
    Graphics__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__initFields%(this%)
    OpenGLESGraphics__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGraphics__uset_gl(this, NullGL10__sget_NULL_GL10())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__init_0%(this%)
    Graphics__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESGraphics__initFields(this)
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__new_0%()
    Local this%
    OpenGLESGraphics__clinit()
    this = jnew(jcid_OpenGLESGraphics, jsize_OpenGLESGraphics)
    OpenGLESGraphics__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGraphics__m_updateGL_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__m_set_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__m_update_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__m_setOrthoginalMode_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__m_setCameraMode_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__m_getGl10_0%(this%)
    Return OpenGLESGraphics__uget_gl(this)
    Return 0
    Return 0
End Function
Function OpenGLESGraphics__m_setFontDebug_2__pOO%(this%, p_font%, p_fontDebug%)
    Local l_font%, l_fontDebug%
    l_font = p_font
    l_fontDebug = p_fontDebug
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

