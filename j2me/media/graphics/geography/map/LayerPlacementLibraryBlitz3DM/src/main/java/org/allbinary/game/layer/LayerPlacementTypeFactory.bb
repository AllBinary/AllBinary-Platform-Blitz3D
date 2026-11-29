; jpackage org.allbinary.game.layer
; jclass LayerPlacementTypeFactory extends Object
; jfield LayerPlacementTypeFactory MAP LEFT DOWN UP RIGHT
Global LayerPlacementTypeFactory__sinit% = 0
Global LayerPlacementTypeFactory__sv_instance% = 0
Function LayerPlacementTypeFactory__sget_instance%()
    LayerPlacementTypeFactory__clinit()
    Return LayerPlacementTypeFactory__sv_instance
    Return 0
End Function
Function LayerPlacementTypeFactory__sset_instance%(v%)
    LayerPlacementTypeFactory__clinit()
    LayerPlacementTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LayerPlacementTypeFactory__clinit%()
    If (LayerPlacementTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    LayerPlacementTypeFactory__sinit = 1
    Object__clinit()
    LayerPlacementTypeFactory__sv_instance = LayerPlacementTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function LayerPlacementTypeFactory__initFields%(this%)
    LayerPlacementTypeFactory__uset_MAP(this, LayerPlacementType__new_1(Integer__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerPlacementTypeFactory__uset_LEFT(this, LayerPlacementType__new_1(jm_getValue_0(jgetf_LEFT(DirectionFactory__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerPlacementTypeFactory__uset_DOWN(this, LayerPlacementType__new_1(jm_getValue_0(jgetf_DOWN(DirectionFactory__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerPlacementTypeFactory__uset_UP(this, LayerPlacementType__new_1(jm_getValue_0(jgetf_UP(DirectionFactory__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerPlacementTypeFactory__uset_RIGHT(this, LayerPlacementType__new_1(jm_getValue_0(jgetf_RIGHT(DirectionFactory__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerPlacementTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerPlacementTypeFactory__initFields(this)
    Return 0
End Function
Function LayerPlacementTypeFactory__new_0%()
    Local this%
    LayerPlacementTypeFactory__clinit()
    this = jnew(jcid_LayerPlacementTypeFactory, jsize_LayerPlacementTypeFactory)
    LayerPlacementTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerPlacementTypeFactory__s_getInstance_0%()
    LayerPlacementTypeFactory__clinit()
    Return LayerPlacementTypeFactory__sget_instance()
    Return 0
    Return 0
End Function

