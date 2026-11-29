; jpackage org.allbinary.business.user.commerce.shipping
; jclass ShippingMethodData extends Object
Global ShippingMethodData__sinit% = 0
Global ShippingMethodData__sv_DESCRIPTION% = 0
Function ShippingMethodData__sget_DESCRIPTION%()
    ShippingMethodData__clinit()
    Return ShippingMethodData__sv_DESCRIPTION
    Return 0
End Function
Function ShippingMethodData__sset_DESCRIPTION%(v%)
    ShippingMethodData__clinit()
    ShippingMethodData__sv_DESCRIPTION = v
    Return v
    Return 0
End Function
Global ShippingMethodData__sv_DEFAULT% = 0
Function ShippingMethodData__sget_DEFAULT%()
    ShippingMethodData__clinit()
    Return ShippingMethodData__sv_DEFAULT
    Return 0
End Function
Function ShippingMethodData__sset_DEFAULT%(v%)
    ShippingMethodData__clinit()
    ShippingMethodData__sv_DEFAULT = v
    Return v
    Return 0
End Function
Global ShippingMethodData__sv_NAME% = 0
Function ShippingMethodData__sget_NAME%()
    ShippingMethodData__clinit()
    Return ShippingMethodData__sv_NAME
    Return 0
End Function
Function ShippingMethodData__sset_NAME%(v%)
    ShippingMethodData__clinit()
    ShippingMethodData__sv_NAME = v
    Return v
    Return 0
End Function
Global ShippingMethodData__sv_GROUP% = 0
Function ShippingMethodData__sget_GROUP%()
    ShippingMethodData__clinit()
    Return ShippingMethodData__sv_GROUP
    Return 0
End Function
Function ShippingMethodData__sset_GROUP%(v%)
    ShippingMethodData__clinit()
    ShippingMethodData__sv_GROUP = v
    Return v
    Return 0
End Function
Global ShippingMethodData__sv_COST% = 0
Function ShippingMethodData__sget_COST%()
    ShippingMethodData__clinit()
    Return ShippingMethodData__sv_COST
    Return 0
End Function
Function ShippingMethodData__sset_COST%(v%)
    ShippingMethodData__clinit()
    ShippingMethodData__sv_COST = v
    Return v
    Return 0
End Function
Function ShippingMethodData__clinit%()
    If (ShippingMethodData__sinit <> 0) Then
        Return 0
    EndIf
    ShippingMethodData__sinit = 1
    Object__clinit()
    ShippingMethodData__sv_DESCRIPTION = jr_str(jls_1b102d3ff7b39936)
    ShippingMethodData__sv_DEFAULT = jr_str(jls_852df8265e978352)
    ShippingMethodData__sv_NAME = jr_str(jls_03257ce22046d236)
    ShippingMethodData__sv_GROUP = jr_str(jls_a0e5739ccfd4a5c7)
    ShippingMethodData__sv_COST = jr_str(jls_838de3270758e190)
    Return 0
    Return 0
End Function
Function ShippingMethodData__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShippingMethodData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethodData__initFields(this)
    Return 0
    Return 0
End Function
Function ShippingMethodData__new_0%()
    Local this%
    ShippingMethodData__clinit()
    this = jnew(jcid_ShippingMethodData, jsize_ShippingMethodData)
    ShippingMethodData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_03257ce22046d236 "SHIPPINGMETHOD_NAME"
; jstr jls_1b102d3ff7b39936 "SHIPPINGMETHOD_DESCRIPTION"
; jstr jls_838de3270758e190 "SHIPPINGMETHOD_COST"
; jstr jls_852df8265e978352 "SHIPPINGMETHOD_DEFAULT"
; jstr jls_a0e5739ccfd4a5c7 "SHIPPINGMETHOD_GROUP"

