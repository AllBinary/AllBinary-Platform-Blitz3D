; jpackage views.admin.inventory.listings
; jclass ProductListingFactory extends Object
Global ProductListingFactory__sinit% = 0
Function ProductListingFactory__clinit%()
    If (ProductListingFactory__sinit <> 0) Then
        Return 0
    EndIf
    ProductListingFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ProductListingFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProductListingFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductListingFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ProductListingFactory__new_0%()
    Local this%
    ProductListingFactory__clinit()
    this = jnew(jcid_ProductListingFactory, jsize_ProductListingFactory)
    ProductListingFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProductListingFactory__s_getInstance_1__pO%(p_searchRequest%)
    Local l_searchRequest%, l_logUtil%, jt_0%, l_e%, l_commonStrings%
    ProductListingFactory__clinit()
    l_searchRequest = p_searchRequest
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return ProductListing__new_1(l_searchRequest)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_bf63752717c8b230), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_bf63752717c8b230 "ProductListingFactory"

