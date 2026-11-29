; jpackage org.allbinary.business.user.commerce.money.tax.components
; jclass TaxData extends Object
Global TaxData__sinit% = 0
Global TaxData__sv_NAME% = 0
Function TaxData__sget_NAME%()
    TaxData__clinit()
    Return TaxData__sv_NAME
    Return 0
End Function
Function TaxData__sset_NAME%(v%)
    TaxData__clinit()
    TaxData__sv_NAME = v
    Return v
    Return 0
End Function
Global TaxData__sv_RATE% = 0
Function TaxData__sget_RATE%()
    TaxData__clinit()
    Return TaxData__sv_RATE
    Return 0
End Function
Function TaxData__sset_RATE%(v%)
    TaxData__clinit()
    TaxData__sv_RATE = v
    Return v
    Return 0
End Function
Function TaxData__clinit%()
    If (TaxData__sinit <> 0) Then
        Return 0
    EndIf
    TaxData__sinit = 1
    Object__clinit()
    TaxData__sv_NAME = jr_str(jls_a2c4d64f4016c78a)
    TaxData__sv_RATE = jr_str(jls_cbc508e35253183a)
    Return 0
    Return 0
End Function
Function TaxData__initFields%(this%)
    Return 0
    Return 0
End Function
Function TaxData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TaxData__initFields(this)
    Return 0
    Return 0
End Function
Function TaxData__new_0%()
    Local this%
    TaxData__clinit()
    this = jnew(jcid_TaxData, jsize_TaxData)
    TaxData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_a2c4d64f4016c78a "TAX_NAME"
; jstr jls_cbc508e35253183a "TAX_RATE"

