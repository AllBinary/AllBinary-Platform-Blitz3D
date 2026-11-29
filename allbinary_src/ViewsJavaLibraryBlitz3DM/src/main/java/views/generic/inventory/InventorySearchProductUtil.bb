; jpackage views.generic.inventory
; jclass InventorySearchProductUtil extends Object
; jfield InventorySearchProductUtil logUtil commonStrings ITEM_NOT_FOUND
Global InventorySearchProductUtil__sinit% = 0
Global InventorySearchProductUtil__sv_instance% = 0
Function InventorySearchProductUtil__sget_instance%()
    InventorySearchProductUtil__clinit()
    Return InventorySearchProductUtil__sv_instance
    Return 0
End Function
Function InventorySearchProductUtil__sset_instance%(v%)
    InventorySearchProductUtil__clinit()
    InventorySearchProductUtil__sv_instance = v
    Return v
    Return 0
End Function
Function InventorySearchProductUtil__clinit%()
    If (InventorySearchProductUtil__sinit <> 0) Then
        Return 0
    EndIf
    InventorySearchProductUtil__sinit = 1
    Object__clinit()
    InventorySearchProductUtil__sv_instance = InventorySearchProductUtil__new_0()
    Return 0
    Return 0
End Function
Function InventorySearchProductUtil__initFields%(this%)
    InventorySearchProductUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchProductUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchProductUtil__uset_ITEM_NOT_FOUND(this, jr_str(jls_a53a58ba1f6db869))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventorySearchProductUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InventorySearchProductUtil__initFields(this)
    Return 0
End Function
Function InventorySearchProductUtil__new_0%()
    Local this%
    InventorySearchProductUtil__clinit()
    this = jnew(jcid_InventorySearchProductUtil, jsize_InventorySearchProductUtil)
    InventorySearchProductUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventorySearchProductUtil__s_getInstance_0%()
    InventorySearchProductUtil__clinit()
    Return InventorySearchProductUtil__sget_instance()
    Return 0
    Return 0
End Function
Function InventorySearchProductUtil__m_getProduct_3__pOOS%(this%, p_abeClientInformation%, p_searchRequest%, p_product%)
    Local l_abeClientInformation%, l_searchRequest%, l_product%, l_inventoryEntityInterface%
    Local l_itemInterface%, l_viewDocumentInterface%, l_success%, l_outputStr%, jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    l_searchRequest = p_searchRequest
    l_product = p_product
    Repeat
        l_inventoryEntityInterface = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_itemInterface = jm_getItem_1__hS(l_inventoryEntityInterface, l_product)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_itemInterface <> 0) Then
            l_viewDocumentInterface = TransformStoreDocumentFactory__s_getInstance_1__hO(l_searchRequest)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(jm_getBaseNode_0(l_viewDocumentInterface), jm_toXmlNode_1__hU(BasicItemView__new_2(l_itemInterface, BasicArrayListD__new_0()), jm_getDoc_0(l_viewDocumentInterface)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_success = XmlDocumentHelper__s_toString_1__hU(jm_getDoc_0(l_viewDocumentInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_outputStr = jm_translate_1__hS(StoreTransformer__new_2(l_abeClientInformation, TransformInfoHttpSearch__new_1(l_searchRequest)), l_success)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_outputStr
        Else
            Return InventorySearchProductUtil__uget_ITEM_NOT_FOUND(this)
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventorySearchProductUtil__uget_logUtil(this), jgetf_FAILURE(InventorySearchProductUtil__uget_commonStrings(this)), this, jr_str(jls_2d790c88d4d19fa4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(Exception__new_1(jr_str(jls_fe1292d8124b0b17)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2d790c88d4d19fa4 "getProduct"
; jstr jls_a53a58ba1f6db869 "Item Not Found."
; jstr jls_fe1292d8124b0b17 "Failed to getProduct"

