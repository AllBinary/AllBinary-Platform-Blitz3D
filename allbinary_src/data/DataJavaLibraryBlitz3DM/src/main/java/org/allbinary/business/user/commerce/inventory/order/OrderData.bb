; jpackage org.allbinary.business.user.commerce.inventory.order
; jclass OrderData extends Object
Global OrderData__sinit% = 0
Global OrderData__sv_ORDERS% = 0
Function OrderData__sget_ORDERS%()
    OrderData__clinit()
    Return OrderData__sv_ORDERS
    Return 0
End Function
Function OrderData__sset_ORDERS%(v%)
    OrderData__clinit()
    OrderData__sv_ORDERS = v
    Return v
    Return 0
End Function
Global OrderData__sv_ORDER% = 0
Function OrderData__sget_ORDER%()
    OrderData__clinit()
    Return OrderData__sv_ORDER
    Return 0
End Function
Function OrderData__sset_ORDER%(v%)
    OrderData__clinit()
    OrderData__sv_ORDER = v
    Return v
    Return 0
End Function
Global OrderData__sv_ID% = 0
Function OrderData__sget_ID%()
    OrderData__clinit()
    Return OrderData__sv_ID
    Return 0
End Function
Function OrderData__sset_ID%(v%)
    OrderData__clinit()
    OrderData__sv_ID = v
    Return v
    Return 0
End Function
Global OrderData__sv_CUSTOMERCOMMENT% = 0
Function OrderData__sget_CUSTOMERCOMMENT%()
    OrderData__clinit()
    Return OrderData__sv_CUSTOMERCOMMENT
    Return 0
End Function
Function OrderData__sset_CUSTOMERCOMMENT%(v%)
    OrderData__clinit()
    OrderData__sv_CUSTOMERCOMMENT = v
    Return v
    Return 0
End Function
Global OrderData__sv_CUSTOMERCANCELCOMMENT% = 0
Function OrderData__sget_CUSTOMERCANCELCOMMENT%()
    OrderData__clinit()
    Return OrderData__sv_CUSTOMERCANCELCOMMENT
    Return 0
End Function
Function OrderData__sset_CUSTOMERCANCELCOMMENT%(v%)
    OrderData__clinit()
    OrderData__sv_CUSTOMERCANCELCOMMENT = v
    Return v
    Return 0
End Function
Global OrderData__sv_STORECOMMENT% = 0
Function OrderData__sget_STORECOMMENT%()
    OrderData__clinit()
    Return OrderData__sv_STORECOMMENT
    Return 0
End Function
Function OrderData__sset_STORECOMMENT%(v%)
    OrderData__clinit()
    OrderData__sv_STORECOMMENT = v
    Return v
    Return 0
End Function
Global OrderData__sv_STORECANCELCOMMENT% = 0
Function OrderData__sget_STORECANCELCOMMENT%()
    OrderData__clinit()
    Return OrderData__sv_STORECANCELCOMMENT
    Return 0
End Function
Function OrderData__sset_STORECANCELCOMMENT%(v%)
    OrderData__clinit()
    OrderData__sv_STORECANCELCOMMENT = v
    Return v
    Return 0
End Function
Function OrderData__clinit%()
    If (OrderData__sinit <> 0) Then
        Return 0
    EndIf
    OrderData__sinit = 1
    Object__clinit()
    OrderData__sv_ORDERS = jr_str(jls_ab2fad6a9f7c58c2)
    OrderData__sv_ORDER = jr_str(jls_6575d9a58f0b41a1)
    OrderData__sv_ID = jr_str(jls_72d038332bc0c79d)
    OrderData__sv_CUSTOMERCOMMENT = jr_str(jls_3132d00a87c09e99)
    OrderData__sv_CUSTOMERCANCELCOMMENT = jr_str(jls_c6673e5966429c1a)
    OrderData__sv_STORECOMMENT = jr_str(jls_83be726e4097bf8f)
    OrderData__sv_STORECANCELCOMMENT = jr_str(jls_cd7aef9531d8c6d0)
    Return 0
    Return 0
End Function
Function OrderData__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrderData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OrderData__initFields(this)
    Return 0
End Function
Function OrderData__new_0%()
    Local this%
    OrderData__clinit()
    this = jnew(jcid_OrderData, jsize_OrderData)
    OrderData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3132d00a87c09e99 "ORDER_CUSTOMER_COMMENT"
; jstr jls_6575d9a58f0b41a1 "ORDER"
; jstr jls_72d038332bc0c79d "ORDER_ID"
; jstr jls_83be726e4097bf8f "ORDER_STORE_COMMENT"
; jstr jls_ab2fad6a9f7c58c2 "ORDERS"
; jstr jls_c6673e5966429c1a "ORDER_CUSTOMER_CANCEL_COMMENT"
; jstr jls_cd7aef9531d8c6d0 "ORDER_STORE_CANCEL_COMMENT"

