; jpackage taghelpers
; jclass StoreTagWorkFlowHelperFactory extends Object implements TagHelperFactoryInterface
Global StoreTagWorkFlowHelperFactory__sinit% = 0
Global StoreTagWorkFlowHelperFactory__sv_CLASSNAME% = 0
Function StoreTagWorkFlowHelperFactory__sget_CLASSNAME%()
    StoreTagWorkFlowHelperFactory__clinit()
    Return StoreTagWorkFlowHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function StoreTagWorkFlowHelperFactory__sset_CLASSNAME%(v%)
    StoreTagWorkFlowHelperFactory__clinit()
    StoreTagWorkFlowHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global StoreTagWorkFlowHelperFactory__sv_FACTORYNAME% = 0
Function StoreTagWorkFlowHelperFactory__sget_FACTORYNAME%()
    StoreTagWorkFlowHelperFactory__clinit()
    Return StoreTagWorkFlowHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function StoreTagWorkFlowHelperFactory__sset_FACTORYNAME%(v%)
    StoreTagWorkFlowHelperFactory__clinit()
    StoreTagWorkFlowHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function StoreTagWorkFlowHelperFactory__clinit%()
    If (StoreTagWorkFlowHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreTagWorkFlowHelperFactory__sinit = 1
    Object__clinit()
    StoreTagWorkFlowHelperFactory__sv_CLASSNAME = jr_str(jls_14f1db6e198cb790)
    StoreTagWorkFlowHelperFactory__sv_FACTORYNAME = jr_str(jls_ec15fe5645d9337f)
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreTagWorkFlowHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowHelperFactory__new_0%()
    Local this%
    StoreTagWorkFlowHelperFactory__clinit()
    this = jnew(jcid_StoreTagWorkFlowHelperFactory, jsize_StoreTagWorkFlowHelperFactory)
    StoreTagWorkFlowHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreTagWorkFlowHelperFactory__m_getInstance_2__pOO%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(StoreTagWorkFlowHelperFactory__uget_FACTORYNAME(this), StoreTagWorkFlowHelperFactory__uget_CLASSNAME(this), l_propertiesHashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_14f1db6e198cb790 "taghelpers.StoreTagWorkFlowHelper"
; jstr jls_ec15fe5645d9337f "taghelpers.StoreTagWorkFlowHelperFactory"

