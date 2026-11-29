; jpackage org.allbinary.graphics.opengles.shader
; jclass UniformCameraPositionOpenGLProcessor extends OpenGLObject3dProcessor
Global UniformCameraPositionOpenGLProcessor__sinit% = 0
Function UniformCameraPositionOpenGLProcessor__clinit%()
    If (UniformCameraPositionOpenGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    UniformCameraPositionOpenGLProcessor__sinit = 1
    OpenGLObject3dProcessor__clinit()
    Return 0
    Return 0
End Function
Function UniformCameraPositionOpenGLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function UniformCameraPositionOpenGLProcessor__init_2%(this%, p_shaderComposite%, p_handleIndex%)
    Local l_shaderComposite%, l_handleIndex%
    l_shaderComposite = p_shaderComposite
    l_handleIndex = p_handleIndex
    OpenGLObject3dProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniformCameraPositionOpenGLProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function UniformCameraPositionOpenGLProcessor__new_2%(p_shaderComposite%, p_handleIndex%)
    Local this%
    UniformCameraPositionOpenGLProcessor__clinit()
    this = jnew(jcid_UniformCameraPositionOpenGLProcessor, jsize_UniformCameraPositionOpenGLProcessor)
    UniformCameraPositionOpenGLProcessor__init_2(this, p_shaderComposite, p_handleIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UniformCameraPositionOpenGLProcessor__m_process_2__pOO%(this%, p_gl%, p_anyType%)
    Local l_gl%, l_anyType%
    l_gl = p_gl
    l_anyType = p_anyType
    Return 0
    Return 0
End Function

