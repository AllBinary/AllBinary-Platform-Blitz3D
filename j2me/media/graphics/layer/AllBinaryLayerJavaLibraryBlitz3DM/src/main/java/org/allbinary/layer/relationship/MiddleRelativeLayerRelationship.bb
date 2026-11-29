; jpackage org.allbinary.layer.relationship
; jclass MiddleRelativeLayerRelationship extends RelativeLayerRelationship
Global MiddleRelativeLayerRelationship__sinit% = 0
Function MiddleRelativeLayerRelationship__clinit%()
    If (MiddleRelativeLayerRelationship__sinit <> 0) Then
        Return 0
    EndIf
    MiddleRelativeLayerRelationship__sinit = 1
    RelativeLayerRelationship__clinit()
    Return 0
    Return 0
End Function
Function MiddleRelativeLayerRelationship__initFields%(this%)
    Return 0
    Return 0
End Function
Function MiddleRelativeLayerRelationship__init_1%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    RelativeLayerRelationship__init_3(this, l_layer, jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_getHalfWidth_0(l_layer), jm_getHalfHeight_0(l_layer)), jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MiddleRelativeLayerRelationship__initFields(this)
    Return 0
    Return 0
End Function
Function MiddleRelativeLayerRelationship__new_1%(p_layer%)
    Local this%
    MiddleRelativeLayerRelationship__clinit()
    this = jnew(jcid_MiddleRelativeLayerRelationship, jsize_MiddleRelativeLayerRelationship)
    MiddleRelativeLayerRelationship__init_1(this, p_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

