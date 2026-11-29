; jpackage org.allbinary.graphics.opengles.shader
; jclass UniformLightPositionOpenGLProcessor extends OpenGLObject3dProcessor
Global UniformLightPositionOpenGLProcessor__sinit% = 0
Function UniformLightPositionOpenGLProcessor__clinit%()
    If (UniformLightPositionOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    UniformLightPositionOpenGLProcessor__sinit = 1
    OpenGLObject3dProcessor__clinit()
    Return 0
    Return 0
End Function
Function UniformLightPositionOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function UniformLightPositionOpenGLProcessor__init_2%(this%, p_shaderComposite%, p_handleIndex%)
    Local l_shaderComposite%, l_handleIndex%
    l_shaderComposite = p_shaderComposite
    l_handleIndex = p_handleIndex
    OpenGLObject3dProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniformLightPositionOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function UniformLightPositionOpenGLProcessor__new_2%(p_shaderComposite%, p_handleIndex%)
    Local this%
    UniformLightPositionOpenGLProcessor__clinit()
    this = jnew(jcid_UniformLightPositionOpenGLProcessor, jsize_UniformLightPositionOpenGLProcessor)
    UniformLightPositionOpenGLProcessor__init_2(this, p_shaderComposite, p_handleIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UniformLightPositionOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_unused%)
    Local l_gl%, l_unused%
    l_gl = p_gl
    l_unused = p_unused
    Return 0
    Return 0
End Function

