; jpackage org.allbinary.business.advertisement.affiliate.sales
; jclass AffiliateSales extends Object
Global AffiliateSales__sinit% = 0
Function AffiliateSales__clinit%()
    If (AffiliateSales__sinit <> 0) Then
        Return 0
    EndIf
    AffiliateSales__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AffiliateSales__initFields%(this%)
    Return 0
    Return 0
End Function
Function AffiliateSales__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AffiliateSales__initFields(this)
    Return 0
    Return 0
End Function
Function AffiliateSales__new_0%()
    Local this%
    AffiliateSales__clinit()
    this = jnew(jcid_AffiliateSales, jsize_AffiliateSales)
    AffiliateSales__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AffiliateSales__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function

