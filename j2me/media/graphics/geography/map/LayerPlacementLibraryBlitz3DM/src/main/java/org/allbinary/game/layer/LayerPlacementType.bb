; jpackage org.allbinary.game.layer
; jclass LayerPlacementType extends Object
; jfield LayerPlacementType type
Global LayerPlacementType__sinit% = 0
Function LayerPlacementType__clinit%()
    If (LayerPlacementType__sinit <> 0) Then
        Return 0
    EndIf
    LayerPlacementType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LayerPlacementType__initFields%(this%)
    Return 0
    Return 0
End Function
Function LayerPlacementType__init_1%(this%, p_type%)
    Local l_type%
    l_type = p_type
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerPlacementType__initFields(this)
    LayerPlacementType__uset_type(this, l_type)
    Return 0
    Return 0
End Function
Function LayerPlacementType__new_1%(p_type%)
    Local this%
    LayerPlacementType__clinit()
    this = jnew(jcid_LayerPlacementType, jsize_LayerPlacementType)
    LayerPlacementType__init_1(this, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerPlacementType__m_getType_0%(this%)
    Return LayerPlacementType__uget_type(this)
    Return 0
    Return 0
End Function
Function LayerPlacementType__m_setType_1__pI%(this%, p_type%)
    Local l_type%
    l_type = p_type
    LayerPlacementType__uset_type(this, l_type)
    Return 0
    Return 0
End Function

