; jpackage org.allbinary.business.user.subscription
; jclass Subscription extends Object
Global Subscription__sinit% = 0
Function Subscription__clinit%()
    If (Subscription__sinit <> 0) Then
        Return 0
    EndIf
    Subscription__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Subscription__initFields%(this%)
    Return 0
    Return 0
End Function
Function Subscription__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Subscription__initFields(this)
    Return 0
    Return 0
End Function
Function Subscription__new_0%()
    Local this%
    Subscription__clinit()
    this = jnew(jcid_Subscription, jsize_Subscription)
    Subscription__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Subscription__m_isSubscribed_0%(this%)
    Return 1
    Return 0
    Return 0
End Function

