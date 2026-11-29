; jpackage org.allbinary.graphics.opengles
; jclass OpenGLThreadUtil extends Object
Global OpenGLThreadUtil__sinit% = 0
Global OpenGLThreadUtil__sv_instance% = 0
Function OpenGLThreadUtil__sget_instance%()
    OpenGLThreadUtil__clinit()
    Return OpenGLThreadUtil__sv_instance
    Return 0
End Function
Function OpenGLThreadUtil__sset_instance%(v%)
    OpenGLThreadUtil__clinit()
    OpenGLThreadUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLThreadUtil__clinit%()
    If (OpenGLThreadUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLThreadUtil__sinit = 1
    Object__clinit()
    OpenGLThreadUtil__sv_instance = OpenGLThreadUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLThreadUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLThreadUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLThreadUtil__initFields(this)
    Return 0
End Function
Function OpenGLThreadUtil__new_0%()
    Local this%
    OpenGLThreadUtil__clinit()
    this = jnew(jcid_OpenGLThreadUtil, jsize_OpenGLThreadUtil)
    OpenGLThreadUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLThreadUtil__s_getInstance_0%()
    OpenGLThreadUtil__clinit()
    Return OpenGLThreadUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLThreadUtil__m_set_1__pO%(this%, p_glSurfaceView%)
    Local l_glSurfaceView%
    l_glSurfaceView = p_glSurfaceView
    Return 0
    Return 0
End Function
Function OpenGLThreadUtil__m_onPause_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLThreadUtil__m_onResume_0%(this%)
    Return 0
    Return 0
End Function

