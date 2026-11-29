; jpackage views.generic.inventory
; jclass InventoryView extends HttpStoreComponentView implements DomNodeInterface
; jfield InventoryView logUtil
Global InventoryView__sinit% = 0
Function InventoryView__clinit%()
    If (InventoryView__sinit <> 0) Then
        Return 0
    EndIf
    InventoryView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function InventoryView__initFields%(this%)
    InventoryView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryView__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryView__new_1%(p_transformInfoInterface%)
    Local this%
    InventoryView__clinit()
    this = jnew(jcid_InventoryView, jsize_InventoryView)
    InventoryView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_inventoryEntityInterface%, l_inventoryNode%, l_itemVector%, l_size%
    Local l_index%, jfirst_N75994%, l_itemInterface%, l_node%, jt_0%, l_e%
    l_document = p_document
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InventoryView__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_9bed7bde36131d90))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_inventoryEntityInterface = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inventoryNode = jm_createElement_1__hS(l_document, InventoryData__sget_INVENTORY())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_itemVector = jm_getItems_1__hU(l_inventoryEntityInterface, StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getTransformInfoInterface_0(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_inventoryNode, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, SearchData__sget_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE(), jm_toString_0(Integer__new_1(jm_size_0(l_itemVector)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_itemVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N75994 = 1
        Repeat
            If (Not jfirst_N75994) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75994 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_itemInterface = jm_get_1__hI(l_itemVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_itemInterface <> 0) Then
                l_node = jm_toXmlNode_1__hO(BasicItemView__new_2(l_itemInterface, BasicArrayListD__new_0()), l_document)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hO(l_inventoryNode, l_node)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_putF_3__hSOS(InventoryView__uget_logUtil(this), jr_str(jls_4d604dd8f0081454), this, jr_str(jls_9bed7bde36131d90))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_inventoryNode
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventoryView__uget_logUtil(this), jgetf_FAILURE(InventoryView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
Function InventoryView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryView__m_view_0%(this%)
    Local jt_0%, l_e%, l_error%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_909c2ec6ed66ced3)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventoryView__uget_logUtil(this), jgetf_EXCEPTION(InventoryView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4d604dd8f0081454 "Inventory"
; jstr jls_909c2ec6ed66ced3 "Failed to view Inventory"
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_c2efe4bbd13e6cb0 "Starting"
; jstr jls_e7d89f033c027be4 "view()"

