; jpackage org.allbinary.business.user.commerce.shipping
; jclass ShippingMethodsData extends Object
Global ShippingMethodsData__sinit% = 0
Global ShippingMethodsData__sv_SHIPPINGMETHODSORDERSUMMARIES% = 0
Function ShippingMethodsData__sget_SHIPPINGMETHODSORDERSUMMARIES%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_SHIPPINGMETHODSORDERSUMMARIES
    Return 0
End Function
Function ShippingMethodsData__sset_SHIPPINGMETHODSORDERSUMMARIES%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_SHIPPINGMETHODSORDERSUMMARIES = v
    Return v
    Return 0
End Function
Global ShippingMethodsData__sv_SHIPPINGMETHODORDERSUMMARY% = 0
Function ShippingMethodsData__sget_SHIPPINGMETHODORDERSUMMARY%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_SHIPPINGMETHODORDERSUMMARY
    Return 0
End Function
Function ShippingMethodsData__sset_SHIPPINGMETHODORDERSUMMARY%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_SHIPPINGMETHODORDERSUMMARY = v
    Return v
    Return 0
End Function
Global ShippingMethodsData__sv_SHIPPINGMETHODS% = 0
Function ShippingMethodsData__sget_SHIPPINGMETHODS%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_SHIPPINGMETHODS
    Return 0
End Function
Function ShippingMethodsData__sset_SHIPPINGMETHODS%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_SHIPPINGMETHODS = v
    Return v
    Return 0
End Function
Global ShippingMethodsData__sv_NAME% = 0
Function ShippingMethodsData__sget_NAME%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_NAME
    Return 0
End Function
Function ShippingMethodsData__sset_NAME%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_NAME = v
    Return v
    Return 0
End Function
Global ShippingMethodsData__sv_SHIPPINGCOST% = 0
Function ShippingMethodsData__sget_SHIPPINGCOST%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_SHIPPINGCOST
    Return 0
End Function
Function ShippingMethodsData__sset_SHIPPINGCOST%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_SHIPPINGCOST = v
    Return v
    Return 0
End Function
Global ShippingMethodsData__sv_TAXRATE% = 0
Function ShippingMethodsData__sget_TAXRATE%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_TAXRATE
    Return 0
End Function
Function ShippingMethodsData__sset_TAXRATE%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_TAXRATE = v
    Return v
    Return 0
End Function
Global ShippingMethodsData__sv_SUBTOTAL% = 0
Function ShippingMethodsData__sget_SUBTOTAL%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_SUBTOTAL
    Return 0
End Function
Function ShippingMethodsData__sset_SUBTOTAL%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_SUBTOTAL = v
    Return v
    Return 0
End Function
Global ShippingMethodsData__sv_TAX% = 0
Function ShippingMethodsData__sget_TAX%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_TAX
    Return 0
End Function
Function ShippingMethodsData__sset_TAX%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_TAX = v
    Return v
    Return 0
End Function
Global ShippingMethodsData__sv_TOTAL% = 0
Function ShippingMethodsData__sget_TOTAL%()
    ShippingMethodsData__clinit()
    Return ShippingMethodsData__sv_TOTAL
    Return 0
End Function
Function ShippingMethodsData__sset_TOTAL%(v%)
    ShippingMethodsData__clinit()
    ShippingMethodsData__sv_TOTAL = v
    Return v
    Return 0
End Function
Function ShippingMethodsData__clinit%()
    If (ShippingMethodsData__sinit <> 0) Then
        Return 0
    EndIf
    ShippingMethodsData__sinit = 1
    Object__clinit()
    ShippingMethodsData__sv_SHIPPINGMETHODSORDERSUMMARIES = jr_str(jls_795abd8a3ac61359)
    ShippingMethodsData__sv_SHIPPINGMETHODORDERSUMMARY = jr_str(jls_1b35b7349f3a849b)
    ShippingMethodsData__sv_SHIPPINGMETHODS = jr_str(jls_71f8a8946d149c18)
    ShippingMethodsData__sv_NAME = jr_str(jls_e4837551915c5afd)
    ShippingMethodsData__sv_SHIPPINGCOST = jr_str(jls_ef51c2f9797f8774)
    ShippingMethodsData__sv_TAXRATE = jr_str(jls_8ada48ebe26ba192)
    ShippingMethodsData__sv_SUBTOTAL = jr_str(jls_5bac4efcd93e44f7)
    ShippingMethodsData__sv_TAX = jr_str(jls_e738ce4187c128dd)
    ShippingMethodsData__sv_TOTAL = jr_str(jls_32de9653dddee204)
    Return 0
    Return 0
End Function
Function ShippingMethodsData__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShippingMethodsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ShippingMethodsData__initFields(this)
    Return 0
End Function
Function ShippingMethodsData__new_0%()
    Local this%
    ShippingMethodsData__clinit()
    this = jnew(jcid_ShippingMethodsData, jsize_ShippingMethodsData)
    ShippingMethodsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1b35b7349f3a849b "SHIPPINGMETHOD_ORDERSUMMARY"
; jstr jls_32de9653dddee204 "SHIPPINGMETHOD_TOTAL"
; jstr jls_5bac4efcd93e44f7 "SHIPPINGMETHOD_SUBTOTAL"
; jstr jls_71f8a8946d149c18 "SHIPPINGMETHODS"
; jstr jls_795abd8a3ac61359 "SHIPPINGMETHODS_ORDERSUMMARIES"
; jstr jls_8ada48ebe26ba192 "SHIPPINGMETHOD_TAXRATE"
; jstr jls_e4837551915c5afd "SHIPPINGMETHODS_NAME"
; jstr jls_e738ce4187c128dd "SHIPPINGMETHOD_TAX"
; jstr jls_ef51c2f9797f8774 "SHIPPINGMETHOD_SHIPPINGCOST"

