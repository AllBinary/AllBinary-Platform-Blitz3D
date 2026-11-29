; jpackage org.allbinary.graphics.opengles.vbo
; jclass VertexAttributePointerVBOOpenGLProcessor extends ObjectThreedOpenGLProcessor
Global VertexAttributePointerVBOOpenGLProcessor__sinit% = 0
Global VertexAttributePointerVBOOpenGLProcessor__sv_instance% = 0
Function VertexAttributePointerVBOOpenGLProcessor__sget_instance%()
    VertexAttributePointerVBOOpenGLProcessor__clinit()
    Return VertexAttributePointerVBOOpenGLProcessor__sv_instance
    Return 0
End Function
Function VertexAttributePointerVBOOpenGLProcessor__sset_instance%(v%)
    VertexAttributePointerVBOOpenGLProcessor__clinit()
    VertexAttributePointerVBOOpenGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function VertexAttributePointerVBOOpenGLProcessor__clinit%()
    If (VertexAttributePointerVBOOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    VertexAttributePointerVBOOpenGLProcessor__sinit = 1
    ObjectThreedOpenGLProcessor__clinit()
    VertexAttributePointerVBOOpenGLProcessor__sv_instance = VertexAttributePointerVBOOpenGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function VertexAttributePointerVBOOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function VertexAttributePointerVBOOpenGLProcessor__s_getInstance_0%()
    VertexAttributePointerVBOOpenGLProcessor__clinit()
    Return VertexAttributePointerVBOOpenGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function VertexAttributePointerVBOOpenGLProcessor__init_0%(this%)
    ObjectThreedOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VertexAttributePointerVBOOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function VertexAttributePointerVBOOpenGLProcessor__new_0%()
    Local this%
    VertexAttributePointerVBOOpenGLProcessor__clinit()
    this = jnew(jcid_VertexAttributePointerVBOOpenGLProcessor, jsize_VertexAttributePointerVBOOpenGLProcessor)
    VertexAttributePointerVBOOpenGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VertexAttributePointerVBOOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_anyType%)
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

