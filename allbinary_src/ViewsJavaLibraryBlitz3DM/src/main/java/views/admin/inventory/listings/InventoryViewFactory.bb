; jpackage views.admin.inventory.listings
; jclass InventoryViewFactory extends Object
Global InventoryViewFactory__sinit% = 0
Function InventoryViewFactory__clinit%()
    If (InventoryViewFactory__sinit <> 0) Then
        Return 0
    EndIf
    InventoryViewFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InventoryViewFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InventoryViewFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryViewFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryViewFactory__new_0%()
    Local this%
    InventoryViewFactory__clinit()
    this = jnew(jcid_InventoryViewFactory, jsize_InventoryViewFactory)
    InventoryViewFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryViewFactory__s_getInstance_1__pO%(p_searchRequest%)
    Local l_searchRequest%, l_logUtil%, jt_0%, l_e%, l_commonStrings%
    InventoryViewFactory__clinit()
    l_searchRequest = p_searchRequest
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return InventorySearch__new_1(l_searchRequest)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_a01b22f76218525d), jr_str(jls_eb2c403df42e66e4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_a01b22f76218525d "InventoryViewFactory"
; jstr jls_eb2c403df42e66e4 "getInstance(SearchRequest)"

