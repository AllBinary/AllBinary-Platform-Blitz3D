; jpackage org.allbinary.game.layer.unit
; jclass UnitItemArrayFactory extends Object implements ItemArraySingletonFactoryInterface
; jfield UnitItemArrayFactory commonSeps basicColor resources
Global UnitItemArrayFactory__sinit% = 0
Global UnitItemArrayFactory__sv_ITEMS% = 0
Function UnitItemArrayFactory__sget_ITEMS%()
    UnitItemArrayFactory__clinit()
    Return UnitItemArrayFactory__sv_ITEMS
    Return 0
End Function
Function UnitItemArrayFactory__sset_ITEMS%(v%)
    UnitItemArrayFactory__clinit()
    UnitItemArrayFactory__sv_ITEMS = v
    Return v
    Return 0
End Function
Function UnitItemArrayFactory__clinit%()
    If (UnitItemArrayFactory__sinit <> 0) Then
        Return 0
    EndIf
    UnitItemArrayFactory__sinit = 1
    Object__clinit()
    UnitItemArrayFactory__sv_ITEMS = jgetf_CUSTOM_ITEM_ARRAY(CustomItemUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function UnitItemArrayFactory__initFields%(this%)
    UnitItemArrayFactory__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitItemArrayFactory__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitItemArrayFactory__init_1%(this%, p_resources%)
    Local l_resources%
    l_resources = p_resources
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitItemArrayFactory__initFields(this)
    UnitItemArrayFactory__uset_resources(this, l_resources)
    Return 0
    Return 0
End Function
Function UnitItemArrayFactory__new_1%(p_resources%)
    Local this%
    UnitItemArrayFactory__clinit()
    this = jnew(jcid_UnitItemArrayFactory, jsize_UnitItemArrayFactory)
    UnitItemArrayFactory__init_1(this, p_resources)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UnitItemArrayFactory__m_createFlagItem_2__pOO%(this%, p_flagResources%, p_layerInterfaceFactoryInterface%)
    Local l_flagResources%, l_layerInterfaceFactoryInterface%, l_name%, l_index%
    l_flagResources = p_flagResources
    l_layerInterfaceFactoryInterface = p_layerInterfaceFactoryInterface
    l_name = jgetf_NAME(l_flagResources)
    l_index = jm_indexOf_1__hS(l_name, jgetf_SPACE(UnitItemArrayFactory__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index >= 0) Then
        l_name = jm_substring_1__hI(l_name, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_createNamedFlagItem_3__hOSO__xFlagGameResources_String_LayerInterfaceFactoryInterface(this, l_flagResources, l_name, l_layerInterfaceFactoryInterface)
    Return 0
    Return 0
End Function
Function UnitItemArrayFactory__m_createNamedFlagItem_3__pOSO%(this%, p_flagResources%, p_name%, p_layerInterfaceFactoryInterface%)
    Local l_flagResources%, l_name%, l_layerInterfaceFactoryInterface%, l_IMAGE_CACHE%, l_image%
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, l_item%
    l_flagResources = p_flagResources
    l_name = p_name
    l_layerInterfaceFactoryInterface = p_layerInterfaceFactoryInterface
    l_IMAGE_CACHE = GameFeatureImageCacheFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = jm_getWithKey_1__hS(l_IMAGE_CACHE, jgetf_RESOURCE_ICON(l_flagResources))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = l_name
    jt_2 = l_image
    jt_3 = LcduiImageItem__sget_LAYOUT_DEFAULT()
    jt_4 = jgetf_NAME(l_flagResources)
    jt_5 = UnitItemArrayFactory__uget_basicColor(this)
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, RTSLayerTextAnimation__new_2(jgetf_DRAGGABLE(RTSGameStrings__s_getInstance_0()), l_image))
    l_item = LayerInterfaceFactoryImageItem__new_7(jt_1, jt_2, jt_3, jt_4, jt_5, jt_0, l_layerInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_item
    Return 0
    Return 0
End Function
Function UnitItemArrayFactory__m_getItems_0%(this%)
    Return UnitItemArrayFactory__sget_ITEMS()
    Return 0
    Return 0
End Function
Function UnitItemArrayFactory__m_getResources_0%(this%)
    Return UnitItemArrayFactory__uget_resources(this)
    Return 0
    Return 0
End Function
Function UnitItemArrayFactory__m_indexOf_1__pO%(this%, p_basicGameResources%)
    Local l_basicGameResources%, l_index%, jfirst_N79033%
    l_basicGameResources = p_basicGameResources
    l_index = (jr_alen(UnitItemArrayFactory__uget_resources(this)) - 1)
    jfirst_N79033 = 1
    Repeat
        If (Not jfirst_N79033) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N79033 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (jr_aget(UnitItemArrayFactory__uget_resources(this), l_index) = l_basicGameResources) Then
            Return l_index
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function

