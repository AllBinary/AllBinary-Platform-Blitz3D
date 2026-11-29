; jpackage org.allbinary.graphics.opengles.shader
; jclass UniformLightColorOpenGLProcessor extends OpenGLObject3dProcessor
Global UniformLightColorOpenGLProcessor__sinit% = 0
Function UniformLightColorOpenGLProcessor__clinit%()
    If (UniformLightColorOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    UniformLightColorOpenGLProcessor__sinit = 1
    OpenGLObject3dProcessor__clinit()
    Return 0
    Return 0
End Function
Function UniformLightColorOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function UniformLightColorOpenGLProcessor__init_2%(this%, p_shaderComposite%, p_handleIndex%)
    Local l_shaderComposite%, l_handleIndex%
    l_shaderComposite = p_shaderComposite
    l_handleIndex = p_handleIndex
    OpenGLObject3dProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniformLightColorOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function UniformLightColorOpenGLProcessor__new_2%(p_shaderComposite%, p_handleIndex%)
    Local this%
    UniformLightColorOpenGLProcessor__clinit()
    this = jnew(jcid_UniformLightColorOpenGLProcessor, jsize_UniformLightColorOpenGLProcessor)
    UniformLightColorOpenGLProcessor__init_2(this, p_shaderComposite, p_handleIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UniformLightColorOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_unused%)
    Local l_gl%, l_unused%
    l_gl = p_gl
    l_unused = p_unused
    Return 0
    Return 0
End Function

