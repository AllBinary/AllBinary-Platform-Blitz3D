; jpackage org.allbinary.business.context.modules.storefront
; jclass StoreFrontsData extends Object
; jfield StoreFrontsData TYPE RETAIL SUBSCRIPTION AUCTION NEWS BLOG FORUM
Global StoreFrontsData__sinit% = 0
Global StoreFrontsData__sv_instance% = 0
Function StoreFrontsData__sget_instance%()
    StoreFrontsData__clinit()
    Return StoreFrontsData__sv_instance
    Return 0
End Function
Function StoreFrontsData__sset_instance%(v%)
    StoreFrontsData__clinit()
    StoreFrontsData__sv_instance = v
    Return v
    Return 0
End Function
Function StoreFrontsData__clinit%()
    If (StoreFrontsData__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontsData__sinit = 1
    Object__clinit()
    StoreFrontsData__sv_instance = StoreFrontsData__new_0()
    Return 0
    Return 0
End Function
Function StoreFrontsData__initFields%(this%)
    StoreFrontsData__uset_TYPE(this, jr_str(jls_b7125832b260de89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsData__uset_RETAIL(this, jr_str(jls_da775155273428f2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsData__uset_SUBSCRIPTION(this, jr_str(jls_9e167c42a3e064b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsData__uset_AUCTION(this, jr_str(jls_e0eb086728810046))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsData__uset_NEWS(this, jr_str(jls_f9194876aab58e4f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsData__uset_BLOG(this, jr_str(jls_6f6943f750434834))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsData__uset_FORUM(this, jr_str(jls_13dd156b19e9f1c0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return StoreFrontsData__initFields(this)
    Return 0
End Function
Function StoreFrontsData__new_0%()
    Local this%
    StoreFrontsData__clinit()
    this = jnew(jcid_StoreFrontsData, jsize_StoreFrontsData)
    StoreFrontsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontsData__s_getInstance_0%()
    StoreFrontsData__clinit()
    Return StoreFrontsData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_13dd156b19e9f1c0 "STOREFRONTS_FORUM"
; jstr jls_6f6943f750434834 "STOREFRONTS_BLOG"
; jstr jls_9e167c42a3e064b9 "STOREFRONTS_SUBSCRIPTION"
; jstr jls_b7125832b260de89 "STOREFRONTS_TYPE"
; jstr jls_da775155273428f2 "STOREFRONTS_RETAIL"
; jstr jls_e0eb086728810046 "STOREFRONTS_AUCTION"
; jstr jls_f9194876aab58e4f "STOREFRONTS_NEWS"

