; jpackage org.platform.opengl
; jclass OpenGLGLU extends Object
Global OpenGLGLU__sinit% = 0
Global OpenGLGLU__sv_instance% = 0
Function OpenGLGLU__sget_instance%()
    OpenGLGLU__clinit()
    Return OpenGLGLU__sv_instance
    Return 0
End Function
Function OpenGLGLU__sset_instance%(v%)
    OpenGLGLU__clinit()
    OpenGLGLU__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLGLU__clinit%()
    If (OpenGLGLU__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLGLU__sinit = 1
    Object__clinit()
    OpenGLGLU__sv_instance = OpenGLGLU__new_0()
    Return 0
    Return 0
End Function
Function OpenGLGLU__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLGLU__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLGLU__initFields(this)
    Return 0
End Function
Function OpenGLGLU__new_0%()
    Local this%
    OpenGLGLU__clinit()
    this = jnew(jcid_OpenGLGLU, jsize_OpenGLGLU)
    OpenGLGLU__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLGLU__s_getInstance_0%()
    OpenGLGLU__clinit()
    Return OpenGLGLU__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLGLU__m_gluLookAt_10__pODDDDDDDDD%(this%, p_gl%, p_eyeX%, p_eyeY%, p_eyeZ%, p_centerX%, p_centerY%, p_centerZ%, p_upX%, p_upY%, p_upZ%)
    Local l_gl%, l_eyeX%, l_eyeY%, l_eyeZ%, l_centerX%, l_centerY%, l_centerZ%, l_upX%, l_upY%
    Local l_upZ%
    l_gl = p_gl
    l_eyeX = p_eyeX
    l_eyeY = p_eyeY
    l_eyeZ = p_eyeZ
    l_centerX = p_centerX
    l_centerY = p_centerY
    l_centerZ = p_centerZ
    l_upX = p_upX
    l_upY = p_upY
    l_upZ = p_upZ
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLGLU__m_gluProject_12__pODDDAIAIAIAI%(this%, p_gl%, p_objX%, p_objY%, p_objZ%, p_model%, p_modelOffset%, p_project%, p_projectOffset%, p_view%, p_viewOffset%, p_win%, p_winOffset%)
    Local l_gl%, l_objX%, l_objY%, l_objZ%, l_model%, l_modelOffset%, l_project%, l_projectOffset%
    Local l_view%, l_viewOffset%, l_win%, l_winOffset%
    l_gl = p_gl
    l_objX = p_objX
    l_objY = p_objY
    l_objZ = p_objZ
    l_model = p_model
    l_modelOffset = p_modelOffset
    l_project = p_project
    l_projectOffset = p_projectOffset
    l_view = p_view
    l_viewOffset = p_viewOffset
    l_win = p_win
    l_winOffset = p_winOffset
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLGLU__m_gluUnProject_12__pODDDAIAIAIAI%(this%, p_gl%, p_winX%, p_winY%, p_winZ%, p_model%, p_modelOffset%, p_project%, p_projectOffset%, p_view%, p_viewOffset%, p_obj%, p_objOffset%)
    Local l_gl%, l_winX%, l_winY%, l_winZ%, l_model%, l_modelOffset%, l_project%, l_projectOffset%
    Local l_view%, l_viewOffset%, l_obj%, l_objOffset%
    l_gl = p_gl
    l_winX = p_winX
    l_winY = p_winY
    l_winZ = p_winZ
    l_model = p_model
    l_modelOffset = p_modelOffset
    l_project = p_project
    l_projectOffset = p_projectOffset
    l_view = p_view
    l_viewOffset = p_viewOffset
    l_obj = p_obj
    l_objOffset = p_objOffset
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLGLU__m_glFrustumf_7__pODDDDDD%(this%, p_gl%, p_lt%, p_rt%, p_btm%, p_top%, p_zNear%, p_zFar%)
    Local l_gl%, l_lt%, l_rt%, l_btm%, l_top%, l_zNear%, l_zFar%
    l_gl = p_gl
    l_lt = p_lt
    l_rt = p_rt
    l_btm = p_btm
    l_top = p_top
    l_zNear = p_zNear
    l_zFar = p_zFar
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

