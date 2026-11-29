; jpackage org.allbinary.business.context.modules.storefront
; jclass StoreFrontView extends Object implements DomNodeInterface
; jfield StoreFrontView logUtil storeFrontInterface
Global StoreFrontView__sinit% = 0
Function StoreFrontView__clinit%()
    If (StoreFrontView__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontView__initFields%(this%)
    StoreFrontView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontView__init_1%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%, l_commonStrings%
    l_storeFrontInterface = p_storeFrontInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(StoreFrontView__uget_logUtil(this), jr_concat(jr_str(jls_a582c73243f5f30b), jm_getName_0(l_storeFrontInterface)), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    StoreFrontView__uset_storeFrontInterface(this, l_storeFrontInterface)
    Return 0
    Return 0
End Function
Function StoreFrontView__new_1%(p_storeFrontInterface%)
    Local this%
    StoreFrontView__clinit()
    this = jnew(jcid_StoreFrontView, jsize_StoreFrontView)
    StoreFrontView__init_1(this, p_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_storeFrontData%, l_node%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(StoreFrontView__uget_storeFrontInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontData = StoreFrontData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_CURRENTHOMEHOSTNAME(l_storeFrontData), jm_getCurrentHomeHostName_0(StoreFrontView__uget_storeFrontInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_CURRENTHOMEHOSTNAMEPATH(l_storeFrontData), jm_getCurrentHomeHostNamePath_0(StoreFrontView__uget_storeFrontInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_CURRENTHOSTNAME(l_storeFrontData), jm_getCurrentHostName_0(StoreFrontView__uget_storeFrontInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_CURRENTHOSTNAMEPATH(l_storeFrontData), jm_getCurrentHostNamePath_0(StoreFrontView__uget_storeFrontInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, BasketData__sget_NAME(), jm_getBasketName_0(StoreFrontView__uget_storeFrontInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, jgetf_NAME(l_storeFrontData), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_a582c73243f5f30b "Constructing: StoreFrontView for: "

