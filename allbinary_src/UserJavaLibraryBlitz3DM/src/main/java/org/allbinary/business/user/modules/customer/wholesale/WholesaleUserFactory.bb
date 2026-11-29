; jpackage org.allbinary.business.user.modules.customer.wholesale
; jclass WholesaleUserFactory extends Object implements UserFactoryInterface
Global WholesaleUserFactory__sinit% = 0
Function WholesaleUserFactory__clinit%()
    If (WholesaleUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    WholesaleUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WholesaleUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function WholesaleUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WholesaleUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function WholesaleUserFactory__new_0%()
    Local this%
    WholesaleUserFactory__clinit()
    this = jnew(jcid_WholesaleUserFactory, jsize_WholesaleUserFactory)
    WholesaleUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WholesaleUserFactory__m_getInstance_0%(this%)
    Return WholesaleUser__new_0()
    Return 0
    Return 0
End Function
Function WholesaleUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return WholesaleUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

