; jpackage org.allbinary.game.layer.resources
; jclass OnDemandResourcesFactory extends Object
Global OnDemandResourcesFactory__sinit% = 0
Function OnDemandResourcesFactory__clinit%()
    If (OnDemandResourcesFactory__sinit <> 0) Then
        Return 0
    EndIf
    OnDemandResourcesFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OnDemandResourcesFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OnDemandResourcesFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OnDemandResourcesFactory__initFields(this)
    Return 0
End Function
Function OnDemandResourcesFactory__new_0%()
    Local this%
    OnDemandResourcesFactory__clinit()
    this = jnew(jcid_OnDemandResourcesFactory, jsize_OnDemandResourcesFactory)
    OnDemandResourcesFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OnDemandResourcesFactory__m_size_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function OnDemandResourcesFactory__m_remove_1__pI%(this%, p_layerId%)
    Local l_layerId%
    l_layerId = p_layerId
    Return OnDemandResources__sget_NULL_ON_DEMAND_RESOURCES()
    Return 0
    Return 0
End Function

