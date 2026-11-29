; jpackage org.allbinary.graphics.opengles.shader
; jclass UniformTextureOpenGLProcessor extends OpenGLObject3dProcessor
Global UniformTextureOpenGLProcessor__sinit% = 0
Function UniformTextureOpenGLProcessor__clinit%()
    If (UniformTextureOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    UniformTextureOpenGLProcessor__sinit = 1
    OpenGLObject3dProcessor__clinit()
    Return 0
    Return 0
End Function
Function UniformTextureOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function UniformTextureOpenGLProcessor__init_2%(this%, p_shaderComposite%, p_handleIndex%)
    Local l_shaderComposite%, l_handleIndex%
    l_shaderComposite = p_shaderComposite
    l_handleIndex = p_handleIndex
    OpenGLObject3dProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniformTextureOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function UniformTextureOpenGLProcessor__new_2%(p_shaderComposite%, p_handleIndex%)
    Local this%
    UniformTextureOpenGLProcessor__clinit()
    this = jnew(jcid_UniformTextureOpenGLProcessor, jsize_UniformTextureOpenGLProcessor)
    UniformTextureOpenGLProcessor__init_2(this, p_shaderComposite, p_handleIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UniformTextureOpenGLProcessor__m_process_3__pOOI%(this%, p_gl%, p_unused%, p_index%)
    Local l_gl%, l_unused%, l_index%
    l_gl = p_gl
    l_unused = p_unused
    l_index = p_index
    Return 0
    Return 0
End Function

