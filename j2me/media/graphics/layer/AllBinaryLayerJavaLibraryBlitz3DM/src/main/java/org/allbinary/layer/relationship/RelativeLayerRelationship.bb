; jpackage org.allbinary.layer.relationship
; jclass RelativeLayerRelationship extends RelativeRelationship
; jfield RelativeLayerRelationship layer
Global RelativeLayerRelationship__sinit% = 0
Function RelativeLayerRelationship__clinit%()
    If (RelativeLayerRelationship__sinit <> 0) Then
        Return 0
    EndIf
    RelativeLayerRelationship__sinit = 1
    RelativeRelationship__clinit()
    Return 0
    Return 0
End Function
Function RelativeLayerRelationship__initFields%(this%)
    RelativeLayerRelationship__uset_layer(this, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RelativeLayerRelationship__init_3%(this%, p_layer%, p_point%, p_typesAllowedList%)
    Local l_layer%, l_point%, l_typesAllowedList%
    l_layer = p_layer
    l_point = p_point
    l_typesAllowedList = p_typesAllowedList
    RelativeRelationship__init_2(this, l_point, l_typesAllowedList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RelativeLayerRelationship__initFields(this)
    RelativeLayerRelationship__uset_layer(this, l_layer)
    Return 0
    Return 0
End Function
Function RelativeLayerRelationship__new_3%(p_layer%, p_point%, p_typesAllowedList%)
    Local this%
    RelativeLayerRelationship__clinit()
    this = jnew(jcid_RelativeLayerRelationship, jsize_RelativeLayerRelationship)
    RelativeLayerRelationship__init_3(this, p_layer, p_point, p_typesAllowedList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RelativeLayerRelationship__m_getX_0%(this%)
    Return (jm_getXP_0(RelativeLayerRelationship__uget_layer(this)) + RelativeRelationship__m_getX_0(this))
    Return 0
    Return 0
End Function
Function RelativeLayerRelationship__m_getY_0%(this%)
    Return (jm_getYP_0(RelativeLayerRelationship__uget_layer(this)) + RelativeRelationship__m_getY_0(this))
    Return 0
    Return 0
End Function
Function RelativeLayerRelationship__m_getZ_0%(this%)
    Return (jm_getZP_0(RelativeLayerRelationship__uget_layer(this)) + RelativeRelationship__m_getZ_0(this))
    Return 0
    Return 0
End Function

