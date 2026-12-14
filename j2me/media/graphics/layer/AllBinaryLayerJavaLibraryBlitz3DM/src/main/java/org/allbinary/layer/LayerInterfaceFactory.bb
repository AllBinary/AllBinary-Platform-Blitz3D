; jpackage org.allbinary.layer
; jclass LayerInterfaceFactory extends Object
; jfield LayerInterfaceFactory logUtil list HASHTABLE_LABEL
Global LayerInterfaceFactory__sinit% = 0
Global LayerInterfaceFactory__sv_SINGLETON% = 0
Function LayerInterfaceFactory__sget_SINGLETON%()
    LayerInterfaceFactory__clinit()
    Return LayerInterfaceFactory__sv_SINGLETON
    Return 0
End Function
Function LayerInterfaceFactory__sset_SINGLETON%(v%)
    LayerInterfaceFactory__clinit()
    LayerInterfaceFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function LayerInterfaceFactory__clinit%()
    If (LayerInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    LayerInterfaceFactory__sinit = 1
    Object__clinit()
    LayerInterfaceFactory__sv_SINGLETON = LayerInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function LayerInterfaceFactory__initFields%(this%)
    LayerInterfaceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerInterfaceFactory__uset_list(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerInterfaceFactory__uset_HASHTABLE_LABEL(this, jr_str(jls_80a2679b360f7c2b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerInterfaceFactory__initFields(this)
    Return 0
End Function
Function LayerInterfaceFactory__new_0%()
    Local this%
    LayerInterfaceFactory__clinit()
    this = jnew(jcid_LayerInterfaceFactory, jsize_LayerInterfaceFactory)
    LayerInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerInterfaceFactory__s_getInstance_0%()
    LayerInterfaceFactory__clinit()
    Return LayerInterfaceFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function LayerInterfaceFactory__m_init_0%(this%)
    LayerInterfaceFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerInterfaceFactory__m_getNexInstance_4__pOIII%(this%, p_hashtable%, p_x%, p_y%, p_z%)
    Local l_hashtable%, l_x%, l_y%, l_z%, l_commonStrings%, l_typeInteger%, l_layerInterfaceFactoryInterface%
    l_hashtable = p_hashtable
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(LayerInterfaceFactory__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), LayerInterfaceFactory__uget_HASHTABLE_LABEL(this)), jm_toString_1__hO__xABHashtable(StringUtil__s_getInstance_0(), l_hashtable))), this, jgetf_GET_INSTANCE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_typeInteger = jm_get_1__hO__xAny(l_hashtable, Layer__sget_ID())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerInterfaceFactoryInterface = jr_aget(jgetf_objectArray(LayerInterfaceFactory__uget_list(this)), (jm_intValue_0(l_typeInteger) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getNextInstance_4__hOIII__xABHashtable_int_int_int(l_layerInterfaceFactoryInterface, l_hashtable, l_x, l_y, l_z)
    Return 0
    Return 0
End Function
Function LayerInterfaceFactory__m_add_1__pO%(this%, p_layerInterfaceFactoryInterface%)
    Local l_layerInterfaceFactoryInterface%
    l_layerInterfaceFactoryInterface = p_layerInterfaceFactoryInterface
    jm_add_1__hO__xLayerInterfaceFactoryInterface(LayerInterfaceFactory__uget_list(this), l_layerInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_80a2679b360f7c2b "Hashtable: "

