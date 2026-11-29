; jpackage org.allbinary.graphics.opengles
; jclass OpenGLUtil extends Object
Global OpenGLUtil__sinit% = 0
Global OpenGLUtil__sv_instance% = 0
Function OpenGLUtil__sget_instance%()
    OpenGLUtil__clinit()
    Return OpenGLUtil__sv_instance
    Return 0
End Function
Function OpenGLUtil__sset_instance%(v%)
    OpenGLUtil__clinit()
    OpenGLUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLUtil__clinit%()
    If (OpenGLUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLUtil__sinit = 1
    Object__clinit()
    OpenGLUtil__sv_instance = OpenGLUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLUtil__initFields(this)
    Return 0
End Function
Function OpenGLUtil__new_0%()
    Local this%
    OpenGLUtil__clinit()
    this = jnew(jcid_OpenGLUtil, jsize_OpenGLUtil)
    OpenGLUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLUtil__s_getInstance_0%()
    OpenGLUtil__clinit()
    Return OpenGLUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_addImage_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Return l_image
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_clear_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLUtil__m_addRunnable_1__pO%(this%, p_runnable%)
    Local l_runnable%
    l_runnable = p_runnable
    Return 0
    Return 0
End Function

