; jpackage org.allbinary.game.layer.resources
; jclass OnDemandResources extends Object
; jfield OnDemandResources logUtil
Global OnDemandResources__sinit% = 0
Global OnDemandResources__sv_NULL_ON_DEMAND_RESOURCES% = 0
Function OnDemandResources__sget_NULL_ON_DEMAND_RESOURCES%()
    OnDemandResources__clinit()
    Return OnDemandResources__sv_NULL_ON_DEMAND_RESOURCES
    Return 0
End Function
Function OnDemandResources__sset_NULL_ON_DEMAND_RESOURCES%(v%)
    OnDemandResources__clinit()
    OnDemandResources__sv_NULL_ON_DEMAND_RESOURCES = v
    Return v
    Return 0
End Function
Function OnDemandResources__clinit%()
    If (OnDemandResources__sinit <> 0) Then
        Return 0
    EndIf
    OnDemandResources__sinit = 1
    Object__clinit()
    OnDemandResources__sv_NULL_ON_DEMAND_RESOURCES = OnDemandResources__new_0()
    Return 0
    Return 0
End Function
Function OnDemandResources__initFields%(this%)
    OnDemandResources__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OnDemandResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OnDemandResources__initFields(this)
    Return 0
    Return 0
End Function
Function OnDemandResources__new_0%()
    Local this%
    OnDemandResources__clinit()
    this = jnew(jcid_OnDemandResources, jsize_OnDemandResources)
    OnDemandResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OnDemandResources__m_waitFor_0%(this%)
    Return 0
    Return 0
End Function
Function OnDemandResources__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function OnDemandResources__m_initAt_5__pOOISI%(this%, p_imageCache%, p_resourceAnimationInterfaceFactoryInterfaceFactory%, p_portion%, p_loadingString%, p_index%)
    Local l_imageCache%, l_resourceAnimationInterfaceFactoryInterfaceFactory%, l_portion%, l_loadingString%
    Local l_index%
    l_imageCache = p_imageCache
    l_resourceAnimationInterfaceFactoryInterfaceFactory = p_resourceAnimationInterfaceFactoryInterfaceFactory
    l_portion = p_portion
    l_loadingString = p_loadingString
    l_index = p_index
    Return 0
    Return 0
    Return 0
End Function

