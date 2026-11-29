; jpackage org.allbinary.game.layer
; jclass PlayerOwnedRTSLayers extends Object
; jfield PlayerOwnedRTSLayers rtsLayerList
Global PlayerOwnedRTSLayers__sinit% = 0
Function PlayerOwnedRTSLayers__clinit%()
    If (PlayerOwnedRTSLayers__sinit <> 0) Then
        Return 0
    EndIf
    PlayerOwnedRTSLayers__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PlayerOwnedRTSLayers__initFields%(this%)
    PlayerOwnedRTSLayers__uset_rtsLayerList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerOwnedRTSLayers__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlayerOwnedRTSLayers__initFields(this)
    Return 0
End Function
Function PlayerOwnedRTSLayers__new_0%()
    Local this%
    PlayerOwnedRTSLayers__clinit()
    this = jnew(jcid_PlayerOwnedRTSLayers, jsize_PlayerOwnedRTSLayers)
    PlayerOwnedRTSLayers__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerOwnedRTSLayers__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d9514da77f2f16ca))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(PlayerOwnedRTSLayers__uget_rtsLayerList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_d9514da77f2f16ca "All: "

