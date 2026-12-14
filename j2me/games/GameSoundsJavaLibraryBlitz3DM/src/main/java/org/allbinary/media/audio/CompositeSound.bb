; jpackage org.allbinary.media.audio
; jclass CompositeSound extends Sound
Global CompositeSound__sinit% = 0
Function CompositeSound__clinit%()
    If (CompositeSound__sinit <> 0) Then
        Return 0
    EndIf
    CompositeSound__sinit = 1
    Sound__clinit()
    Return 0
    Return 0
End Function
Function CompositeSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function CompositeSound__init_1%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    Sound__init_1(this, l_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompositeSound__initFields(this)
    Return 0
    Return 0
End Function
Function CompositeSound__new_1%(p_resource%)
    Local this%
    CompositeSound__clinit()
    this = jnew(jcid_CompositeSound, jsize_CompositeSound)
    CompositeSound__init_1(this, p_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompositeSound__m_init_0%(this%)
    jm_setPlayerP_1__hO__xPlayerComposite(this, PlayerComposite__new_2(AllBinaryMediaManager__s_createPlayer_1__hU(jm_getResource_0(this)), 570))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

