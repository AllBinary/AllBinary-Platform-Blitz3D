; jpackage org.allbinary.graphics.opengles
; jclass VertexAttributePointerOpenGLProcessor extends ObjectThreedOpenGLProcessor
Global VertexAttributePointerOpenGLProcessor__sinit% = 0
Global VertexAttributePointerOpenGLProcessor__sv_instance% = 0
Function VertexAttributePointerOpenGLProcessor__sget_instance%()
    VertexAttributePointerOpenGLProcessor__clinit()
    Return VertexAttributePointerOpenGLProcessor__sv_instance
    Return 0
End Function
Function VertexAttributePointerOpenGLProcessor__sset_instance%(v%)
    VertexAttributePointerOpenGLProcessor__clinit()
    VertexAttributePointerOpenGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function VertexAttributePointerOpenGLProcessor__clinit%()
    If (VertexAttributePointerOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    VertexAttributePointerOpenGLProcessor__sinit = 1
    ObjectThreedOpenGLProcessor__clinit()
    VertexAttributePointerOpenGLProcessor__sv_instance = VertexAttributePointerOpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function VertexAttributePointerOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function VertexAttributePointerOpenGLProcessor__s_getInstance_0%()
    VertexAttributePointerOpenGLProcessor__clinit()
    Return VertexAttributePointerOpenGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function VertexAttributePointerOpenGLProcessor__init_0%(this%)
    ObjectThreedOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VertexAttributePointerOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function VertexAttributePointerOpenGLProcessor__new_0%()
    Local this%
    VertexAttributePointerOpenGLProcessor__clinit()
    this = jnew(jcid_VertexAttributePointerOpenGLProcessor, jsize_VertexAttributePointerOpenGLProcessor)
    VertexAttributePointerOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VertexAttributePointerOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_anyType%)
    Local l_gl%, l_anyType%
    l_gl = p_gl
    l_anyType = p_anyType
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

