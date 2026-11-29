; jpackage org.allbinary.thirdparty.store
; jclass ThirdPartyStoreFactory extends Object
Global ThirdPartyStoreFactory__sinit% = 0
Global ThirdPartyStoreFactory__sv_instance% = 0
Function ThirdPartyStoreFactory__sget_instance%()
    ThirdPartyStoreFactory__clinit()
    Return ThirdPartyStoreFactory__sv_instance
    Return 0
End Function
Function ThirdPartyStoreFactory__sset_instance%(v%)
    ThirdPartyStoreFactory__clinit()
    ThirdPartyStoreFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ThirdPartyStoreFactory__clinit%()
    If (ThirdPartyStoreFactory__sinit <> 0) Then
        Return 0
    EndIf
    ThirdPartyStoreFactory__sinit = 1
    Object__clinit()
    ThirdPartyStoreFactory__sv_instance = NoThirdPartyStore__new_0()
    Return 0
    Return 0
End Function
Function ThirdPartyStoreFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ThirdPartyStoreFactory__s_getInstance_0%()
    ThirdPartyStoreFactory__clinit()
    Return ThirdPartyStoreFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ThirdPartyStoreFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThirdPartyStoreFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ThirdPartyStoreFactory__new_0%()
    Local this%
    ThirdPartyStoreFactory__clinit()
    this = jnew(jcid_ThirdPartyStoreFactory, jsize_ThirdPartyStoreFactory)
    ThirdPartyStoreFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

