; jpackage org.allbinary.graphics.opengles.shader
; jclass SimpleCompositeShaderUpdater extends CompositeShaderUpdater
Global SimpleCompositeShaderUpdater__sinit% = 0
Function SimpleCompositeShaderUpdater__clinit%()
    If (SimpleCompositeShaderUpdater__sinit <> 0) Then
        Return 0
    EndIf
    SimpleCompositeShaderUpdater__sinit = 1
    CompositeShaderUpdater__clinit()
    Return 0
    Return 0
End Function
Function SimpleCompositeShaderUpdater__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimpleCompositeShaderUpdater__init_4%(this%, p_uniformBlockArray%, p_uniformArray%, p_attributeArray%, p_attributeHandleArray%)
    Local l_uniformBlockArray%, l_uniformArray%, l_attributeArray%, l_attributeHandleArray%
    l_uniformBlockArray = p_uniformBlockArray
    l_uniformArray = p_uniformArray
    l_attributeArray = p_attributeArray
    l_attributeHandleArray = p_attributeHandleArray
    CompositeShaderUpdater__init_4(this, l_uniformBlockArray, l_uniformArray, l_attributeArray, l_attributeHandleArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleCompositeShaderUpdater__initFields(this)
    Return 0
    Return 0
End Function
Function SimpleCompositeShaderUpdater__new_4%(p_uniformBlockArray%, p_uniformArray%, p_attributeArray%, p_attributeHandleArray%)
    Local this%
    SimpleCompositeShaderUpdater__clinit()
    this = jnew(jcid_SimpleCompositeShaderUpdater, jsize_SimpleCompositeShaderUpdater)
    SimpleCompositeShaderUpdater__init_4(this, p_uniformBlockArray, p_uniformArray, p_attributeArray, p_attributeHandleArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

