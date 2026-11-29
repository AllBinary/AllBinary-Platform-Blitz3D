; jpackage org.allbinary.graphics.opengles.shader
; jclass CompositeShaderUpdater extends ShaderUpdater
; jfield CompositeShaderUpdater commonSeps shaderStrings uniformBlockHandleArray uniformBlockArray uniformHandleArray uniformArray attributeHandleArray attributeArray
Global CompositeShaderUpdater__sinit% = 0
Global CompositeShaderUpdater__sv_instanceC% = 0
Function CompositeShaderUpdater__sget_instanceC%()
    CompositeShaderUpdater__clinit()
    Return CompositeShaderUpdater__sv_instanceC
    Return 0
End Function
Function CompositeShaderUpdater__sset_instanceC%(v%)
    CompositeShaderUpdater__clinit()
    CompositeShaderUpdater__sv_instanceC = v
    Return v
    Return 0
End Function
Function CompositeShaderUpdater__clinit%()
    If (CompositeShaderUpdater__sinit <> 0) Then
        Return 0
    EndIf
    CompositeShaderUpdater__sinit = 1
    ShaderUpdater__clinit()
    CompositeShaderUpdater__sv_instanceC = CompositeShaderUpdater__new_4(jm_getArrayInstance_0(StringUtil__s_getInstance_0()), jm_getArrayInstance_0(StringUtil__s_getInstance_0()), jm_getArrayInstance_0(StringUtil__s_getInstance_0()), jgetf_NULL_INT_ARRAY(NullUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function CompositeShaderUpdater__initFields%(this%)
    CompositeShaderUpdater__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompositeShaderUpdater__uset_shaderStrings(this, ShaderStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompositeShaderUpdater__s_getInstance_0%()
    CompositeShaderUpdater__clinit()
    Return CompositeShaderUpdater__sget_instanceC()
    Return 0
    Return 0
End Function
Function CompositeShaderUpdater__init_4%(this%, p_uniformBlockArray%, p_uniformArray%, p_attributeArray%, p_attributeHandleArray%)
    Local l_uniformBlockArray%, l_uniformArray%, l_attributeArray%, l_attributeHandleArray%
    l_uniformBlockArray = p_uniformBlockArray
    l_uniformArray = p_uniformArray
    l_attributeArray = p_attributeArray
    l_attributeHandleArray = p_attributeHandleArray
    ShaderUpdater__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompositeShaderUpdater__initFields(this)
    CompositeShaderUpdater__uset_uniformBlockArray(this, l_uniformBlockArray)
    CompositeShaderUpdater__uset_uniformBlockHandleArray(this, jr_newArray(jr_alen(CompositeShaderUpdater__uget_uniformBlockArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompositeShaderUpdater__uset_uniformArray(this, l_uniformArray)
    CompositeShaderUpdater__uset_uniformHandleArray(this, jr_newArray(jr_alen(CompositeShaderUpdater__uget_uniformArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompositeShaderUpdater__uset_attributeArray(this, l_attributeArray)
    CompositeShaderUpdater__uset_attributeHandleArray(this, l_attributeHandleArray)
    Return 0
    Return 0
End Function
Function CompositeShaderUpdater__new_4%(p_uniformBlockArray%, p_uniformArray%, p_attributeArray%, p_attributeHandleArray%)
    Local this%
    CompositeShaderUpdater__clinit()
    this = jnew(jcid_CompositeShaderUpdater, jsize_CompositeShaderUpdater)
    CompositeShaderUpdater__init_4(this, p_uniformBlockArray, p_uniformArray, p_attributeArray, p_attributeHandleArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompositeShaderUpdater__m_onSurfaceCreated_3__pOOI%(this%, p_gl%, p_eglConfig%, p_programHandle%)
    Local l_gl%, l_eglConfig%, l_programHandle%
    l_gl = p_gl
    l_eglConfig = p_eglConfig
    l_programHandle = p_programHandle
    Return 0
    Return 0
End Function
Function CompositeShaderUpdater__m_onSurfaceDestroyed_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function

