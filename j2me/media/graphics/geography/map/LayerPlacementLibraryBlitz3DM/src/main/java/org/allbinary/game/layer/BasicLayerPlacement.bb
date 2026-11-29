; jpackage org.allbinary.game.layer
; jclass BasicLayerPlacement extends Object
; jfield BasicLayerPlacement layerType width height
Global BasicLayerPlacement__sinit% = 0
Function BasicLayerPlacement__clinit%()
    If (BasicLayerPlacement__sinit <> 0) Then
        Return 0
    EndIf
    BasicLayerPlacement__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicLayerPlacement__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicLayerPlacement__init_3%(this%, p_layerType%, p_width%, p_height%)
    Local l_layerType%, l_width%, l_height%
    l_layerType = p_layerType
    l_width = p_width
    l_height = p_height
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicLayerPlacement__initFields(this)
    BasicLayerPlacement__uset_layerType(this, l_layerType)
    BasicLayerPlacement__uset_width(this, l_width)
    BasicLayerPlacement__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function BasicLayerPlacement__new_3%(p_layerType%, p_width%, p_height%)
    Local this%
    BasicLayerPlacement__clinit()
    this = jnew(jcid_BasicLayerPlacement, jsize_BasicLayerPlacement)
    BasicLayerPlacement__init_3(this, p_layerType, p_width, p_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicLayerPlacement__m_getWidth_0%(this%)
    Return BasicLayerPlacement__uget_width(this)
    Return 0
    Return 0
End Function
Function BasicLayerPlacement__m_getHeight_0%(this%)
    Return BasicLayerPlacement__uget_height(this)
    Return 0
    Return 0
End Function
Function BasicLayerPlacement__m_getLayerType_0%(this%)
    Return BasicLayerPlacement__uget_layerType(this)
    Return 0
    Return 0
End Function
Function BasicLayerPlacement__m_setLayerType_1__pO%(this%, p_layerType%)
    Local l_layerType%
    l_layerType = p_layerType
    BasicLayerPlacement__uset_layerType(this, l_layerType)
    Return 0
    Return 0
End Function

