; jpackage org.allbinary.graphics.opengles
; jclass OpenGLVersionValidator extends Object
; jfield OpenGLVersionValidator EGL_CONTEXT_CLIENT_VERSION_VALUE
Global OpenGLVersionValidator__sinit% = 0
Global OpenGLVersionValidator__sv_instance% = 0
Function OpenGLVersionValidator__sget_instance%()
    OpenGLVersionValidator__clinit()
    Return OpenGLVersionValidator__sv_instance
    Return 0
End Function
Function OpenGLVersionValidator__sset_instance%(v%)
    OpenGLVersionValidator__clinit()
    OpenGLVersionValidator__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLVersionValidator__clinit%()
    If (OpenGLVersionValidator__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLVersionValidator__sinit = 1
    Object__clinit()
    OpenGLVersionValidator__sv_instance = OpenGLVersionValidator__new_0()
    Return 0
    Return 0
End Function
Function OpenGLVersionValidator__initFields%(this%)
    OpenGLVersionValidator__uset_EGL_CONTEXT_CLIENT_VERSION_VALUE(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLVersionValidator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLVersionValidator__initFields(this)
    Return 0
End Function
Function OpenGLVersionValidator__new_0%()
    Local this%
    OpenGLVersionValidator__clinit()
    this = jnew(jcid_OpenGLVersionValidator, jsize_OpenGLVersionValidator)
    OpenGLVersionValidator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLVersionValidator__s_getInstance_0%()
    OpenGLVersionValidator__clinit()
    Return OpenGLVersionValidator__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLVersionValidator__m_isGL31OrHigher_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function OpenGLVersionValidator__m_isAvailable_1__pS%(this%, p_glVersionRequired%)
    Local l_glVersionRequired%
    l_glVersionRequired = p_glVersionRequired
    Return 0
    Return 0
    Return 0
End Function
Function OpenGLVersionValidator__m_setShaderComposite_2__pOO%(this%, p_shaderComposite%, p_anyType%)
    Local l_shaderComposite%, l_anyType%
    l_shaderComposite = p_shaderComposite
    l_anyType = p_anyType
    Return 0
    Return 0
End Function

