; jpackage org.allbinary.thirdparty.store
; jclass ThirdPartyMessageFactory extends Object
; jfield ThirdPartyMessageFactory AUTHORIZED NOT_AUTHORIZED LINKAGE_ERROR
Global ThirdPartyMessageFactory__sinit% = 0
Global ThirdPartyMessageFactory__sv_instance% = 0
Function ThirdPartyMessageFactory__sget_instance%()
    ThirdPartyMessageFactory__clinit()
    Return ThirdPartyMessageFactory__sv_instance
    Return 0
End Function
Function ThirdPartyMessageFactory__sset_instance%(v%)
    ThirdPartyMessageFactory__clinit()
    ThirdPartyMessageFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ThirdPartyMessageFactory__clinit%()
    If (ThirdPartyMessageFactory__sinit <> 0) Then
        Return 0
    EndIf
    ThirdPartyMessageFactory__sinit = 1
    Object__clinit()
    ThirdPartyMessageFactory__sv_instance = ThirdPartyMessageFactory__new_0()
    Return 0
    Return 0
End Function
Function ThirdPartyMessageFactory__initFields%(this%)
    ThirdPartyMessageFactory__uset_AUTHORIZED(this, jr_str(jls_a206428462686af4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThirdPartyMessageFactory__uset_NOT_AUTHORIZED(this, jr_str(jls_11a4acb42e865c86))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThirdPartyMessageFactory__uset_LINKAGE_ERROR(this, jr_str(jls_0ecffc9c0af4b55f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThirdPartyMessageFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThirdPartyMessageFactory__initFields(this)
    Return 0
End Function
Function ThirdPartyMessageFactory__new_0%()
    Local this%
    ThirdPartyMessageFactory__clinit()
    this = jnew(jcid_ThirdPartyMessageFactory, jsize_ThirdPartyMessageFactory)
    ThirdPartyMessageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThirdPartyMessageFactory__s_getInstance_0%()
    ThirdPartyMessageFactory__clinit()
    Return ThirdPartyMessageFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0ecffc9c0af4b55f "Linkage Error"
; jstr jls_11a4acb42e865c86 "Not Authorized"
; jstr jls_a206428462686af4 "Authorized"

