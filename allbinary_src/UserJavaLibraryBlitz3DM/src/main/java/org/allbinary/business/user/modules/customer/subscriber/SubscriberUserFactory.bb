; jpackage org.allbinary.business.user.modules.customer.subscriber
; jclass SubscriberUserFactory extends Object implements UserFactoryInterface
Global SubscriberUserFactory__sinit% = 0
Function SubscriberUserFactory__clinit%()
    If (SubscriberUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    SubscriberUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SubscriberUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SubscriberUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SubscriberUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SubscriberUserFactory__new_0%()
    Local this%
    SubscriberUserFactory__clinit()
    this = jnew(jcid_SubscriberUserFactory, jsize_SubscriberUserFactory)
    SubscriberUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SubscriberUserFactory__m_getInstance_0%(this%)
    Return SubscriberUser__new_0()
    Return 0
    Return 0
End Function
Function SubscriberUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return SubscriberUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

