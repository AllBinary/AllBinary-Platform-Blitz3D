; jpackage org.allbinary.graphics.opengles.shader
; jclass PlatformShaderComposite extends ShaderComposite
Global PlatformShaderComposite__sinit% = 0
Function PlatformShaderComposite__clinit%()
    If (PlatformShaderComposite__sinit <> 0) Then
        Return 0
    EndIf
    PlatformShaderComposite__sinit = 1
    ShaderComposite__clinit()
    Return 0
    Return 0
End Function
Function PlatformShaderComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function PlatformShaderComposite__init_7%(this%, p_requiresOpenGLVersion%, p_shaderArray%, p_compositeShaderUpdater%, p_shaderInitializer%, p_modelViewProjection%, p_colorOpenGLProcessor%, p_vertexOpenGLProcessor%)
    Local l_requiresOpenGLVersion%, l_shaderArray%, l_compositeShaderUpdater%, l_shaderInitializer%
    Local l_modelViewProjection%, l_colorOpenGLProcessor%, l_vertexOpenGLProcessor%
    l_requiresOpenGLVersion = p_requiresOpenGLVersion
    l_shaderArray = p_shaderArray
    l_compositeShaderUpdater = p_compositeShaderUpdater
    l_shaderInitializer = p_shaderInitializer
    l_modelViewProjection = p_modelViewProjection
    l_colorOpenGLProcessor = p_colorOpenGLProcessor
    l_vertexOpenGLProcessor = p_vertexOpenGLProcessor
    ShaderComposite__init_8(this, l_requiresOpenGLVersion, l_shaderArray, l_compositeShaderUpdater, l_shaderInitializer, l_modelViewProjection, l_colorOpenGLProcessor, l_vertexOpenGLProcessor, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlatformShaderComposite__initFields(this)
    Return 0
    Return 0
End Function
Function PlatformShaderComposite__new_7%(p_requiresOpenGLVersion%, p_shaderArray%, p_compositeShaderUpdater%, p_shaderInitializer%, p_modelViewProjection%, p_colorOpenGLProcessor%, p_vertexOpenGLProcessor%)
    Local this%
    PlatformShaderComposite__clinit()
    this = jnew(jcid_PlatformShaderComposite, jsize_PlatformShaderComposite)
    PlatformShaderComposite__init_7(this, p_requiresOpenGLVersion, p_shaderArray, p_compositeShaderUpdater, p_shaderInitializer, p_modelViewProjection, p_colorOpenGLProcessor, p_vertexOpenGLProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

