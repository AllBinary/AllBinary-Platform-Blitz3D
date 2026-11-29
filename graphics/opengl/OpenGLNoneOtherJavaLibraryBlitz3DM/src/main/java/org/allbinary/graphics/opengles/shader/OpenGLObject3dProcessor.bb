; jpackage org.allbinary.graphics.opengles.shader
; jclass OpenGLObject3dProcessor extends Object
; jfield OpenGLObject3dProcessor commonStrings
Global OpenGLObject3dProcessor__sinit% = 0
Function OpenGLObject3dProcessor__clinit%()
    If (OpenGLObject3dProcessor__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLObject3dProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OpenGLObject3dProcessor__initFields%(this%)
    OpenGLObject3dProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLObject3dProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLObject3dProcessor__initFields(this)
    Return 0
End Function
Function OpenGLObject3dProcessor__new_0%()
    Local this%
    OpenGLObject3dProcessor__clinit()
    this = jnew(jcid_OpenGLObject3dProcessor, jsize_OpenGLObject3dProcessor)
    OpenGLObject3dProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLObject3dProcessor__m_process_2__pOO%(this%, p_gl%, p_object3d%)
    Local l_gl%, l_object3d%
    l_gl = p_gl
    l_object3d = p_object3d
    Return 0
    Return 0
End Function
Function OpenGLObject3dProcessor__m_process_3__pOOI%(this%, p_gl%, p_object3d%, p_index%)
    Local l_gl%, l_object3d%, l_index%
    l_gl = p_gl
    l_object3d = p_object3d
    l_index = p_index
    Return 0
    Return 0
End Function

