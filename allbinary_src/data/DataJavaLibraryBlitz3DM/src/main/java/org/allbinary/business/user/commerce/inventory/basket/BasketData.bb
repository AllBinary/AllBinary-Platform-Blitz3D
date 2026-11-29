; jpackage org.allbinary.business.user.commerce.inventory.basket
; jclass BasketData extends Object
Global BasketData__sinit% = 0
Global BasketData__sv_BASKET% = 0
Function BasketData__sget_BASKET%()
    BasketData__clinit()
    Return BasketData__sv_BASKET
    Return 0
End Function
Function BasketData__sset_BASKET%(v%)
    BasketData__clinit()
    BasketData__sv_BASKET = v
    Return v
    Return 0
End Function
Global BasketData__sv_NAME% = 0
Function BasketData__sget_NAME%()
    BasketData__clinit()
    Return BasketData__sv_NAME
    Return 0
End Function
Function BasketData__sset_NAME%(v%)
    BasketData__clinit()
    BasketData__sv_NAME = v
    Return v
    Return 0
End Function
Global BasketData__sv_BASKETREVIEW% = 0
Function BasketData__sget_BASKETREVIEW%()
    BasketData__clinit()
    Return BasketData__sv_BASKETREVIEW
    Return 0
End Function
Function BasketData__sset_BASKETREVIEW%(v%)
    BasketData__clinit()
    BasketData__sv_BASKETREVIEW = v
    Return v
    Return 0
End Function
Global BasketData__sv_TOTALWEIGHT% = 0
Function BasketData__sget_TOTALWEIGHT%()
    BasketData__clinit()
    Return BasketData__sv_TOTALWEIGHT
    Return 0
End Function
Function BasketData__sset_TOTALWEIGHT%(v%)
    BasketData__clinit()
    BasketData__sv_TOTALWEIGHT = v
    Return v
    Return 0
End Function
Global BasketData__sv_ITEMTOTAL% = 0
Function BasketData__sget_ITEMTOTAL%()
    BasketData__clinit()
    Return BasketData__sv_ITEMTOTAL
    Return 0
End Function
Function BasketData__sset_ITEMTOTAL%(v%)
    BasketData__clinit()
    BasketData__sv_ITEMTOTAL = v
    Return v
    Return 0
End Function
Global BasketData__sv_ITEMTOTALINBASKET% = 0
Function BasketData__sget_ITEMTOTALINBASKET%()
    BasketData__clinit()
    Return BasketData__sv_ITEMTOTALINBASKET
    Return 0
End Function
Function BasketData__sset_ITEMTOTALINBASKET%(v%)
    BasketData__clinit()
    BasketData__sv_ITEMTOTALINBASKET = v
    Return v
    Return 0
End Function
Global BasketData__sv_SUBTOTAL% = 0
Function BasketData__sget_SUBTOTAL%()
    BasketData__clinit()
    Return BasketData__sv_SUBTOTAL
    Return 0
End Function
Function BasketData__sset_SUBTOTAL%(v%)
    BasketData__clinit()
    BasketData__sv_SUBTOTAL = v
    Return v
    Return 0
End Function
Global BasketData__sv_ISEMPTY% = 0
Function BasketData__sget_ISEMPTY%()
    BasketData__clinit()
    Return BasketData__sv_ISEMPTY
    Return 0
End Function
Function BasketData__sset_ISEMPTY%(v%)
    BasketData__clinit()
    BasketData__sv_ISEMPTY = v
    Return v
    Return 0
End Function
Global BasketData__sv_INSERT% = 0
Function BasketData__sget_INSERT%()
    BasketData__clinit()
    Return BasketData__sv_INSERT
    Return 0
End Function
Function BasketData__sset_INSERT%(v%)
    BasketData__clinit()
    BasketData__sv_INSERT = v
    Return v
    Return 0
End Function
Global BasketData__sv_DELETE% = 0
Function BasketData__sget_DELETE%()
    BasketData__clinit()
    Return BasketData__sv_DELETE
    Return 0
End Function
Function BasketData__sset_DELETE%(v%)
    BasketData__clinit()
    BasketData__sv_DELETE = v
    Return v
    Return 0
End Function
Global BasketData__sv_ADJUST% = 0
Function BasketData__sget_ADJUST%()
    BasketData__clinit()
    Return BasketData__sv_ADJUST
    Return 0
End Function
Function BasketData__sset_ADJUST%(v%)
    BasketData__clinit()
    BasketData__sv_ADJUST = v
    Return v
    Return 0
End Function
Function BasketData__clinit%()
    If (BasketData__sinit <> 0) Then
        Return 0
    EndIf
    BasketData__sinit = 1
    Object__clinit()
    BasketData__sv_BASKET = jr_str(jls_b4249d2ffabc2b28)
    BasketData__sv_NAME = jr_str(jls_ad32e604e17467fc)
    BasketData__sv_BASKETREVIEW = jr_str(jls_706d32cbea2f732b)
    BasketData__sv_TOTALWEIGHT = jr_str(jls_27d749583038f659)
    BasketData__sv_ITEMTOTAL = jr_str(jls_3a9482fec300e9aa)
    BasketData__sv_ITEMTOTALINBASKET = jr_str(jls_1bef8f99b94f7dba)
    BasketData__sv_SUBTOTAL = jr_str(jls_9f038d7ab46caafd)
    BasketData__sv_ISEMPTY = jr_str(jls_0db5c13f0c03724c)
    BasketData__sv_INSERT = jr_str(jls_662518ed29262683)
    BasketData__sv_DELETE = jr_str(jls_90fadb468eaae27d)
    BasketData__sv_ADJUST = jr_str(jls_0c7e15d0bdd26728)
    Return 0
    Return 0
End Function
Function BasketData__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasketData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketData__initFields(this)
    Return 0
    Return 0
End Function
Function BasketData__new_0%()
    Local this%
    BasketData__clinit()
    this = jnew(jcid_BasketData, jsize_BasketData)
    BasketData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0c7e15d0bdd26728 "BASKET_ADJUST"
; jstr jls_0db5c13f0c03724c "BASKET_ISEMPTY"
; jstr jls_1bef8f99b94f7dba "BASKET_ITEMTOTALINBASKET"
; jstr jls_27d749583038f659 "BASKET_TOTALWEIGTH"
; jstr jls_3a9482fec300e9aa "BASKET_ITEMTOTAL"
; jstr jls_662518ed29262683 "BASKET_INSERT"
; jstr jls_706d32cbea2f732b "BASKET_REVIEW"
; jstr jls_90fadb468eaae27d "BASKET_DELETE"
; jstr jls_9f038d7ab46caafd "BASKET_SUBTOTAL"
; jstr jls_ad32e604e17467fc "NAME"
; jstr jls_b4249d2ffabc2b28 "BASKET"

