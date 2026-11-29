; jpackage org.allbinary.graphics.opengles
; jclass WithNormalAttributePointerOpenGLProcessor extends ObjectThreedOpenGLProcessor
Global WithNormalAttributePointerOpenGLProcessor__sinit% = 0
Global WithNormalAttributePointerOpenGLProcessor__sv_instance% = 0
Function WithNormalAttributePointerOpenGLProcessor__sget_instance%()
    WithNormalAttributePointerOpenGLProcessor__clinit()
    Return WithNormalAttributePointerOpenGLProcessor__sv_instance
    Return 0
End Function
Function WithNormalAttributePointerOpenGLProcessor__sset_instance%(v%)
    WithNormalAttributePointerOpenGLProcessor__clinit()
    WithNormalAttributePointerOpenGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function WithNormalAttributePointerOpenGLProcessor__clinit%()
    If (WithNormalAttributePointerOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    WithNormalAttributePointerOpenGLProcessor__sinit = 1
    ObjectThreedOpenGLProcessor__clinit()
    WithNormalAttributePointerOpenGLProcessor__sv_instance = WithNormalAttributePointerOpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function WithNormalAttributePointerOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function WithNormalAttributePointerOpenGLProcessor__s_getInstance_0%()
    WithNormalAttributePointerOpenGLProcessor__clinit()
    Return WithNormalAttributePointerOpenGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function WithNormalAttributePointerOpenGLProcessor__init_0%(this%)
    ObjectThreedOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WithNormalAttributePointerOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function WithNormalAttributePointerOpenGLProcessor__new_0%()
    Local this%
    WithNormalAttributePointerOpenGLProcessor__clinit()
    this = jnew(jcid_WithNormalAttributePointerOpenGLProcessor, jsize_WithNormalAttributePointerOpenGLProcessor)
    WithNormalAttributePointerOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WithNormalAttributePointerOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_aObject3d%)
    Local l_gl%, l_aObject3d%
    l_gl = p_gl
    l_aObject3d = p_aObject3d
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

