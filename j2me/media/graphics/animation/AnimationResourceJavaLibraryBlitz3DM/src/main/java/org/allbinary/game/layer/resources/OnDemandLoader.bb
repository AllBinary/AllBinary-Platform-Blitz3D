; jpackage org.allbinary.game.layer.resources
; jclass OnDemandLoader extends Object
; jfield OnDemandLoader onDemandResourcesFactory gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory resourceAnimationInterfaceFactoryInterfaceFactory
Global OnDemandLoader__sinit% = 0
Function OnDemandLoader__clinit%()
    If (OnDemandLoader__sinit <> 0) Then
        Return 0
    EndIf
    OnDemandLoader__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OnDemandLoader__initFields%(this%)
    Return 0
    Return 0
End Function
Function OnDemandLoader__init_3%(this%, p_onDemandResourcesFactory%, p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory%, p_resourceAnimationInterfaceFactoryInterfaceFactory%)
    Local l_onDemandResourcesFactory%, l_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory%
    Local l_resourceAnimationInterfaceFactoryInterfaceFactory%
    l_onDemandResourcesFactory = p_onDemandResourcesFactory
    l_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory = p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory
    l_resourceAnimationInterfaceFactoryInterfaceFactory = p_resourceAnimationInterfaceFactoryInterfaceFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OnDemandLoader__initFields(this)
    OnDemandLoader__uset_onDemandResourcesFactory(this, l_onDemandResourcesFactory)
    OnDemandLoader__uset_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory(this, l_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory)
    OnDemandLoader__uset_resourceAnimationInterfaceFactoryInterfaceFactory(this, l_resourceAnimationInterfaceFactoryInterfaceFactory)
    Return 0
    Return 0
End Function
Function OnDemandLoader__new_3%(p_onDemandResourcesFactory%, p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory%, p_resourceAnimationInterfaceFactoryInterfaceFactory%)
    Local this%
    OnDemandLoader__clinit()
    this = jnew(jcid_OnDemandLoader, jsize_OnDemandLoader)
    OnDemandLoader__init_3(this, p_onDemandResourcesFactory, p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory, p_resourceAnimationInterfaceFactoryInterfaceFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OnDemandLoader__m_init_3__pOIS__xImageCache_int_String%(this%, p_imageCache%, p_level%, p_loadingString%)
    Local l_imageCache%, l_level%, l_loadingString%, l_resourceLoadingLevelFactory%, l_layerPlacementInterfaceBasicArrayListFactoryInterface%
    l_imageCache = p_imageCache
    l_level = p_level
    l_loadingString = p_loadingString
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_LOAD_ALL(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        If (jm_isInitialized_0(OnDemandLoader__uget_resourceAnimationInterfaceFactoryInterfaceFactory(this)) <> 0) Then
            Return 0
        EndIf
        jm_initAll_2__hOS__xImageCache_String(this, l_imageCache, l_loadingString)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_level <> jm_getLevel_0(jgetf_LOAD_ALL(l_resourceLoadingLevelFactory))) Then
        l_layerPlacementInterfaceBasicArrayListFactoryInterface = jm_getInstance_1__hI(OnDemandLoader__uget_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory(this), l_level)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_initLevel_4__hOOIS__xLayerPlacementInterfaceBasicArrayListFactoryInterface_ImageCache_int_String(this, l_layerPlacementInterfaceBasicArrayListFactoryInterface, l_imageCache, l_level, l_loadingString)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OnDemandLoader__m_initAll_2__pOS__xImageCache_String%(this%, p_imageCache%, p_loadingString%)
    Local l_imageCache%, l_loadingString%, l_index%, l_portion%, l_onDemandResources%, l_onDemandIndex%
    Local jfirst_N67639%
    l_imageCache = p_imageCache
    l_loadingString = p_loadingString
    l_index = 0
    l_portion = 120
    l_onDemandResources = 0
    l_onDemandIndex = jm_size_0(OnDemandLoader__uget_onDemandResourcesFactory(this))
    jfirst_N67639 = 1
    Repeat
        jfirst_N67639 = 0
        l_onDemandIndex = l_onDemandIndex - 1
        If (Not (l_onDemandIndex >= 0)) Then
            Exit
        EndIf
        l_onDemandResources = jm_remove_1__hI(OnDemandLoader__uget_onDemandResourcesFactory(this), l_onDemandIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_onDemandResources <> OnDemandResources__sget_NULL_ON_DEMAND_RESOURCES()) Then
            l_index = jm_initAt_5__hOOISI(l_onDemandResources, l_imageCache, OnDemandLoader__uget_resourceAnimationInterfaceFactoryInterfaceFactory(this), l_portion, l_loadingString, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OnDemandLoader__m_initLevel_4__pOOIS__xLayerPlacementInterfaceBasicArrayListFactoryInterface_ImageCache_int_String%(this%, p_layerPlacementInterfaceBasicArrayListFactoryInterface%, p_imageCache%, p_level%, p_loadingString%)
    Local l_layerPlacementInterfaceBasicArrayListFactoryInterface%, l_imageCache%, l_level%
    Local l_loadingString%, l_commonStrings%, l_portion%, l_index%, l_onDemandArray%, l_onDemandResources%
    Local l_onDemandIndex%, jfirst_N68263%
    l_layerPlacementInterfaceBasicArrayListFactoryInterface = p_layerPlacementInterfaceBasicArrayListFactoryInterface
    l_imageCache = p_imageCache
    l_level = p_level
    l_loadingString = p_loadingString
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_portion = 120
    l_index = 0
    l_onDemandArray = jm_getOnDemandResources_0(l_layerPlacementInterfaceBasicArrayListFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_START(l_commonStrings)), jr_alen(l_onDemandArray))), this, jr_str(jls_48e74cfea5aefb58))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_onDemandResources = 0
    l_onDemandIndex = jr_alen(l_onDemandArray)
    jfirst_N68263 = 1
    Repeat
        jfirst_N68263 = 0
        l_onDemandIndex = l_onDemandIndex - 1
        If (Not (l_onDemandIndex >= 0)) Then
            Exit
        EndIf
        l_onDemandResources = jm_remove_1__hI(OnDemandLoader__uget_onDemandResourcesFactory(this), jr_aget(l_onDemandArray, l_onDemandIndex))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_onDemandResources <> OnDemandResources__sget_NULL_ON_DEMAND_RESOURCES()) Then
            l_index = jm_initAt_5__hOOISI(l_onDemandResources, l_imageCache, OnDemandLoader__uget_resourceAnimationInterfaceFactoryInterfaceFactory(this), l_portion, l_loadingString, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_48e74cfea5aefb58 "initLevel"

