; jpackage org.allbinary.media.audio
; jclass PlayerStateUtil extends Object
; jfield PlayerStateUtil commonStrings UNREALIZED REALIZED PREFETCHED STARTED CLOSED
Global PlayerStateUtil__sinit% = 0
Global PlayerStateUtil__sv_instance% = 0
Function PlayerStateUtil__sget_instance%()
    PlayerStateUtil__clinit()
    Return PlayerStateUtil__sv_instance
    Return 0
End Function
Function PlayerStateUtil__sset_instance%(v%)
    PlayerStateUtil__clinit()
    PlayerStateUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PlayerStateUtil__clinit%()
    If (PlayerStateUtil__sinit <> 0) Then
        Return 0
    EndIf
    PlayerStateUtil__sinit = 1
    Object__clinit()
    PlayerStateUtil__sv_instance = PlayerStateUtil__new_0()
    Return 0
    Return 0
End Function
Function PlayerStateUtil__initFields%(this%)
    PlayerStateUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerStateUtil__uset_UNREALIZED(this, jr_str(jls_4ec0a157404b660c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerStateUtil__uset_REALIZED(this, jr_str(jls_2938527c1308cefb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerStateUtil__uset_PREFETCHED(this, jr_str(jls_2163cb1286241780))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerStateUtil__uset_STARTED(this, jr_str(jls_17130e6c806885e2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerStateUtil__uset_CLOSED(this, jr_str(jls_110ccf2f5d2ff4ed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerStateUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlayerStateUtil__initFields(this)
    Return 0
End Function
Function PlayerStateUtil__new_0%()
    Local this%
    PlayerStateUtil__clinit()
    this = jnew(jcid_PlayerStateUtil, jsize_PlayerStateUtil)
    PlayerStateUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerStateUtil__s_getInstance_0%()
    PlayerStateUtil__clinit()
    Return PlayerStateUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PlayerStateUtil__m_convert_1__pI%(this%, p_state%)
    Local l_state%
    l_state = p_state
    If (l_state = Player__sget_UNREALIZED()) Then
        Return PlayerStateUtil__uget_UNREALIZED(this)
    ElseIf (l_state = Player__sget_REALIZED()) Then
        Return PlayerStateUtil__uget_REALIZED(this)
    ElseIf (l_state = Player__sget_PREFETCHED()) Then
        Return PlayerStateUtil__uget_PREFETCHED(this)
    ElseIf (l_state = Player__sget_STARTED()) Then
        Return PlayerStateUtil__uget_STARTED(this)
    ElseIf (l_state = Player__sget_CLOSED()) Then
        Return PlayerStateUtil__uget_CLOSED(this)
    EndIf
    Return jgetf_UNKNOWN(PlayerStateUtil__uget_commonStrings(this))
    Return 0
    Return 0
End Function
; jstr jls_110ccf2f5d2ff4ed "CLOSED"
; jstr jls_17130e6c806885e2 "STARTED"
; jstr jls_2163cb1286241780 "PREFETCHED"
; jstr jls_2938527c1308cefb "REALIZED"
; jstr jls_4ec0a157404b660c "UNREALIZED"

